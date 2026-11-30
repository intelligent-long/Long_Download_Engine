package com.longx.intelligent.lib.longdownloadengine.core.io;

import java.io.File;

/**
 * Created by LONG on 2026/11/16 at 上午8:07.
 */
public class JavaDownloadFileRestorer implements FileRecordRestorer {
    @Override
    public String supportedType() {
        return JavaDownloadFile.RECORD_TYPE;
    }

    @Override
    public DownloadFile restore(FileRecord record) {
        if (record == null) {
            return null;
        }
        String path = record.get(JavaDownloadFile.KEY_PATH);
        if (path == null) {
            return null;
        }
        return new JavaDownloadFile(new File(path));
    }
}