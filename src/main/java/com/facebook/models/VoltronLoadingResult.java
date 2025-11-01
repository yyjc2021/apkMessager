package com.facebook.models;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public class VoltronLoadingResult {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("models-common");
    }

    public VoltronLoadingResult(boolean z, boolean z2) {
        this.mHybridData = initHybrid(z, true);
    }

    private native HybridData initHybrid(boolean z, boolean z2);
}
