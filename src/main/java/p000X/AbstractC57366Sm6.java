package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Sm6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57366Sm6 {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, Function3 function3, int i) {
        interfaceC10960Sg.DCg(-709502251);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, function3) | i : i;
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 3, 2))) {
            S4M s4m = AbstractC57755Sud.A00;
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object obj = (UAR) TUZ.A04(c11000Sk, s4m);
            interfaceC10960Sg.DCf(1967008021);
            Object[] objArr = new Object[0];
            U9A u9a = C58626TZz.A04;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj2 = C10950Sf.A00;
            if (objA0G == obj2) {
                objA0G = new C59815Ty7(9);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            C58626TZz c58626TZz = (C58626TZz) AbstractC57380SmK.A00(interfaceC10960Sg, u9a, (Function0) objA0G, Arrays.copyOf(objArr, 0));
            c58626TZz.A00 = (UAR) TUZ.A04(c11000Sk, s4m);
            C11000Sk.A0p(c11000Sk, false);
            Object[] objArr2 = {obj};
            C58632Ta5 c58632Ta5 = new C58632Ta5(new C59830TyM(obj, c58626TZz, 9), new C59839TyV(3));
            boolean zAEi = interfaceC10960Sg.AEi(obj) | interfaceC10960Sg.AEi(c58626TZz);
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G2 == obj2) {
                objA0G2 = new C59816Ty8(obj, c58626TZz, 3);
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            Object objA00 = AbstractC57380SmK.A00(interfaceC10960Sg, c58632Ta5, (Function0) objA0G2, Arrays.copyOf(objArr2, 1));
            AbstractC58457THa.A00(interfaceC10960Sg, s4m.A02(objA00), AbstractC58461THe.A00(interfaceC10960Sg, new C59840TyW(objA00, function3, 2), -412824043), 56);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59833TyP(i, 3, function3));
        }
    }
}
