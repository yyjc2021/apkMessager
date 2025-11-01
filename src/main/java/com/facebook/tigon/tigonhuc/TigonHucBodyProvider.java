package com.facebook.tigon.tigonhuc;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47390MhL;

/* loaded from: classes9.dex */
public final class TigonHucBodyProvider {
    public static final C47390MhL Companion = new C47390MhL();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("tigonhuc");
    }

    public TigonHucBodyProvider(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native void beginStream(HucBodyStream hucBodyStream);
}
