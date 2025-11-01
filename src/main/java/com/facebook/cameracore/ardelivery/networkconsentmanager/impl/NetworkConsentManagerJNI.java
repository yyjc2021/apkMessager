package com.facebook.cameracore.ardelivery.networkconsentmanager.impl;

import com.facebook.cameracore.ardelivery.networkconsentmanager.interfaces.NetworkConsentStorage;
import com.facebook.cameracore.mediapipeline.services.analyticslogger.interfaces.AnalyticsLogger;
import com.facebook.common.util.TriState;
import com.facebook.jni.HybridData;
import p000X.AbstractC93754aD;
import p000X.C18P;
import p000X.C20050pB;
import p000X.C52929Pvr;
import p000X.Pf3;

/* loaded from: classes10.dex */
public final class NetworkConsentManagerJNI {
    public static final C52929Pvr Companion = new C52929Pvr();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-android-network-consent-manager-impl");
    }

    public NetworkConsentManagerJNI(NetworkConsentStorage networkConsentStorage, AnalyticsLogger analyticsLogger) {
        C18P.A1I(networkConsentStorage, analyticsLogger);
        this.mHybridData = initHybrid(networkConsentStorage, analyticsLogger);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid(NetworkConsentStorage networkConsentStorage, AnalyticsLogger analyticsLogger);

    private final native void setUserConsent(String str, boolean z, int i);

    public native TriState hasUserAllowedNetworking(String str);

    public void setUserConsent(String str, boolean z, Pf3 pf3) {
        AbstractC93754aD.A1K(str, pf3);
        setUserConsent(str, z, pf3.mCppValue);
    }
}
