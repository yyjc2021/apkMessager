package p000X;

import android.app.Notification;
import android.app.Service;
import android.os.Build;

/* renamed from: X.MZw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47000MZw {
    public static void A00(Notification notification, Service service, int i, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            AbstractC46999MZv.A00(notification, service, i, i2);
        } else if (i3 >= 29) {
            AbstractC46998MZu.A00(notification, service, i, i2);
        } else {
            AbstractC07770Ce.A04(notification, service, i);
        }
    }
}
