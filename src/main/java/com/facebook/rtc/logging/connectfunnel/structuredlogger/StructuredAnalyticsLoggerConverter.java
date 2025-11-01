package com.facebook.rtc.logging.connectfunnel.structuredlogger;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.jni.HybridData;
import com.facebook.xanalytics.XAnalyticsHolder;
import p000X.C101704ot;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes4.dex */
public final class StructuredAnalyticsLoggerConverter {
    public static final C101704ot Companion = new C101704ot();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcstructuredloggerconverterjni");
    }

    public StructuredAnalyticsLoggerConverter(XAnalyticsHolder xAnalyticsHolder) {
        C24750yX.A0G(xAnalyticsHolder, 1);
        this.mHybridData = initHybrid(xAnalyticsHolder);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native McfReference convertToMcfReference();

    public final native HybridData initHybrid(XAnalyticsHolder xAnalyticsHolder);
}
