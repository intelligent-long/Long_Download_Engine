package com.longx.intelligent.lib.longdownloadengine.core.io;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class FileRecord {
    private String type;
    private Map<String, String> extras;

    public FileRecord() {
        this.extras = new LinkedHashMap<>();
    }

    public FileRecord(String type, Map<String, String> extras) {
        this.type = type;
        this.extras = extras != null ? new LinkedHashMap<>(extras) : new LinkedHashMap<>();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Map<String, String> getExtras() {
        return extras != null ? Collections.unmodifiableMap(extras) : Collections.emptyMap();
    }

    public void setExtras(Map<String, String> extras) {
        this.extras = extras != null ? new LinkedHashMap<>(extras) : new LinkedHashMap<>();
    }

    public String get(String key) {
        return extras != null ? extras.get(key) : null;
    }

    public FileRecord put(String key, String value) {
        if (this.extras == null) {
            this.extras = new LinkedHashMap<>();
        }
        if (value == null) {
            this.extras.remove(key);
        } else {
            this.extras.put(key, value);
        }
        return this;
    }
}