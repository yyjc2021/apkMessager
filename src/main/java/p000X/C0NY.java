package p000X;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Build;

/* renamed from: X.0NY, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0NY {
    public static final boolean A00(AlarmManager alarmManager, Context context) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(alarmManager, 1);
        boolean z = context.getApplicationInfo().targetSdkVersion > 30;
        boolean z2 = Build.VERSION.SDK_INT > 30;
        if (!z || !z2) {
            return true;
        }
        try {
            return alarmManager.canScheduleExactAlarms();
        } catch (RuntimeException e) {
            C18960nH.A0Q("AndroidCompat", e, "failed to check canScheduleExactAlarms. Reverting to false");
            return false;
        }
    }
}
