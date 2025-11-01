package com.facebook.messaging.notify.analytics.qpl.msgnotifjourney;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C81293q3;

/* loaded from: classes3.dex */
public final class MSGNotifJourneyHybrid {
    public static final C81293q3 Companion = new C81293q3();
    public HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("msg_notif_journey");
    }

    public static final native HybridData initHybrid();

    public final native void contactsLoadedFromMsys(String str, boolean z);

    public final native void defaultMessagingHandlerReceivedNotif(String str);

    public final native void dispatchNotificationToHandler(String str);

    public final native void logPushLevelCompletion(String str, String str2, String str3);

    public final native void markMessageOutcomeDisplayed(String str);

    public final native void markMessageOutcomeDropped(String str, int i, String str2);

    public final native void markMessageOutcomeRevoked(String str);

    public final native void markMessageOutcomeSuppressed(String str, int i);

    public final native void markMessageReceivedByAppLayer(String str, int i);

    public final native void markNotPresentedClientNotificationsChanged();

    public final native void markNotPresentedClientNotificationsQueryEnd(int i);

    public final native void markNotPresentedClientNotificationsQueryStart();

    public final native void msysNotificationManagerEnd(String str);

    public final native void msysNotificationManagerStart(String str);

    public final native void notificationRenderingEnd(String str);

    public final native void notificationRenderingStart(String str);

    public final native void notifyNewMessageAsync(String str);

    public final native void setEnabled(boolean z, String str);

    public final native void setup(String str, String str2, int i, int i2);

    public final native void storeUnsentMessageIdForLogging(String str, int i, String str2);

    public final native void translateMsysToAppNotifEnd(String str);

    public final native void translateMsysToAppNotifStart(String str);
}
