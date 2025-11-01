package com.facebook.mobileconfig.troubleshooting;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C57654Ssb;
import p000X.InterfaceC60149UAt;

/* loaded from: classes11.dex */
public final class BisectStateHolder implements InterfaceC60149UAt {
    public static final C57654Ssb Companion = new C57654Ssb();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfigtroubleshooting-jni");
    }

    public BisectStateHolder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // p000X.InterfaceC60149UAt
    public native boolean canContinue();

    @Override // p000X.InterfaceC60149UAt
    public native String getBugId();

    @Override // p000X.InterfaceC60149UAt
    public native String getCulprit();

    public native int getLeft();

    public native int getMiddle();

    @Override // p000X.InterfaceC60149UAt
    public native int getNumberOfStepsMade();

    @Override // p000X.InterfaceC60149UAt
    public native int getNumberOfStepsRemaining();

    public native int getRight();

    public native int getSize();

    public native String getUniqueId();

    @Override // p000X.InterfaceC60149UAt
    public native boolean isRunning();
}
