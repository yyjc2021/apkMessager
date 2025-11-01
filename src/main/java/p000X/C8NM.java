package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8NM, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8NM {
    @NeverInline
    public static C56952gp A00(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return null;
        }
        return new C56952gp(telephonyManager, new C56942go(), new C56932gn(), null, new C44825L7h(context, 0));
    }
}
