package org.pytorch.executorch;

import p000X.AbstractC44813L6s;
import p000X.C17950lL;

/* loaded from: classes9.dex */
public class ExecuTorchRuntime {
    public static final ExecuTorchRuntime sInstance;

    static {
        AbstractC44813L6s.A0p();
        C17950lL.loadLibrary("executorch");
        sInstance = new ExecuTorchRuntime();
    }

    public static native String[] getRegisteredBackends();

    public static native String[] getRegisteredOps();
}
