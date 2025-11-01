package p000X;

import com.facebook.msys.mci.NotificationCenter;

/* renamed from: X.1VM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1VM {
    public static NotificationCenter A00;

    public static synchronized NotificationCenter A00() {
        NotificationCenter notificationCenter;
        notificationCenter = A00;
        if (notificationCenter == null) {
            notificationCenter = new NotificationCenter(false);
            A00 = notificationCenter;
        }
        return notificationCenter;
    }
}
