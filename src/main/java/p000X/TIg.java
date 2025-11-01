package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes11.dex */
public abstract class TIg {
    public static final C03R A00;

    static {
        C17700kr c17700kr = C17700kr.A00;
        A00 = new C03R(c17700kr, c17700kr);
    }

    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, C59557TsM c59557TsM, List list, int i) {
        interfaceC10960Sg.DCg(-1794596951);
        int iA03 = (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, c59557TsM) | i : i;
        if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, list);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(iA03 & 19, 18))) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                TSL tslA0a = AbstractC56225RyY.A0a(list, i2);
                Function3 function3 = (Function3) tslA0a.A02;
                int i3 = tslA0a.A01;
                int i4 = tslA0a.A00;
                C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                Object objA0G = C11000Sk.A0G(c11000Sk);
                if (objA0G == C10950Sf.A00) {
                    objA0G = C58700TbC.A00;
                    C11000Sk.A0n(c11000Sk, objA0G);
                }
                C58641TaE c58641TaE = UCC.A00;
                int iA0J = AbstractC56225RyY.A0J(c11000Sk);
                UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                UCC uccA01 = TNd.A01(interfaceC10960Sg, c58641TaE);
                Function0 function0 = C58513TKi.A00;
                if (c11000Sk.A06 == null) {
                    AbstractC57372SmC.A00();
                    throw C0RU.createAndThrow();
                }
                AbstractC56224RyX.A0n(interfaceC10960Sg, c11000Sk, function0);
                TNb.A01(interfaceC10960Sg, objA0G, ue0A09);
                Function2 function2 = C58513TKi.A01;
                if (c11000Sk.A0W || !AbstractC56224RyX.A1T(c11000Sk, iA0J)) {
                    AbstractC56224RyX.A0o(interfaceC10960Sg, c11000Sk, function2, iA0J);
                }
                TNb.A00(interfaceC10960Sg, uccA01);
                function3.invoke(c59557TsM.subSequence(i3, i4).A00, interfaceC10960Sg, AbstractC93734aB.A10());
                C11000Sk.A0p(c11000Sk, true);
            }
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59834TyQ(i, 2, c59557TsM, list));
        }
    }
}
