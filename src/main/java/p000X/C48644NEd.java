package p000X;

import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* renamed from: X.NEd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48644NEd {
    public final String A00;

    public C48644NEd(String str) {
        this.A00 = AbstractC44813L6s.A0f(str);
    }

    public static String A00(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                str2 = AbstractC44813L6s.A0h(str2, e, objArr);
            }
        }
        return AbstractC10760Rg.A0k(str, " : ", str2);
    }

    public final void A01(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            A00(this.A00, str, objArr);
        }
    }
}
