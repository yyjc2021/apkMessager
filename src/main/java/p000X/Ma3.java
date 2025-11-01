package p000X;

import android.app.Notification;
import android.app.Service;

/* loaded from: classes9.dex */
public abstract class Ma3 {
    public static void A00(Notification service, Service id, int notification, int foregroundServiceType) {
        id.startForeground(notification, service, foregroundServiceType);
    }
}
