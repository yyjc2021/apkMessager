package com.facebook.omnistore;

import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.xanalytics.XAnalyticsHolder;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class OmnistoreXAnalyticsOpener {
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("omnistoreopener");
    }

    public static native HybridData initHybrid();

    public static native Omnistore open(OmnistoreDatabaseCreator omnistoreDatabaseCreator, String str, MqttProtocolProvider mqttProtocolProvider, OmnistoreErrorReporter omnistoreErrorReporter, XAnalyticsHolder xAnalyticsHolder, OmnistoreSettings omnistoreSettings, TigonServiceHolder tigonServiceHolder, String str2, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, String str3, OmnistoreCollectionFrontendHolder omnistoreCollectionFrontendHolder, OmnistoreCustomLogger omnistoreCustomLogger);
}
