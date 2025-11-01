package com.facebook.mobileconfig.troubleshooting;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C57653Ssa;
import p000X.UAq;

/* loaded from: classes11.dex */
public final class BisectHelperHolder implements UAq {
    public static final C57653Ssa Companion = new C57653Ssa();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfigtroubleshooting-jni");
    }

    public BisectHelperHolder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public native BisectStateHolder getCurrentState();

    @Override // p000X.UAq
    public native boolean goBackOneStep();

    public native void setBisectPath(String str);

    @Override // p000X.UAq
    public native void startBisection(String str, BisectCallback bisectCallback);

    public native void startUsingExistingFile(String str);

    @Override // p000X.UAq
    public native boolean stopBisection();

    @Override // p000X.UAq
    public native boolean userDidNotReproduceBug();

    @Override // p000X.UAq
    public native boolean userDidReproduceBug();
}
