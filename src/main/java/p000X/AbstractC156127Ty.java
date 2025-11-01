package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.7Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156127Ty {
    public static final boolean A00(Notification notification, NotificationChannel notificationChannel, NotificationManager notificationManager) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA00 = AbstractC57812iO.A00(notificationManager);
        if (iA00 == 0) {
            return false;
        }
        if (iA00 == 1) {
            return AbstractC157307Zm.A00(notification, notificationChannel);
        }
        if (iA00 == 2) {
            return AbstractC157307Zm.A01(notification, notificationChannel);
        }
        throw AbstractC10760Rg.A03("Unexpected bubble preference value: ", iA00);
    }
}
