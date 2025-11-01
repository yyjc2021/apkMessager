package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.SoG */
/* loaded from: classes11.dex */
public abstract class AbstractC57483SoG {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, String str, Function0 function0, int i, int i2, boolean z) {
        C11000Sk c11000Sk;
        Object objA0G = function0;
        boolean z2 = z;
        UCC ucc2 = ucc;
        C24750yX.A0G(str, 0);
        interfaceC10960Sg.DCg(-409167977);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, str) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z2);
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0A(interfaceC10960Sg, objA0G);
        }
        if ((iA03 & 1171) == 1170 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                z2 = true;
            }
            if (i5 != 0 && (objA0G = C11000Sk.A0G((c11000Sk = (C11000Sk) interfaceC10960Sg))) == C10950Sf.A00) {
                objA0G = C59952U1q.A00;
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            boolean z3 = (iA03 & 7168) == 2048;
            C11000Sk c11000Sk2 = (C11000Sk) interfaceC10960Sg;
            Object objA0G2 = C11000Sk.A0G(c11000Sk2);
            if (z3 || objA0G2 == C10950Sf.A00) {
                objA0G2 = new C22450Alq(objA0G, 10);
                C11000Sk.A0n(c11000Sk2, objA0G2);
            }
            UCC uccA01 = TNZ.A01(AbstractC57350Slq.A00(ucc2, null, (Function0) objA0G2, z2), AbstractC58509TKe.A00, AbstractC58509TKe.A01);
            long j = z2 ? TUZ.A01(interfaceC10960Sg, c11000Sk2, -125692389).A0M : TUZ.A01(interfaceC10960Sg, c11000Sk2, -125691270).A0C;
            C11000Sk.A0p(c11000Sk2, false);
            TVj.A05(interfaceC10960Sg, uccA01, TUZ.A03(c11000Sk2, AbstractC57791SvD.A00).A01, str, (iA03 & 14) | 12582912, j);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60000U3m(objA0G, ucc2, str, i, i2, 3, z2));
        }
    }
}
