package com.facebook.cameracore.mediapipeline.arclass.common;

import com.facebook.jni.HybridData;
import p000X.C174848Ee;
import p000X.C20050pB;

/* loaded from: classes5.dex */
public final class ARClass {
    public static final C174848Ee Companion = new C174848Ee();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("arclass");
    }

    public ARClass(int i) {
        this.mHybridData = initHybrid(i);
    }

    public static final native HybridData initHybrid(int i);

    public final native int getValue();

    public ARClass(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
