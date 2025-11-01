package p000X;

import android.app.NotificationManager;
import android.os.Build;

/* renamed from: X.5Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110855Hv {
    public NotificationManager A00;

    public final boolean A00() {
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 29 || (notificationManager = this.A00) == null) {
            return false;
        }
        return notificationManager.areNotificationsPaused();
    }
}
