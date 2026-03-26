package com.backup.data;

import java.io.Serializable;

public class BackupData implements Serializable {
    private String name;
    private String content;

    public BackupData(String name, String content) {
        this.name = name;
        this.content = content;
    }

    public String getName() {
        return name;
    }

    public String getContent() {
        return content;
    }
}
