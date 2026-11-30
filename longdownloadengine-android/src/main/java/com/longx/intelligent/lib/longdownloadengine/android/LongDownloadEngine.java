package com.longx.intelligent.lib.longdownloadengine.android;

import android.content.Context;

import com.longx.intelligent.lib.longdownloadengine.android.io.UriDownloadFileRestorer;
import com.longx.intelligent.lib.longdownloadengine.core.io.DownloadFile;
import com.longx.intelligent.lib.longdownloadengine.core.io.FileRecord;
import com.longx.intelligent.lib.longdownloadengine.core.io.FileRecordRestorer;
import com.longx.intelligent.lib.longdownloadengine.core.io.FileRecordRestorerRegistry;
import com.longx.intelligent.lib.longdownloadengine.core.io.JavaDownloadFileRestorer;
import com.longx.intelligent.lib.longdownloadengine.core.task.MultiThreadDownloadTask;
import com.longx.intelligent.lib.longdownloadengine.core.task.SingleThreadDownloadTask;

/**
 * Created by LONG on 2026/11/16 at 上午8:11.
 */
public class LongDownloadEngine extends com.longx.intelligent.lib.longdownloadengine.core.LongDownloadEngine {
    public static void enableAndroidUriSupport(Context context) {
        enableJavaFileSupport();
        FileRecordRestorerRegistry.register(new UriDownloadFileRestorer(context));
    }
}
