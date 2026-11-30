package com.longx.intelligent.lib.longdownloadengine.core.io;

/**
 * Created by LONG on 2026/11/16 at 上午8:02.
 */
public interface FileRecordRestorer {

    String supportedType();

    DownloadFile restore(FileRecord record);
}