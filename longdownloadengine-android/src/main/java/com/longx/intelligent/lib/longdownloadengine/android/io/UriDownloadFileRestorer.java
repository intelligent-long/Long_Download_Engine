package com.longx.intelligent.lib.longdownloadengine.android.io;

import android.content.Context;
import android.net.Uri;

import com.longx.intelligent.lib.longdownloadengine.core.io.DownloadFile;
import com.longx.intelligent.lib.longdownloadengine.core.io.FileRecord;
import com.longx.intelligent.lib.longdownloadengine.core.io.FileRecordRestorer;

/**
 * Created by LONG on 2026/11/16 at 上午7:43.
 */
public class UriDownloadFileRestorer implements FileRecordRestorer {
    private final Context context;

    public UriDownloadFileRestorer(Context context) {
        this.context = context != null ? context.getApplicationContext() : null;
    }

    @Override
    public String supportedType() {
        return UriDownloadFile.RECORD_TYPE;
    }

    @Override
    public DownloadFile restore(FileRecord record) {
        if (record == null) {
            return null;
        }
        String uriStr = record.get(UriDownloadFile.KEY_URI);
        Uri uri = uriStr != null ? Uri.parse(uriStr) : null;
        boolean isTreeUri = Boolean.parseBoolean(record.get(UriDownloadFile.KEY_IS_TREE_URI));
        return new UriDownloadFile(context, uri, isTreeUri);
    }
}