package p000X;

import android.service.notification.StatusBarNotification;

/* renamed from: X.7ZT */
/* loaded from: classes4.dex */
public final class C7ZT {
    public final void A00(AnonymousClass531 anonymousClass531) {
        C24750yX.A0G(anonymousClass531, 0);
        for (StatusBarNotification statusBarNotification : anonymousClass531.A05()) {
            String tag = statusBarNotification.getTag();
            if (tag != null && C24750yX.A0W(AbstractC10760Rg.A0Z("quicksnap_sent_notification_", ""), 1, tag)) {
                statusBarNotification.getTag();
                AnonymousClass531.A01(statusBarNotification, anonymousClass531);
            }
        }
    }

    public final void A01(AnonymousClass531 anonymousClass531, String str) {
        C24750yX.A0G(anonymousClass531, 1);
        for (StatusBarNotification statusBarNotification : anonymousClass531.A05()) {
            if (C24750yX.areEqual(statusBarNotification.getTag(), AbstractC10760Rg.A0Z("quicksnap_sent_notification_", str))) {
                statusBarNotification.getTag();
                AnonymousClass531.A01(statusBarNotification, anonymousClass531);
            }
        }
    }
}
