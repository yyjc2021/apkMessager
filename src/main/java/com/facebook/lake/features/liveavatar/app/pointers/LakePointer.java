package com.facebook.lake.features.liveavatar.app.pointers;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53001Pxd;

/* loaded from: classes10.dex */
public final class LakePointer {
    public static final C53001Pxd Companion = new C53001Pxd();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("lake_pointers");
    }

    public LakePointer(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }
}
