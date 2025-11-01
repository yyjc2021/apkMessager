package p000X;

import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TJr */
/* loaded from: classes11.dex */
public abstract class AbstractC58498TJr {
    public static final S4M A00 = S4J.A00(C59946U1k.A00);

    @Deprecated(message = "Compose based MDS components are not supported by the MDS team. Use at your own risk. Consider using the Litho components instead.")
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, Function0 function0, Function2 function2, int i, int i2) {
        UCC ucc2 = ucc;
        int iA04 = AbstractC93754aD.A04(function0, function2, 0);
        interfaceC10960Sg.DCg(1557433315);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, function0) | i : i;
        if ((i2 & 4) != 0) {
            iA07 |= 384;
        } else if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function2);
        }
        if ((iA07 & 131) == 130 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if ((i2 & 2) != 0) {
                ucc2 = UCC.A00;
            }
            JYC jycA00 = TUA.A00(interfaceC10960Sg, 6, iA04, true);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj = C10950Sf.A00;
            if (objA0G == obj) {
                objA0G = TUE.A00(interfaceC10960Sg, C0AR.A00);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            C4D0 c4d0 = (C4D0) objA0G;
            boolean zA1P = AnonymousClass001.A1P(iA07 & 14, 4) | AbstractC56225RyY.A1R(interfaceC10960Sg, c4d0, jycA00);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (zA1P || objA0G2 == obj) {
                objA0G2 = new C27513CwU(jycA00, function0, c4d0);
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            AbstractC58494TJn.A00(interfaceC10960Sg, "i", "MdsBottomSheet", AbstractC58461THe.A00(interfaceC10960Sg, new E49(iA04, function2, function0, jycA00, objA0G2), -228857317), 438);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C44001Kow(function0, ucc2, function2, i, i2, 1));
        }
    }
}
