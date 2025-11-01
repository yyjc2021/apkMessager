package com.facebook.graphservice.p016fb;

import com.facebook.jni.HybridData;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C02M;
import p000X.C17950lL;
import p000X.C24750yX;
import p000X.C85143xa;

/* loaded from: classes3.dex */
public final class GraphQLObserverExecutor {
    public static final C85143xa Companion = new C85143xa();
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("graphservice-jni-facebook");
    }

    @NeverInline
    public GraphQLObserverExecutor(ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0G(scheduledExecutorService, 1);
        C02M.A05("Companion.tracedInitHybridData", -1163817347);
        try {
            HybridData hybridDataInitHybridData = initHybridData(scheduledExecutorService);
            C02M.A00(2145709205);
            this.mHybridData = hybridDataInitHybridData;
        } catch (Throwable th) {
            C02M.A00(1424724925);
            throw th;
        }
    }

    public static final native HybridData initHybridData(ScheduledExecutorService scheduledExecutorService);
}
