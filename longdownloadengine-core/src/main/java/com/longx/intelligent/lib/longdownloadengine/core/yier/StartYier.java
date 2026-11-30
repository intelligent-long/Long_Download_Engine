package com.longx.intelligent.lib.longdownloadengine.core.yier;

import com.longx.intelligent.lib.longdownloadengine.core.io.DownloadFile;

/**
 * Created by LONG on 2026/9/11 at 下午1:38.
 */
public interface StartYier {
    void onStart(String tag, String url, DownloadFile downloadFile, long length);
}
