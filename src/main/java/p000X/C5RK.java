package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.facebook.inject.FbInjector;
import com.google.common.base.Objects;

/* renamed from: X.5RK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5RK {
    public Context A00;
    public final C0M4 A01;

    public C5RK() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = new C27801Bb(contextA00, 131210);
    }

    public StatusBarNotification A00(String str, int i) {
        try {
            for (StatusBarNotification statusBarNotification : ((NotificationManager) this.A01.get()).getActiveNotifications()) {
                if (statusBarNotification.getId() == i && Objects.equal(str, statusBarNotification.getTag())) {
                    return statusBarNotification;
                }
            }
            return null;
        } catch (RuntimeException e) {
            C18960nH.A0H("NotificationFinder", "getActiveNotifications failed", e);
            return null;
        }
    }
}
