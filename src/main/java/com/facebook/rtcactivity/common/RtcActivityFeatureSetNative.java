package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C203809m1;

/* loaded from: classes5.dex */
public final class RtcActivityFeatureSetNative {
    public static final C203809m1 Companion = new C203809m1();
    public final HybridData hybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public RtcActivityFeatureSetNative(HybridData hybridData) {
        this.hybridData = hybridData;
    }

    public native SessionWithMaster getSessionWithMaster();
}
