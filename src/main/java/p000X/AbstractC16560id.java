package p000X;

import android.util.Log;

/* renamed from: X.0id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC16560id {
    public static void A01(String str, String str2) {
        A03(str, str2, new Object[0]);
    }

    public static String A00(String str, Object... objArr) {
        try {
            return String.format(str, objArr);
        } catch (Exception e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("[bad fmt: \"");
            sbA0k.append(str);
            sbA0k.append("\" (");
            sbA0k.append(e);
            return AnonymousClass001.A0e(")]", sbA0k);
        }
    }

    public static void A02(String str, String str2, Object... objArr) {
        Log.e(str, A00(str2, objArr));
    }

    public static void A03(String str, String str2, Object... objArr) {
        Log.w(str, A00(str2, objArr));
    }
}
