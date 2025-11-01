package p000X;

import android.util.Log;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;

/* renamed from: X.NLy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48710NLy {
    public static final String A00(String str, Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return str;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, Arrays.copyOf(objArr, length));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    public static void A01(C48710NLy c48710NLy, String str) {
        c48710NLy.A05(str, new Object[0]);
    }

    public final void A02(String str, String str2, Throwable th, Object... objArr) {
        if (NBY.A00) {
            Log.e(str, A00(str2, Arrays.copyOf(objArr, objArr.length)), th);
        }
    }

    public final void A03(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        if (N01.A04) {
            N01 n01 = N01.A03;
            if (n01 == null) {
                n01 = new N01();
                N01.A03 = n01;
            }
            n01.A00(AbstractC10760Rg.A0k(str, ": ", A00(str2, Arrays.copyOf(objArr, objArr.length))));
        }
        A05(str2, Arrays.copyOf(objArr, objArr.length));
    }

    public final void A04(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        if (N01.A04) {
            N01 n01 = N01.A03;
            if (n01 == null) {
                n01 = new N01();
                N01.A03 = n01;
            }
            n01.A00(AbstractC10760Rg.A0k(str, ": ", A00(str2, Arrays.copyOf(objArr, objArr.length))));
        }
        if (NBY.A00) {
            Log.e(str, A00(str2, Arrays.copyOf(objArr, objArr.length)));
        }
    }

    public final void A05(String str, Object... objArr) {
        C18P.A1I(str, objArr);
        if (NBY.A00) {
            A00(str, Arrays.copyOf(objArr, objArr.length));
        }
    }
}
