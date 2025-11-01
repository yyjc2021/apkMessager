package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TI1 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C56556SHn c56556SHn, int i, int i2) {
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-668256771);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c56556SHn) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((iA03 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            UCC uccA00 = TNZ.A00(AbstractC57350Slq.A00(ucc2, null, c56556SHn.A01, true), 12.0f);
            EnumC681338p enumC681338p = c56556SHn.A00;
            EnumC34131dQ enumC34131dQ = enumC681338p.type.iconName;
            interfaceC10960Sg.DCf(972637110);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            long j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0N;
            C11000Sk.A0p(c11000Sk, false);
            AbstractC57477SoA.A00(interfaceC10960Sg, uccA00, null, enumC34131dQ, null, AbstractC57726Su4.A00(interfaceC10960Sg, enumC681338p.type.contentDescriptionResId), 0, 24, j);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(ucc2, i, c56556SHn, i2, 8));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60069U6e interfaceC60069U6e, int i, int i2) {
        UCC ucc2 = ucc;
        C24750yX.A0G(interfaceC60069U6e, 0);
        interfaceC10960Sg.DCg(12896980);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60069U6e, i & 8) ? 1 : 0) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA0C |= 48;
        } else if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((iA0C & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (interfaceC60069U6e instanceof C56556SHn) {
                interfaceC10960Sg.DCf(1408200251);
                A00(interfaceC10960Sg, ucc2, (C56556SHn) interfaceC60069U6e, iA0C & 112, 0);
            } else {
                if (!(interfaceC60069U6e instanceof InterfaceC60198UDd)) {
                    throw AbstractC56226RyZ.A15(interfaceC10960Sg, 1408198832);
                }
                interfaceC10960Sg.DCf(1408202579);
                InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A0C, false);
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                int iA0J = AbstractC56225RyY.A0J(c11000Sk);
                UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                UCC uccA01 = TNd.A01(interfaceC10960Sg, ucc2);
                Function0 function0 = C58513TKi.A00;
                if (c11000Sk.A06 == null) {
                    AbstractC57372SmC.A00();
                    throw C0RU.createAndThrow();
                }
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                TNb.A01(interfaceC10960Sg, interfaceC60140UAgA01, ue0A09);
                Function2 function2 = C58513TKi.A01;
                if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
                }
                TNb.A00(interfaceC10960Sg, uccA01);
                ((InterfaceC60198UDd) interfaceC60069U6e).A3S(interfaceC10960Sg);
                C11000Sk.A0p(c11000Sk, true);
            }
            C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(ucc2, i, interfaceC60069U6e, i2, 7));
        }
    }
}
