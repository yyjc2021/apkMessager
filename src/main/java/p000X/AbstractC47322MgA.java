package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.MgA */
/* loaded from: classes9.dex */
public abstract class AbstractC47322MgA {
    public static final SettableFuture A00(Context context, FbUserSession fbUserSession, NjN njN, C48200Mvp c48200Mvp, String str, String str2, String str3, String str4) {
        String strValueOf;
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1L(context, 2, njN);
        C18O.A1N(str, 4, str2);
        C24750yX.A0G(str3, 6);
        String str5 = c48200Mvp.A08;
        if (str5 == null) {
            throw AnonymousClass001.A0P("cardNumber is null when attempting to add a card");
        }
        String str6 = c48200Mvp.A0A;
        if (str6 == null) {
            throw AnonymousClass001.A0P("csc is null when attempting to add a card");
        }
        int i = c48200Mvp.A00;
        if (i <= 0 || i > 12) {
            throw AnonymousClass001.A0P("invalid card expiration month");
        }
        int i2 = c48200Mvp.A01;
        if (i2 <= 0 || (strValueOf = String.valueOf(i2)) == null || strValueOf.length() != 2) {
            throw AnonymousClass001.A0P("invalid card expiration year");
        }
        String str7 = c48200Mvp.A07;
        if (str7 == null) {
            throw AnonymousClass001.A0P("billingZip is null when attempting to add a card");
        }
        MZJ mzjA00 = AbstractC47323MgB.A00(context, str5, str6, String.valueOf(i), strValueOf, null);
        String strA01 = AbstractC47523Mjl.A00.A01(str5, "");
        int length = strA01.length();
        if (length < 4) {
            throw AnonymousClass001.A0P("card number lastFour param is null when attempting to add a card");
        }
        String strA18 = AbstractC93734aB.A18(strA01, length - 4);
        if (length < 6) {
            throw AnonymousClass001.A0P("card number firstSix param is null when attempting to add a card");
        }
        M7U m7uA00 = AbstractC47399MhU.A00(context, mzjA00, new OPC(fbUserSession, njN, str7, str, str2, str3, str4, C24750yX.A05(strA01, 0, 6), strA18, i, i2), new C29977E3s(mzjA00, 30), C50386OPw.A00);
        NKp.A03(m7uA00);
        C45036LLe c45036LLe = ((NKp) m7uA00).A03;
        C24750yX.A0C(c45036LLe);
        return AbstractC47414Mhj.A00(c45036LLe);
    }
}
