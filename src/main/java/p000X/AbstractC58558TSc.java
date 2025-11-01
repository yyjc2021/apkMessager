package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TSc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58558TSc {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C56555SHm c56555SHm, int i, int i2) {
        C11000Sk c11000Sk;
        long j;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-590991491);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c56555SHm) | i : i;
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
            boolean z = c56555SHm.A03;
            UCC uccA00 = TNZ.A00(AbstractC57350Slq.A00(ucc2, null, c56555SHm.A02, z), AbstractC58509TKe.A02);
            EnumC34131dQ enumC34131dQ = c56555SHm.A00;
            if (z) {
                interfaceC10960Sg.DCf(-937865308);
                interfaceC10960Sg.DCf(1770862745);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0N;
                C11000Sk.A0p(c11000Sk, false);
            } else {
                interfaceC10960Sg.DCf(1770864122);
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                j = TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0B;
            }
            C11000Sk.A0p(c11000Sk, false);
            AbstractC57477SoA.A00(interfaceC10960Sg, uccA00, null, enumC34131dQ, null, c56555SHm.A01, 0, 24, j);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(c56555SHm, i, ucc2, i2, 4));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C56553SHk c56553SHk, int i, int i2) {
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(565472445);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c56553SHk) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((iA03 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            InterfaceC60140UAg interfaceC60140UAgA00 = TId.A00(TRh.A01, interfaceC10960Sg, C58514TKj.A02, 48);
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
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            interfaceC10960Sg.DCf(-676248633);
            Iterator<E> it = c56553SHk.A00.iterator();
            while (it.hasNext()) {
                A00(interfaceC10960Sg, null, (C56555SHm) it.next(), 0, 2);
            }
            C11000Sk.A0p(c11000Sk, false);
            C11000Sk.A0p(c11000Sk, true);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(c56553SHk, i, ucc2, i2, 5));
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C56554SHl c56554SHl, int i, int i2) {
        long j;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(306664677);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c56554SHl) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((iA03 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            boolean z = c56554SHl.A02;
            UCC uccA00 = TNZ.A00(AbstractC57350Slq.A00(ucc2, null, c56554SHl.A01, z), AbstractC58509TKe.A00);
            String str = c56554SHl.A00;
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            TNE tne = TUZ.A03(c11000Sk, AbstractC57791SvD.A00).A01;
            if (z) {
                interfaceC10960Sg.DCf(2115396533);
                j = TUZ.A01(interfaceC10960Sg, c11000Sk, -763044217).A0M;
                C11000Sk.A0p(c11000Sk, false);
            } else {
                j = TUZ.A01(interfaceC10960Sg, c11000Sk, -763042778).A0C;
            }
            C11000Sk.A0p(c11000Sk, false);
            TVj.A06(interfaceC10960Sg, uccA00, tne, str, j);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(c56554SHl, i, ucc2, i2, 6));
        }
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60068U6d interfaceC60068U6d, int i, int i2) {
        UCC ucc2 = ucc;
        C24750yX.A0G(interfaceC60068U6d, 0);
        interfaceC10960Sg.DCg(1673876595);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60068U6d, i & 8) ? 1 : 0) | i : i;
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
            if (interfaceC60068U6d instanceof C58939TfN) {
                interfaceC10960Sg.DCf(1322625416);
                AbstractC57360Sm0.A00(interfaceC10960Sg, TNZ.A01(ucc2, AbstractC58509TKe.A01, 0.0f));
            } else if (interfaceC60068U6d instanceof C56555SHm) {
                interfaceC10960Sg.DCf(1322628692);
                A00(interfaceC10960Sg, TNZ.A02(ucc2, 0.0f, 0.0f, AbstractC58509TKe.A02, 0.0f), (C56555SHm) interfaceC60068U6d, 0, 0);
            } else if (interfaceC60068U6d instanceof C56553SHk) {
                interfaceC10960Sg.DCf(1322632373);
                A01(interfaceC10960Sg, TNZ.A02(ucc2, 0.0f, 0.0f, AbstractC58509TKe.A02, 0.0f), (C56553SHk) interfaceC60068U6d, 0, 0);
            } else if (interfaceC60068U6d instanceof C56554SHl) {
                interfaceC10960Sg.DCf(1322635766);
                A02(interfaceC10960Sg, ucc2, (C56554SHl) interfaceC60068U6d, iA0C & 112, 0);
            } else {
                if (!(interfaceC60068U6d instanceof InterfaceC60197UDc)) {
                    throw AbstractC56226RyZ.A15(interfaceC10960Sg, 1322624247);
                }
                interfaceC10960Sg.DCf(1322638255);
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
                ((InterfaceC60197UDc) interfaceC60068U6d).A3R(interfaceC10960Sg);
                C11000Sk.A0p(c11000Sk, true);
            }
            C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(interfaceC60068U6d, i, ucc2, i2, 3));
        }
    }
}
