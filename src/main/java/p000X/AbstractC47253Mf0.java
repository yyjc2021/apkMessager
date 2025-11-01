package p000X;

import android.content.Context;

/* renamed from: X.Mf0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47253Mf0 {
    public static final String A00(Context context) {
        String str = MNS.A00;
        if (str != null && str.length() != 0) {
            return str;
        }
        try {
            String strValueOf = String.valueOf(new C3MW(context).A03());
            MNS.A00 = strValueOf;
            return strValueOf;
        } catch (Exception unused) {
            MNS.A00 = null;
            return null;
        }
    }
}
