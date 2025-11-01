package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1US;

/* loaded from: classes2.dex */
public class VideoSizeEstimatorCompletionCallback {
    public NativeHolder mNativeHolder;

    static {
        C1US.A00();
    }

    public VideoSizeEstimatorCompletionCallback(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    private native void failureNative(Throwable th);

    private native void successNative(long j);

    public void failure(long j, Throwable th) {
        C18960nH.A0K("VideoSizeEstimatorCompletionCallback", "Failed to estimate video size! maxVideoResolution=%s", th, C18N.A1a(j));
        failureNative(th);
    }

    public void success(long j) {
        successNative(j);
    }
}
