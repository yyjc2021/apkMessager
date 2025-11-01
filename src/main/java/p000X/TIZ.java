package p000X;

import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;

/* loaded from: classes11.dex */
public abstract class TIZ {
    public static final S4M A00 = new S4K(new C59820TyC(19));

    public static final U7J A00(InterfaceC10960Sg interfaceC10960Sg) {
        interfaceC10960Sg.DCf(282942128);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        InterfaceC60044U5e interfaceC60044U5e = (InterfaceC60044U5e) TUZ.A04(c11000Sk, A00);
        if (interfaceC60044U5e == null) {
            C11000Sk.A0p(c11000Sk, false);
            return null;
        }
        boolean zAEg = interfaceC10960Sg.AEg(interfaceC60044U5e);
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G == C10950Sf.A00) {
            C58583TYf c58583TYf = (C58583TYf) interfaceC60044U5e;
            objA0G = new AndroidEdgeEffectOverscrollEffect(c58583TYf.A01, c58583TYf.A02, c58583TYf.A03, c58583TYf.A00);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        U7J u7j = (U7J) objA0G;
        C11000Sk.A0p(c11000Sk, false);
        return u7j;
    }
}
