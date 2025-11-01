package p000X;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: X.0QE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0QE {
    public static Boolean A00;
    public static volatile SharedPreferences A01;

    public static final SharedPreferences A00(Context context) {
        if (A01 == null) {
            synchronized (SharedPreferences.class) {
                if (A01 == null) {
                    A01 = context.getSharedPreferences("mqtt_stickiness_controller", 0);
                }
            }
        }
        return A01;
    }

    public static final synchronized boolean A01(Context context) {
        Boolean boolValueOf;
        C24750yX.A0G(context, 0);
        boolValueOf = A00;
        if (boolValueOf == null) {
            SharedPreferences sharedPreferencesA00 = A00(context);
            C24750yX.A0F(sharedPreferencesA00);
            boolValueOf = Boolean.valueOf(sharedPreferencesA00.getBoolean("mqtt_service_nonsticky", false));
            A00 = boolValueOf;
        }
        C24750yX.A0F(boolValueOf);
        return boolValueOf.booleanValue();
    }
}
