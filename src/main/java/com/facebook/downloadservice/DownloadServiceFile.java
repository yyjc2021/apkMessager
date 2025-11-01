package com.facebook.downloadservice;

/* loaded from: classes9.dex */
public interface DownloadServiceFile {
    String getFilePath();

    void release();

    void unlink();
}
