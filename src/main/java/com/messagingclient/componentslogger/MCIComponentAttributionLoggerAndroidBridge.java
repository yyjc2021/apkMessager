package com.messagingclient.componentslogger;

import p000X.C142306lC;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public final class MCIComponentAttributionLoggerAndroidBridge {
    public static final C142306lC Companion = new C142306lC();

    static {
        C20050pB.loadLibrary("mcicomponentattributionlogger-jni");
    }

    public static final native void MCIComponentAttributionLoggerAddAttributionTracking(int i, int i2);

    public static final native void MCIComponentAttributionLoggerAddEndCallbackRule(int i, int i2, int i3, boolean z, MCIComponentAttributionLoggerAndroidBridge$Companion$EndCallback mCIComponentAttributionLoggerAndroidBridge$Companion$EndCallback);

    public static final native void MCIComponentAttributionLoggerAddLoggingRule(int i, int i2, int i3, boolean z, int i4, boolean z2, int i5, String str);

    public static final native void MCIComponentAttributionLoggerAddLoggingRuleForPlatformQPL(int i, int i2, int i3, boolean z, int i4, boolean z2, int i5, String str);

    public static final native void MCIComponentAttributionLoggerEnd(int i, int i2);

    public static final native void MCIComponentAttributionLoggerEndAndFlush(int i, int i2);

    public static final native Object MCIComponentAttributionLoggerGetContext(int i, int i2);

    public static final native void MCIComponentAttributionLoggerResetAttributionTracking(int i, int i2);

    public static final native void MCIComponentAttributionLoggerStart(int i, int i2, int i3, String str);

    public static final native void MCIComponentAttributionLoggerStartWithContext(int i, int i2, int i3, String str, int i4, Object obj);

    public static final native void MCIComponentAttributionLoggerStartWithFlags(int i, int i2, int i3, String str, int i4);
}
