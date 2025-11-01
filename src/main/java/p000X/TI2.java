package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TI2 {
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, C56557SHo c56557SHo, int i, int i2) {
        S4M s4m;
        C11000Sk c11000Sk;
        TNE tne;
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-1370908387);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c56557SHo) | i : i;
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
            int iOrdinal = c56557SHo.A00.ordinal();
            if (iOrdinal == 1) {
                interfaceC10960Sg.DCf(-813334271);
                s4m = AbstractC57791SvD.A00;
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                tne = TUZ.A03(c11000Sk, s4m).A05;
            } else {
                if (iOrdinal != 0) {
                    throw AbstractC56226RyZ.A15(interfaceC10960Sg, -813336436);
                }
                interfaceC10960Sg.DCf(-813332383);
                s4m = AbstractC57791SvD.A00;
                c11000Sk = (C11000Sk) interfaceC10960Sg;
                tne = TUZ.A03(c11000Sk, s4m).A06;
            }
            C11000Sk.A0p(c11000Sk, false);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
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
            String str = c56557SHo.A02;
            String str2 = c56557SHo.A01;
            if (str2 != null) {
                int i4 = str2.length() == 0 ? 2 : 1;
                TVj.A03(interfaceC10960Sg, null, tne, str, 0, i4, 0, 1914, 0L);
                if (str2 == null || str2.length() == 0) {
                    interfaceC10960Sg.DCf(-141834837);
                } else {
                    interfaceC10960Sg.DCf(-142008778);
                    TVj.A03(interfaceC10960Sg, null, TUZ.A03(c11000Sk, s4m).A02, str2, 0, 1, 12582912, 1906, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0T);
                }
                C11000Sk.A0p(c11000Sk, false);
                C11000Sk.A0p(c11000Sk, true);
            }
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(ucc2, i, c56557SHo, i2, 9));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, InterfaceC60070U6f interfaceC60070U6f, int i, int i2) {
        UCC ucc2 = ucc;
        C24750yX.A0G(interfaceC60070U6f, 0);
        interfaceC10960Sg.DCg(1520512727);
        int iA0C = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56225RyY.A0C(AbstractC56225RyY.A1Q(interfaceC10960Sg, interfaceC60070U6f, i & 8) ? 1 : 0) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA0C |= 48;
        } else if ((i & 48) == 0) {
            iA0C |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((iA0C & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (interfaceC60070U6f instanceof C58941TfP) {
                interfaceC10960Sg.DCf(-1748891397);
                AbstractC57360Sm0.A00(interfaceC10960Sg, ucc2);
            } else if (interfaceC60070U6f instanceof C56557SHo) {
                interfaceC10960Sg.DCf(-1748890164);
                A00(interfaceC10960Sg, ucc2, (C56557SHo) interfaceC60070U6f, iA0C & 112, 0);
            } else {
                if (!(interfaceC60070U6f instanceof InterfaceC60199UDe)) {
                    throw AbstractC56226RyZ.A15(interfaceC10960Sg, -1748892397);
                }
                interfaceC10960Sg.DCf(-1748888340);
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
                TVj.A04(interfaceC10960Sg, null, null, "Custom title", 6, 2038, TUZ.A01(interfaceC10960Sg, c11000Sk, -631918389).A07);
                C11000Sk.A0p(c11000Sk, false);
                C11000Sk.A0p(c11000Sk, true);
            }
            C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(ucc2, i, interfaceC60070U6f, i2, 10));
        }
    }
}
