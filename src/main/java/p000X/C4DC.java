package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.facebook.inject.FbInjector;

/* renamed from: X.4DC */
/* loaded from: classes3.dex */
public final class C4DC {
    public final C273418w A00;
    public final AnonymousClass531 A04;
    public final C273418w A02 = C273318u.A00(65552);
    public final C90504Kg A03 = (C90504Kg) AbstractC272018e.A05(100347);
    public final C273418w A01 = C273518x.A00(49665);

    public C4DC() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = (AnonymousClass531) AbstractC272018e.A07(contextA00, 67054);
        this.A00 = C273318u.A00(69119);
    }

    public final void A00(String str) {
        C24750yX.A0G(str, 0);
        C1BN.A09();
        for (StatusBarNotification statusBarNotification : ((NotificationManager) ((C5RK) C273418w.A0D(this.A01)).A01.get()).getActiveNotifications()) {
            if (statusBarNotification != null && statusBarNotification.getNotification() != null && statusBarNotification.getNotification().extras != null && String.valueOf(statusBarNotification.getNotification().extras.get("msgId")).equals(str)) {
                this.A04.A09(statusBarNotification.getTag(), statusBarNotification.getId());
                return;
            }
        }
    }
}
