package com.facebook.cameracore.mediapipeline.featureconfig;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C52951PwD;

/* loaded from: classes10.dex */
public final class ProductFeatureConfig {
    public static final C52951PwD Companion = new C52951PwD();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("featureconfig");
    }

    public ProductFeatureConfig(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.mHybridData = initHybrid(z5, false, i, z, z4, false, z3, z2, false);
    }

    public ProductFeatureConfig(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static final native HybridData initHybrid(boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8);

    public ProductFeatureConfig() {
        this(0, false, false, false, false, true);
    }
}
