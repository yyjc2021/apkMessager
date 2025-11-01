package com.facebook.downloadservice;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class DownloadServiceTokenJNI implements DownloadServiceToken {
    static {
        C20050pB.loadLibrary("downloadservice-jni");
    }

    public DownloadServiceTokenJNI(HybridData hybridData) {
    }

    @Override // com.facebook.downloadservice.DownloadServiceToken
    public native void cancel();
}
