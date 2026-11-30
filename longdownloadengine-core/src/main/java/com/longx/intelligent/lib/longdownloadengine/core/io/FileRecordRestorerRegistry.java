package com.longx.intelligent.lib.longdownloadengine.core.io;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by LONG on 2026/11/20 13:56.
 */
public class FileRecordRestorerRegistry {
    private static final Map<String, FileRecordRestorer> RESTORERS = new ConcurrentHashMap<>();

    static {
        register(new JavaDownloadFileRestorer());
    }

    private FileRecordRestorerRegistry() {
    }

    public static void register(FileRecordRestorer restorer) {
        if (restorer != null && restorer.supportedType() != null) {
            RESTORERS.put(restorer.supportedType(), restorer);
        }
    }

    public static void unregister(String type) {
        if (type != null) {
            RESTORERS.remove(type);
        }
    }

    public static FileRecordRestorer getRestorer(String type) {
        if (type == null) {
            return null;
        }
        return RESTORERS.get(type);
    }

    public static DownloadFile restore(FileRecord record) {
        if (record == null || record.getType() == null) {
            return null;
        }
        FileRecordRestorer restorer = RESTORERS.get(record.getType());
        if (restorer == null) {
            throw new IllegalStateException("No FileRecordRestorer registered for type: " + record.getType());
        }
        return restorer.restore(record);
    }
}