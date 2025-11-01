package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TLe */
/* loaded from: classes11.dex */
public final class C58529TLe {
    public static final C58529TLe A00 = new C58529TLe();

    public final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, String str, int i, int i2, boolean z) {
        float f;
        float f2;
        boolean z2 = z;
        String str2 = str;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(133371796);
        int i3 = i2 & 1;
        int iA03 = i3 != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ucc2) | i : i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, str2);
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0H(interfaceC10960Sg, z2);
        }
        if ((iA03 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                str2 = null;
            }
            if (i5 != 0) {
                z2 = true;
            }
            U64 u64 = C58514TKj.A02;
            UCC uccDEr = TUN.A00(ucc2, 56.0f).DEr(TUN.A02);
            InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(TRh.A01, interfaceC10960Sg, u64, 48);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccDEr);
            Function0 function0 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            C58528TLd c58528TLd = C58528TLd.A00;
            if (z2) {
                interfaceC10960Sg.DCf(169915769);
                Object objA04 = TUZ.A04(c11000Sk, AbstractC58498TJr.A00);
                boolean zAEi = interfaceC10960Sg.AEi(objA04);
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (zAEi || objA0G == C10950Sf.A00) {
                    objA0G = new C22615AoZ(objA04, 0);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                UCC uccA00 = TNZ.A00(AbstractC57350Slq.A00(ucc2, null, (Function0) ((C0K0) objA0G), true), 12.0f);
                EnumC34121dP enumC34121dP = EnumC34121dP.A03;
                AbstractC57477SoA.A00(interfaceC10960Sg, uccA00, null, enumC34121dP.iconName, null, AbstractC57726Su4.A00(interfaceC10960Sg, enumC34121dP.contentDescriptionResId), 0, 24, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0N);
            } else {
                interfaceC10960Sg.DCf(170311701);
            }
            C11000Sk.A0p(c11000Sk, false);
            if (str2 == null || str2.length() == 0) {
                interfaceC10960Sg.DCf(170810677);
            } else {
                interfaceC10960Sg.DCf(170360929);
                C58641TaE c58641TaE = UCC.A00;
                if (z2) {
                    f = 0.0f;
                    f2 = 56.0f;
                } else {
                    f = AbstractC58509TKe.A03;
                    f2 = f;
                }
                TVj.A03(interfaceC10960Sg, c58528TLd.A00(TNZ.A02(c58641TaE, f, 0.0f, f2, 0.0f)), TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A0A, str2, 3, 0, (iA03 >> 3) & 14, 2016, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0O);
            }
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C60000U3m(this, ucc2, str2, i, i2, 0, z2));
        }
    }
}
