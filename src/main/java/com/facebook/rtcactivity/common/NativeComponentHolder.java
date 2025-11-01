package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C203799m0;

/* loaded from: classes5.dex */
public final class NativeComponentHolder {
    public static final C203799m0 Companion = new C203799m0();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public NativeComponentHolder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
