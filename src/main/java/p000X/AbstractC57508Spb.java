package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Spb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57508Spb {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, Function0 function0, Function1 function1, InterfaceC60216UDy interfaceC60216UDy, int i) {
        boolean zA1a = AbstractC22361AkM.A1a(interfaceC60216UDy, function0, function1);
        interfaceC10960Sg.DCg(18781032);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, interfaceC60216UDy) | i : i;
        if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function0);
        }
        if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A09(interfaceC10960Sg, function1);
        }
        if ((iA03 & 147) == 146 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            UCC uccA00 = AbstractC57347Sln.A00(TUN.A01, AbstractC57760Sui.A00, TUZ.A02(c11000Sk, AbstractC57789SvB.A00).A0W);
            InterfaceC60140UAg interfaceC60140UAgA00 = TIb.A00(TRh.A05, interfaceC10960Sg, C58514TKj.A01, 0);
            int iA0J = AbstractC56225RyY.A0J(c11000Sk);
            UE0 ue0A09 = C11000Sk.A09(c11000Sk);
            UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
            Function0 function02 = C58513TKi.A00;
            if (c11000Sk.A06 == null) {
                AbstractC57372SmC.A00();
                throw C0RU.createAndThrow();
            }
            AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function02);
            TNb.A01(interfaceC10960Sg, interfaceC60140UAgA00, ue0A09);
            Function2 function2 = C58513TKi.A01;
            if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
            }
            TNb.A00(interfaceC10960Sg, uccA01);
            AbstractC58559TSd.A03(interfaceC10960Sg, AbstractC57726Su4.A00(interfaceC10960Sg, 2132023381), function0, (iA03 << 3) & 896);
            boolean zA1P = AnonymousClass001.A1P(iA03 & 14, 4) | ((iA03 & 896) == 256);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zA1P || objA0G == C10950Sf.A00) {
                objA0G = new C22383Akj(6, interfaceC60216UDy, function1);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TSP.A03(interfaceC10960Sg, (Function1) objA0G);
            C11000Sk.A0p(c11000Sk, zA1a);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new E48(i, zA1a ? 1 : 0, function0, function1, interfaceC60216UDy));
        }
    }
}
