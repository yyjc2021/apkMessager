package com.facebook.pando.primaryexecution.analytics;

import com.facebook.jni.HybridData;
import com.facebook.pando.PandoPrimaryExecution;
import p000X.C20050pB;
import p000X.C47276MfP;

/* loaded from: classes9.dex */
public final class PandoAnalyticsService extends PandoPrimaryExecution {
    public static final C47276MfP Companion = new C47276MfP();

    static {
        C20050pB.loadLibrary("pando-client-analytics-jni");
    }

    public static final native HybridData initHybridData(PandoPrimaryExecution pandoPrimaryExecution, int i);
}
