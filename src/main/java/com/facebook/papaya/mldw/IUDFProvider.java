package com.facebook.papaya.mldw;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes9.dex */
public abstract class IUDFProvider {
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("papaya-mldw");
    }

    public IUDFProvider(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
