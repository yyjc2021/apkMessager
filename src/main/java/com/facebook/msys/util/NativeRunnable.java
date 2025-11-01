package com.facebook.msys.util;

import com.facebook.simplejni.NativeHolder;
import p000X.C1US;

/* loaded from: classes2.dex */
public final class NativeRunnable implements Runnable {
    public NativeHolder mNativeHolder;

    static {
        C1US.A00();
    }

    public NativeRunnable(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }

    @Override // java.lang.Runnable
    public native void run();
}
