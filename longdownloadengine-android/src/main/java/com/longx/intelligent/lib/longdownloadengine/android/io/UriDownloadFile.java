package com.longx.intelligent.lib.longdownloadengine.android.io;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.OpenableColumns;

import androidx.documentfile.provider.DocumentFile;

import com.longx.intelligent.lib.longdownloadengine.core.io.DownloadFile;
import com.longx.intelligent.lib.longdownloadengine.core.io.FileRecord;
import com.longx.intelligent.lib.longdownloadengine.core.io.RandomAccessOutput;

import java.io.IOException;

/**
 * Created by LONG on 2026/9/8 at 上午7:03.
 */
public class UriDownloadFile implements DownloadFile {
    public static final String RECORD_TYPE = "android_uri";
    public static final String KEY_URI = "uri";
    public static final String KEY_IS_TREE_URI = "is_tree_uri";

    private Context context;
    private Uri uri;
    private boolean isTreeUri;

    public UriDownloadFile() {
    }

    public UriDownloadFile(Context context, Uri uri, boolean isTreeUri) {
        this.context = context != null ? context.getApplicationContext() : null;
        this.uri = uri;
        this.isTreeUri = isTreeUri;
    }

    public Uri getUri() {
        return uri;
    }

    public boolean isTreeUri() {
        return isTreeUri;
    }

    @Override
    public boolean exists() {
        if (uri == null || context == null) return false;
        try {
            DocumentFile documentFile = isTreeUri ? DocumentFile.fromTreeUri(context, uri) : DocumentFile.fromSingleUri(context, uri);
            if (documentFile != null && documentFile.exists()) {
                return true;
            }
        } catch (Exception ignored) {}
        try (ParcelFileDescriptor pfd = context.getContentResolver().openFileDescriptor(uri, "r")) {
            return pfd != null;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean isDirectory() {
        if (uri == null || context == null) return false;
        DocumentFile documentFile = isTreeUri ? DocumentFile.fromTreeUri(context, uri) : DocumentFile.fromSingleUri(context, uri);
        return documentFile != null && documentFile.isDirectory();
    }

    @Override
    public String getName() {
        if (uri == null) return null;
        if (context != null) {
            try (Cursor cursor = context.getContentResolver().query(uri, new String[]{OpenableColumns.DISPLAY_NAME}, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    int index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (index != -1) {
                        return cursor.getString(index);
                    }
                }
            } catch (Exception ignored) {
            }
            DocumentFile documentFile = isTreeUri ? DocumentFile.fromTreeUri(context, uri) : DocumentFile.fromSingleUri(context, uri);
            if (documentFile != null && documentFile.getName() != null) {
                return documentFile.getName();
            }
        }
        return uri.getLastPathSegment() != null ? uri.getLastPathSegment() : "unknown_file";
    }

    @Override
    public String getPath() {
        if (uri == null) {
            return "";
        }
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath() != null ? uri.getPath() : "";
        }
        if (context != null) {
            String[] projection = {"_data"};
            try (Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    int columnIndex = cursor.getColumnIndex("_data");
                    if (columnIndex != -1) {
                        String path = cursor.getString(columnIndex);
                        if (path != null) {
                            return path;
                        }
                    }
                }
            } catch (Exception ignored) {
            }
        }
        return uri.toString();
    }

    @Override
    public long length() {
        if (uri == null) return 0;
        if (context != null) {
            try (Cursor cursor = context.getContentResolver().query(uri, new String[]{OpenableColumns.SIZE}, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    int index = cursor.getColumnIndex(OpenableColumns.SIZE);
                    if (index != -1) {
                        return cursor.getLong(index);
                    }
                }
            } catch (Exception ignored) {
            }
            DocumentFile documentFile = isTreeUri ? DocumentFile.fromTreeUri(context, uri) : DocumentFile.fromSingleUri(context, uri);
            if (documentFile != null && documentFile.exists()) {
                return documentFile.length();
            }
        }
        return 0;
    }

    @Override
    public DownloadFile generateUniqueFile(String fileName) {
        if (!isDirectory()) {
            return this;
        }
        DocumentFile parentDocumentFile = DocumentFile.fromTreeUri(context, uri);
        if (parentDocumentFile != null) {
            DocumentFile existingFile = parentDocumentFile.findFile(fileName);
            if (existingFile == null) {
                DocumentFile newFile = parentDocumentFile.createFile("*/*", fileName);
                if (newFile != null) {
                    return new UriDownloadFile(context, newFile.getUri(), false);
                }
            } else {
                String newFileName = generateUniqueName(parentDocumentFile, fileName);
                DocumentFile newFile = parentDocumentFile.createFile("*/*", newFileName);
                if (newFile != null) {
                    return new UriDownloadFile(context, newFile.getUri(), false);
                }
            }
        }
        throw new IllegalStateException("Failed to generate unique file in uri: " + uri);
    }

    private String generateUniqueName(DocumentFile parentDir, String originalName) {
        String baseName = originalName;
        String extension = "";
        int dotIndex = originalName.lastIndexOf(".");
        if (dotIndex > 0) {
            baseName = originalName.substring(0, dotIndex);
            extension = originalName.substring(dotIndex);
        }
        int counter = 1;
        String candidateName = originalName;
        while (parentDir.findFile(candidateName) != null) {
            candidateName = baseName + "(" + counter + ")" + extension;
            counter++;
        }
        return candidateName;
    }

    @Override
    public void createDirs() {
    }

    @Override
    public void createNewFile() throws IOException {
        if (!exists()) {
            throw new IOException("Uri file does not exist, and cannot implicitly create single uri without Tree Document: " + uri);
        }
    }

    @Override
    public RandomAccessOutput openForWrite() throws IOException {
        if (context == null || uri == null) {
            throw new IOException("Context or Uri is null");
        }
        ParcelFileDescriptor parcelFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (parcelFileDescriptor == null) {
            throw new IOException("ContentResolver failed to open file descriptor for uri: " + uri);
        }
        return new AndroidRandomAccessOutput(parcelFileDescriptor);
    }

    @Override
    public FileRecord toRecord() {
        FileRecord record = new FileRecord();
        record.setType(RECORD_TYPE);
        record.put(KEY_URI, uri != null ? uri.toString() : null);
        record.put(KEY_IS_TREE_URI, String.valueOf(isTreeUri));
        return record;
    }
}