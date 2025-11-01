package com.facebook.realtime.requeststream.streamref;

import com.facebook.jni.HybridData;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C20050pB;
import p000X.C47369Mgz;

/* loaded from: classes9.dex */
public final class NativeStream {
    public static final C47369Mgz Companion = new C47369Mgz();
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rs-streamref-jni");
    }

    public NativeStream(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public void amend(byte[] bArr) {
        nativeAmend(bArr);
    }

    public ListenableFuture amendWithAck(byte[] bArr, String str) {
        return nativeAmendWithAck(bArr, str);
    }

    public void cancel() {
        nativeCancel();
    }

    public final native void nativeAmend(byte[] bArr);

    public final native ListenableFuture nativeAmendWithAck(byte[] bArr, String str);

    public final native void nativeCancel();
}
