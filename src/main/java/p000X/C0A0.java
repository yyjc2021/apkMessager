package p000X;

import android.app.Activity;
import android.content.Context;

/* renamed from: X.0A0, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0A0 {
    public static final Activity A00(Context context) {
        C24750yX.A0G(context, 0);
        return (Activity) AnonymousClass039.A00(context, Activity.class);
    }

    public static final boolean A01(Context context) {
        Activity activityA00 = A00(context);
        return (activityA00 == null || activityA00.isFinishing() || activityA00.isDestroyed()) ? false : true;
    }
}
