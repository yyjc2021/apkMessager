package com.facebook.messagingconnectivitylogger.mclbase;

import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;
import p000X.C39111mo;

/* loaded from: classes2.dex */
public final class MessagingConnectivityLogger {
    public static final C39111mo Companion = new C39111mo();

    static {
        C20050pB.loadLibrary("mclbase-jni");
    }

    public static final native void onAppBackgrounded(String str);

    public static final native void onAppForegrounded(String str);

    public static final native void setAppTrigger(String str);

    public static final native void setMCLDataProviderExecutor(ScheduledExecutorService scheduledExecutorService);

    public static final native void startMarkerOnNotification(String str);
}
