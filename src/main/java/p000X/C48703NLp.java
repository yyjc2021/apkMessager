package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Locale;

/* renamed from: X.NLp */
/* loaded from: classes9.dex */
public final class C48703NLp {
    public final C273418w A02 = C273318u.A00(65552);
    public final C273418w A00 = C273318u.A00(132453);
    public final C273418w A01 = C273318u.A00(132454);

    public static final String A00(FN1 fn1) {
        Enum r2;
        int iOrdinal = fn1.ordinal();
        if (iOrdinal == 45) {
            r2 = EnumC46571MFy.A03;
        } else if (iOrdinal != 40) {
            r2 = fn1;
            if (iOrdinal == 39) {
                r2 = EnumC46571MFy.A02;
            }
        } else {
            r2 = EnumC46571MFy.A04;
        }
        return C24750yX.A04(r2.toString());
    }

    public static final void A01(C48703NLp c48703NLp, String str, String str2) {
        C46215Lu0 c46215Lu0 = (C46215Lu0) C273418w.A0D(c48703NLp.A01);
        C24750yX.A0G(str2, 1);
        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c46215Lu0.A00);
        Locale locale = Locale.ROOT;
        c46215Lu0.A06(userFlowLoggerA0O, str, AbstractC93734aB.A1B(locale, str2));
        C46214Ltz c46214Ltz = (C46214Ltz) C273418w.A0D(c48703NLp.A00);
        c46214Ltz.A06(AbstractC93744aC.A0O(c46214Ltz.A00), str, AbstractC93734aB.A1B(locale, str2));
    }

    public final void A02() {
        C46215Lu0 c46215Lu0 = (C46215Lu0) C273418w.A0D(this.A01);
        c46215Lu0.A03(AbstractC93744aC.A0O(c46215Lu0.A00), CancelReason.USER_CANCELLED);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A02);
        C46214Ltz c46214Ltz = (C46214Ltz) C273418w.A0D(this.A00);
        c46214Ltz.A03(AbstractC93744aC.A0O(c46214Ltz.A00), CancelReason.USER_CANCELLED);
    }

    public final void A03(FN1 fn1) {
        C24750yX.A0G(fn1, 0);
        String strA00 = A00(fn1);
        if (fn1 == FN1.A0Q) {
            C46215Lu0 c46215Lu0 = (C46215Lu0) C273418w.A0D(this.A01);
            c46215Lu0.A02(AbstractC93744aC.A0O(c46215Lu0.A00), strA00);
        }
        C46214Ltz c46214Ltz = (C46214Ltz) C273418w.A0D(this.A00);
        c46214Ltz.A02(AbstractC93744aC.A0O(c46214Ltz.A00), strA00);
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A02);
        C46215Lu0 c46215Lu0 = (C46215Lu0) C273418w.A0D(this.A01);
        Locale locale = Locale.ROOT;
        c46215Lu0.A04(AbstractC93744aC.A0O(c46215Lu0.A00), AbstractC93734aB.A1B(locale, str));
        C46214Ltz c46214Ltz = (C46214Ltz) C273418w.A0D(this.A00);
        c46214Ltz.A04(AbstractC93744aC.A0O(c46214Ltz.A00), AbstractC93734aB.A1B(locale, str));
    }
}
