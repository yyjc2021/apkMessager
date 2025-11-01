package com.facebook.graphql.rtgql.sdk;

import com.facebook.graphql.rtgql.sdk.base.RealtimeGraphQLSDKProviderBase;
import com.facebook.jni.HybridData;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C5FM;

/* loaded from: classes4.dex */
public final class RealtimeGraphQLSDKProvider extends RealtimeGraphQLSDKProviderBase {
    public static final C5FM Companion = new C5FM();

    static {
        C20050pB.loadLibrary("rtgqlsdk");
    }

    public /* synthetic */ RealtimeGraphQLSDKProvider(ScheduledExecutorService scheduledExecutorService, AppStateSyncer appStateSyncer, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(scheduledExecutorService, (i & 2) != 0 ? null : appStateSyncer);
    }

    public static final native HybridData initHybrid(ScheduledExecutorService scheduledExecutorService, AppStateSyncer appStateSyncer);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeGraphQLSDKProvider(ScheduledExecutorService scheduledExecutorService, AppStateSyncer appStateSyncer) {
        super(initHybrid(scheduledExecutorService, appStateSyncer));
        C24750yX.A0G(scheduledExecutorService, 1);
    }
}
