package com.longx.intelligent.lib.longdownloadengine.core.Inspect;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.longx.intelligent.lib.longdownloadengine.core.io.DownloadFile;

/**
 * Created by LONG on 2026/9/6 at 02:02.
 */
public class InspectResult {
    protected boolean supportRange;
    protected long length;
    protected String originalName;
    protected String resolvedName;
    @JsonIgnore
    protected transient DownloadFile resolvedDestFile;

    public InspectResult() {
    }

    public boolean isSupportRange() {
        return supportRange;
    }

    public void setSupportRange(boolean supportRange) {
        this.supportRange = supportRange;
    }

    public long getLength() {
        return length;
    }

    public void setLength(long length) {
        this.length = length;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getResolvedName() {
        return resolvedName;
    }

    public void setResolvedName(String resolvedName) {
        this.resolvedName = resolvedName;
    }

    @JsonIgnore
    public DownloadFile getResolvedDestFile() {
        return resolvedDestFile;
    }

    @JsonIgnore
    public void setResolvedDestFile(DownloadFile resolvedDestFile) {
        this.resolvedDestFile = resolvedDestFile;
    }

    @Override
    public String toString() {
        return "InspectResult{" +
                "supportRange=" + supportRange +
                ", length=" + length +
                ", originalName='" + originalName + '\'' +
                ", resolvedName='" + resolvedName + '\'' +
                ", resolvedDestFile=" + resolvedDestFile +
                '}';
    }
}