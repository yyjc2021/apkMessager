package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class OmnistoreOpener {
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("omnistore");
    }

    public static native HybridData initHybrid();

    public static native Omnistore open(OmnistoreDatabaseCreator omnistoreDatabaseCreator, String str, MqttProtocolProvider mqttProtocolProvider, OmnistoreCustomLogger omnistoreCustomLogger, OmnistoreSettings omnistoreSettings, OmnistoreCollectionFrontendHolder omnistoreCollectionFrontendHolder);
}
