package org.pytorch;

import p000X.AbstractC44813L6s;
import p000X.C17950lL;

/* loaded from: classes9.dex */
public final class PyTorchAndroid {
    static {
        AbstractC44813L6s.A0p();
        C17950lL.loadLibrary("pytorch_jni_lite");
        try {
            C17950lL.loadLibrary("torch-code-gen");
        } catch (Throwable unused) {
        }
    }

    public static native void nativeSetNumThreads(int i);
}
