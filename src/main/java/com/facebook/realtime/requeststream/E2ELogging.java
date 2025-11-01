package com.facebook.realtime.requeststream;

import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xanalytics.XAnalyticsHolder;
import p000X.AbstractC272018e;
import p000X.C1CO;
import p000X.C20050pB;
import p000X.InterfaceC873644t;

/* loaded from: classes4.dex */
public class E2ELogging {
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("requeststream-jni");
    }

    public E2ELogging() {
        InterfaceC873644t interfaceC873644t = (InterfaceC873644t) AbstractC272018e.A05(66224);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        this.mHybridData = initHybrid(interfaceC873644t.BP9(), mobileConfigUnsafeContext.Ac4(36313076609391153L), mobileConfigUnsafeContext.Ac4(36312440954229958L), mobileConfigUnsafeContext.AkJ(37156865884488022L), mobileConfigUnsafeContext.BGD(36875390907712020L));
    }

    public static native HybridData initHybrid(XAnalyticsHolder xAnalyticsHolder, boolean z, boolean z2, double d, String str);
}
