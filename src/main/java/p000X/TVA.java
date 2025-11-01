package p000X;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes11.dex */
public abstract class TVA {
    public TRs A00;

    public static C58400TDc A0A(TVA tva) {
        C58400TDc c58400TDc = tva.A00.A03;
        C1ZW.A02(c58400TDc);
        return c58400TDc;
    }

    public static C56681SRk A0B(TVA tva) {
        C56681SRk c56681SRk = tva.A00.A0C;
        TRs.A01(c56681SRk);
        return c56681SRk;
    }

    public static String A0C(Object obj) {
        return obj == null ? "" : obj instanceof String ? (String) obj : obj instanceof Boolean ? obj == Boolean.TRUE ? "true" : "false" : obj.toString();
    }

    public static String A0D(String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strA0C = A0C(obj);
        String strA0C2 = A0C(obj2);
        String strA0C3 = A0C(obj3);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (!TextUtils.isEmpty(str)) {
            sbA0k.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strA0C)) {
            sbA0k.append(str2);
            sbA0k.append(strA0C);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strA0C2)) {
            str3 = str2;
        } else {
            sbA0k.append(str2);
            sbA0k.append(strA0C2);
        }
        if (!TextUtils.isEmpty(strA0C3)) {
            sbA0k.append(str3);
            sbA0k.append(strA0C3);
        }
        return sbA0k.toString();
    }

    public static final void A0E(TVA tva, Object obj, Object obj2, Object obj3, String str, int i) {
        C56681SRk c56681SRk;
        TRs tRs = tva.A00;
        if (tRs == null || (c56681SRk = tRs.A0C) == null) {
            String str2 = (String) AbstractC58317T9i.A0D.A00;
            if (Log.isLoggable(str2, i)) {
                Log.println(i, str2, A0D(str, obj, obj2, obj3));
                return;
            }
            return;
        }
        A0G(obj, obj2, obj3, str, i);
        if (i >= 5) {
            c56681SRk.A0P(obj, obj2, obj3, str, i);
        }
    }

    public static final void A0F(TVA tva, String str, int i) {
        A0E(tva, null, null, null, str, i);
    }

    public static void A0G(Object obj, Object obj2, Object obj3, String str, int i) {
        String str2 = (String) AbstractC58317T9i.A0D.A00;
        if (Log.isLoggable(str2, i)) {
            Log.println(i, str2, A0D(str, obj, obj2, obj3));
        }
    }

    public final void A0H(String str, Object obj) {
        A0E(this, obj, null, null, str, 2);
    }

    public final void A0I(String str, Object obj) {
        A0E(this, obj, null, null, str, 3);
    }

    public final void A0J(String str, Object obj) {
        A0E(this, obj, null, null, str, 5);
    }

    public final void A0K(String str, Object obj) {
        A0E(this, obj, null, null, str, 6);
    }

    public final void A0L(String str, Object obj, Object obj2) {
        A0E(this, obj, obj2, null, str, 5);
    }
}
