package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import p000X.C1US;

/* loaded from: classes2.dex */
public class TranscodeGifCompletionCallback {
    public NativeHolder mNativeHolder;

    static {
        C1US.A00();
    }

    public TranscodeGifCompletionCallback(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    private native void failureNative(Throwable th);

    private native void successNative(String str);

    public void success(String str) {
        successNative(null);
    }
}
