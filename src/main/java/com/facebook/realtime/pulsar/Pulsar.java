package com.facebook.realtime.pulsar;

import com.facebook.realtime.common.network.NetworkDetailedStateGetter;
import com.facebook.realtime.requeststream.RequestStreamClientProvider;
import com.facebook.xanalytics.XAnalyticsHolder;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;

/* loaded from: classes7.dex */
public final class Pulsar {
    public static final Pulsar INSTANCE = new Pulsar();

    static {
        C20050pB.loadLibrary("pulsar-jni");
    }

    public static final native void startPulsarTest(RequestStreamClientProvider requestStreamClientProvider, XAnalyticsHolder xAnalyticsHolder, ScheduledExecutorService scheduledExecutorService, NetworkDetailedStateGetter networkDetailedStateGetter, long j, int i, String str, PulsarOptions pulsarOptions, boolean z);

    public static final native void startRegularPulsarTest(RequestStreamClientProvider requestStreamClientProvider, XAnalyticsHolder xAnalyticsHolder, ScheduledExecutorService scheduledExecutorService, NetworkDetailedStateGetter networkDetailedStateGetter, long j, String str, String str2, long j2, boolean z);
}
