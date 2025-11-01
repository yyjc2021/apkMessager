package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public abstract class NHE {
    public static final void A00(C46101LqC c46101LqC, MHW mhw, NG9 ng9, BTK btk, String str) {
        C24750yX.A0G(mhw, 2);
        A01(c46101LqC, ng9, btk, str, mhw.value);
    }

    public static final void A01(C46101LqC c46101LqC, NG9 ng9, BTK btk, String str, String str2) {
        String str3 = str2;
        C24750yX.A0G(str, 1);
        NOT notA00 = NOT.A00();
        Context context = ng9.A00;
        C48213Mw2 c48213Mw2 = ng9.A07;
        C99424kh c99424kh = ng9.A0D;
        if (str2 == null) {
            str3 = NQJ.A00(c48213Mw2, c99424kh).value;
        }
        notA00.A07(ng9.A01, N4V.A00(context, c46101LqC, c48213Mw2, c99424kh, btk, str, str3));
    }

    public static final void A02(EnumC99524kr enumC99524kr, MHW mhw, NG9 ng9, String str, String str2) {
        C24750yX.A0G(mhw, 2);
        String str3 = mhw.value;
        C99424kh c99424kh = ng9.A0D;
        A01(new C46101LqC(null, null, null, null, null, null, null, null, str2, enumC99524kr != null ? enumC99524kr.value : null, NPe.A04(ng9.A07, c99424kh), !r0.A05.A06), ng9, null, str, str3);
    }
}
