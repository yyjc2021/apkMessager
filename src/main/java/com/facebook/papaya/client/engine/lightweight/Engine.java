package com.facebook.papaya.client.engine.lightweight;

import android.content.Context;
import com.facebook.jni.HybridClassBase;
import com.facebook.papaya.client.model_loader.IModelLoader;
import com.facebook.papaya.client.transport.ITransport;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC22360AkL;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47288Mfb;

/* loaded from: classes9.dex */
public final class Engine extends HybridClassBase {
    public static final C47288Mfb Companion = new C47288Mfb();

    static {
        C20050pB.loadLibrary("papaya-lightweight-engine");
    }

    public Engine(ScheduledExecutorService scheduledExecutorService, String str, ImmutableMap immutableMap, ITransport iTransport, Context context, String str2, String str3, IModelLoader iModelLoader, ImmutableSet immutableSet) {
        C18P.A1J(scheduledExecutorService, immutableMap);
        AbstractC22360AkL.A1P(str2, str3);
        C24750yX.A0G(immutableSet, 9);
        initHybrid(scheduledExecutorService, MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, immutableMap, iTransport, context, str2, str3, null, immutableSet);
    }

    private final native void initHybrid(ScheduledExecutorService scheduledExecutorService, String str, ImmutableMap immutableMap, ITransport iTransport, Context context, String str2, String str3, IModelLoader iModelLoader, Set set);

    private final native SettableFuture nativeRun();

    private final native void nativeStop();

    public final ListenableFuture run() {
        return nativeRun();
    }
}
