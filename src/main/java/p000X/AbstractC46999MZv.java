package p000X;

import android.app.Notification;
import android.app.Service;

/* renamed from: X.MZv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46999MZv {
    public static void A00(Notification notification, Service service, int i, int i2) {
        if (i2 != 0) {
            i2 &= 1073745919;
        }
        service.startForeground(i, notification, i2);
    }
}
