package p000X;

import com.facebook.common.callercontext.ContextChain;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TJn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58494TJn {
    public static final S4M A00 = S4J.A00(C59943U1h.A00);

    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, String str, String str2, Function2 function2, int i) {
        AbstractC93764aE.A13(str, str2, function2);
        interfaceC10960Sg.DCg(-1316174989);
        if ((((i & 384) == 0 ? AbstractC56226RyZ.A09(interfaceC10960Sg, function2) | i : i) & 129) == 128 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            S4M s4m = A00;
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            ContextChain contextChain = (ContextChain) TUZ.A04(c11000Sk, s4m);
            boolean zAEg = interfaceC10960Sg.AEg(contextChain);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEg || objA0G == C10950Sf.A00) {
                objA0G = new ContextChain(contextChain, "i", "MdsListCell");
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            AbstractC58457THa.A00(interfaceC10960Sg, s4m.A02(objA0G), AbstractC58461THe.A00(interfaceC10960Sg, new HTW(function2, 20), -1925753165), 56);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new U3S(str, str2, function2, i));
        }
    }
}
