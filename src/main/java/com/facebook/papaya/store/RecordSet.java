package com.facebook.papaya.store;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes10.dex */
public class RecordSet {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("papaya-store-interface");
    }

    public RecordSet(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private native Record nativeGet(int i);

    private native int nativeSize();
}
