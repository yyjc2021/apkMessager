package p000X;

import com.facebook.messaging.captiveportal.CaptivePortalNotificationManager;

/* renamed from: X.H9f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35963H9f implements Runnable {
    public static final String __redex_internal_original_name = "CaptivePortalNotificationManager$safeCancelWithRetry$1";
    public final /* synthetic */ CaptivePortalNotificationManager A00;

    public RunnableC35963H9f(CaptivePortalNotificationManager captivePortalNotificationManager) {
        this.A00 = captivePortalNotificationManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CaptivePortalNotificationManager captivePortalNotificationManager = this.A00;
        try {
            ((C100484me) C273418w.A0D(captivePortalNotificationManager.A06)).A00.cancel(10011);
        } catch (NullPointerException | SecurityException unused) {
            C273418w.A06(captivePortalNotificationManager.A02).DBI("CaptivePortalNotificationManager", "Unable to safeCancelWithRetry");
        }
    }
}
