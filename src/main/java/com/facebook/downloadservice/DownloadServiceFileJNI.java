package com.facebook.downloadservice;

import com.facebook.jni.HybridData;
import p000X.C0DX;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public class DownloadServiceFileJNI implements DownloadServiceFile {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("downloadservice-jni");
    }

    public DownloadServiceFileJNI(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1239359975);
        release();
        C0DX.A09(1725389452, iA03);
    }

    @Override // com.facebook.downloadservice.DownloadServiceFile
    public native String getFilePath();

    @Override // com.facebook.downloadservice.DownloadServiceFile
    public native void release();

    @Override // com.facebook.downloadservice.DownloadServiceFile
    public native void unlink();
}
