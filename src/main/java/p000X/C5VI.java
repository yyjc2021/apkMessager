package p000X;

import android.content.Context;
import android.os.Build;

/* renamed from: X.5VI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5VI {
    public static final boolean A00() {
        return Build.VERSION.SDK_INT > 30;
    }

    public static final boolean A01(Context context) {
        C24750yX.A0G(context, 0);
        return (A00() && AbstractC08530Ft.A00(context, "android.permission.READ_PHONE_STATE") == -1) || (A00() && context.checkSelfPermission("android.permission.READ_PHONE_STATE") == -1);
    }
}
