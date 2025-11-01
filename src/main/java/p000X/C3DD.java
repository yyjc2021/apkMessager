package p000X;

import android.content.Context;
import android.provider.Settings;

/* renamed from: X.3DD, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DD {
    public static final boolean A00(Context context) {
        C24750yX.A0G(context, 0);
        return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
    }
}
