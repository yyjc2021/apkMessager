package com.facebook.realtime.common.streamid;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C5FE;

/* loaded from: classes4.dex */
public final class RSStreamIdProvider {
    public static final C5FE Companion = new C5FE();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("streamid_jni");
    }

    public static final native HybridData initHybrid();
}
