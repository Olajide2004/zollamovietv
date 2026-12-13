package com.ratul.user;

/*
* Copyright (c) 2024 Bokku. All rights reserved.
*/

public class DownloadItem {
    private String title;
    private int progress;

    public DownloadItem(String title, int progress) {
        this.title = title;
        this.progress = progress;
    }

/*
* Copyright (c) 2024 Bokku. All rights reserved.
*/

    public String getTitle() {
        return title;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }
}

/*
* Copyright (c) 2024 Bokku. All rights reserved.
*/