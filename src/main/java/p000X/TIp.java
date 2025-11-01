package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TIp {
    public static final TE6 A00 = new TE6();

    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, TLB tlb, Function2 function2, int i, int i2) {
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(-511989831);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, tlb) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((i2 & 4) != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function2);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 147, 146))) {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            C10980Si c10980SiACa = interfaceC10960Sg.ACa();
            UCC uccA01 = TNd.A01(interfaceC10960Sg, ucc2);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            Function0 function0 = C58734Tbl.A0e;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
            TNb.A02(interfaceC10960Sg, tlb, tlb.A04);
            TNb.A02(interfaceC10960Sg, c10980SiACa, tlb.A02);
            TNb.A02(interfaceC10960Sg, function2, tlb.A03);
            TNb.A02(interfaceC10960Sg, ue0A09, C58513TKi.A04);
            TNb.A00(interfaceC10960Sg, uccA01);
            Function2 function22 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function22, iA0J);
            }
            C11000Sk.A0p(c11000Sk, true);
            if (interfaceC10960Sg.BEM()) {
                interfaceC10960Sg.DCf(-1259216055);
            } else {
                interfaceC10960Sg.DCf(-1259274676);
                boolean zAEi = interfaceC10960Sg.AEi(tlb);
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (zAEi || objA0G == C10950Sf.A00) {
                    objA0G = new C56252Rz4(tlb, 4);
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                c11000Sk.A0N.A0Z((Function0) objA0G);
            }
            C11000Sk.A0p(c11000Sk, false);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C44001Kow(tlb, ucc2, function2, i, i2, 0));
        }
    }
}
