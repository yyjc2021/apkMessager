package p000X;

import android.app.Notification;
import com.facebook.messaging.captiveportal.CaptivePortalNotificationManager;

/* renamed from: X.HBn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36019HBn implements Runnable {
    public static final String __redex_internal_original_name = "CaptivePortalNotificationManager$safeCancelAndNotifyWithRetry$1";
    public final /* synthetic */ Notification A00;
    public final /* synthetic */ CaptivePortalNotificationManager A01;

    public RunnableC36019HBn(Notification notification, CaptivePortalNotificationManager captivePortalNotificationManager) {
        this.A01 = captivePortalNotificationManager;
        this.A00 = notification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CaptivePortalNotificationManager captivePortalNotificationManager = this.A01;
        C0M4 c0m4 = captivePortalNotificationManager.A06.A00;
        try {
            ((C100484me) c0m4.get()).A00.cancel(10011);
            C100484me c100484me = (C100484me) c0m4.get();
            Notification notification = this.A00;
            if (c100484me.A01.BZb()) {
                try {
                    c100484me.A00.notify(10011, notification);
                } catch (NullPointerException unused) {
                }
            }
        } catch (NullPointerException | SecurityException unused2) {
            C273418w.A06(captivePortalNotificationManager.A02).DBI("CaptivePortalNotificationManager", "Unable to safeCancelAndNotifyWithRetry");
        }
    }
}
