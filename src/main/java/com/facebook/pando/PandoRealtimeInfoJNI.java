package com.facebook.pando;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C4Uc;

/* loaded from: classes3.dex */
public final class PandoRealtimeInfoJNI {
    public static final C4Uc Companion = new C4Uc();
    public final HybridData mHybridData;
    public final boolean shouldBatchStream;

    static {
        C20050pB.loadLibrary("pando-graphql-jni");
    }

    public PandoRealtimeInfoJNI(String str) {
        this.mHybridData = initSubscriptionHybridData(str);
    }

    public static final PandoRealtimeInfoJNI forLiveQuery(String str) {
        return new PandoRealtimeInfoJNI(str, "");
    }

    public static final PandoRealtimeInfoJNI forSubscription(String str) {
        C24750yX.A0G(str, 0);
        return new PandoRealtimeInfoJNI(str);
    }

    private final native HybridData initLiveQueryHybridData(String str, String str2);

    private final native HybridData initSubscriptionHybridData(String str);

    public PandoRealtimeInfoJNI(String str, String str2) {
        this.mHybridData = initLiveQueryHybridData(str, str2);
    }

    public static final PandoRealtimeInfoJNI forLiveQuery(String str, String str2) {
        C24750yX.A0G(str2, 1);
        return new PandoRealtimeInfoJNI(str, str2);
    }
}
