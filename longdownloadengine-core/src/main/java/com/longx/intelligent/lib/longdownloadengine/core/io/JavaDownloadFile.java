package com.longx.intelligent.lib.longdownloadengine.core.io;

import com.longx.intelligent.lib.longdownloadengine.core.util.FileUtil;
import com.longx.intelligent.lib.longdownloadengine.core.util.helper.FileHelper;

import java.io.File;
import java.io.IOException;

/**
 * Created by LONG on 2026/9/8 at 00:49.
 */
public class JavaDownloadFile implements DownloadFile {
    public static final String RECORD_TYPE = "java_file";
    public static final String KEY_PATH = "path";

    private File file;

    public JavaDownloadFile() {
    }

    public JavaDownloadFile(File file) {
        this.file = file;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }

    @Override
    public boolean exists() {
        return file != null && file.exists();
    }

    @Override
    public boolean isDirectory() {
        return file != null && file.isDirectory();
    }

    @Override
    public String getName() {
        return file != null ? file.getName() : null;
    }

    @Override
    public String getPath() {
        return file != null ? file.getAbsolutePath() : "";
    }

    @Override
    public long length() {
        return file != null ? file.length() : 0;
    }

    @Override
    public DownloadFile generateUniqueFile(String fileName) {
        if (file.isDirectory()) {
            return new JavaDownloadFile(FileHelper.getUniqueDownloadFile(file, fileName));
        } else {
            return new JavaDownloadFile(FileHelper.getUniqueDownloadFile(file.getParentFile(), file.getName()));
        }
    }

    @Override
    public void createDirs() {
        FileUtil.createParentDirs(file);
    }

    @Override
    public void createNewFile() throws IOException {
        if (!file.exists()) file.createNewFile();
    }

    @Override
    public RandomAccessOutput openForWrite() throws IOException {
        return new JavaRandomAccessOutput(file);
    }

    @Override
    public FileRecord toRecord() {
        FileRecord record = new FileRecord();
        record.setType(RECORD_TYPE);
        if (file != null) {
            record.put(KEY_PATH, file.getAbsolutePath());
        }
        return record;
    }
}