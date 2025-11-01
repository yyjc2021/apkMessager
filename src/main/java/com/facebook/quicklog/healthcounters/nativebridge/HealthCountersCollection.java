package com.facebook.quicklog.healthcounters.nativebridge;

import com.facebook.jni.HybridData;
import com.facebook.quicklog.healthcounters.data.MarkerHealthCounterReport;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.Q75;

/* loaded from: classes10.dex */
public final class HealthCountersCollection {
    public static final Q75 Companion = new Q75();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("healthcounters");
    }

    public HealthCountersCollection(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native HybridData initHybrid0(int i);

    public final native boolean bump(int i, int i2, int i3);

    public final native MarkerHealthCounterReport getAndClearCounters();

    public HealthCountersCollection(int i) {
        this(initHybrid0(i));
    }
}
