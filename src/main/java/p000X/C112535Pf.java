package p000X;

import android.app.NotificationManager;

/* renamed from: X.5Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112535Pf {
    public static final C112535Pf A00 = new C112535Pf();

    public static final int A00(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 1;
        }
        throw AbstractC10760Rg.A03("Unexpected bubble preference value: ", i);
    }

    public final int A01(NotificationManager notificationManager) {
        C24750yX.A0G(notificationManager, 0);
        return A00(AbstractC57812iO.A00(notificationManager));
    }
}
