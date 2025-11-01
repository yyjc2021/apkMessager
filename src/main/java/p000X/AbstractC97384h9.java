package p000X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;

/* renamed from: X.4h9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC97384h9 {
    public static final void A00(AlarmManager alarmManager, PendingIntent pendingIntent, Context context, C0NH c0nh, int i, long j) {
        AbstractC93754aD.A1K(context, alarmManager);
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                alarmManager.setExact(i, j, pendingIntent);
                return;
            } catch (IllegalStateException e) {
                if (!C16320gt.A01(context).A35) {
                    throw e;
                }
                if (c0nh != null) {
                    c0nh.CqN(EnumC16870jG.LOGGING, "AlarmManagerCompat", "Maximum alarm count limit reached", e);
                }
            } catch (SecurityException e2) {
                if (!A01(e2)) {
                    if (c0nh != null) {
                        c0nh.CqN(EnumC16870jG.LOGGING, "AlarmManagerCompat", "Error while calling setExact", e2);
                        return;
                    }
                    return;
                }
            }
        }
        if (c0nh != null) {
            c0nh.CqM(EnumC16870jG.LOGGING, "AlarmManagerCompat", "Exceeded retry count for setExact");
        }
    }

    public static final boolean A01(Throwable th) {
        String message;
        return (th instanceof SecurityException) && (message = th.getMessage()) != null && AbstractC18130li.A0V(message, "android.permission.INTERACT_ACROSS_USERS", false);
    }
}
