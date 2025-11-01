package p000X;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Sjq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57258Sjq {
    public long A00;
    public MutableState A01;
    public MutableState A02;
    public C59779TxW A03;

    public final void A00(InterfaceC10960Sg interfaceC10960Sg, int i) {
        interfaceC10960Sg.DCg(-318043801);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, this) | i : i;
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 3, 2))) {
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj = C10950Sf.A00;
            if (objA0G == obj) {
                objA0G = AbstractC58634Ta7.A03(null);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            if (MutableState.A02(this.A01) || MutableState.A02(this.A02)) {
                interfaceC10960Sg.DCf(-144783432);
                boolean zAEi = interfaceC10960Sg.AEi(this);
                Object objA0G2 = C11000Sk.A0G(c11000Sk);
                if (zAEi || objA0G2 == obj) {
                    objA0G2 = new C22561Ang(objA0G, this, null, 1);
                    C11000Sk.A0n(c11000Sk, objA0G2);
                }
                TUE.A02(interfaceC10960Sg, this, (Function2) objA0G2);
            } else {
                interfaceC10960Sg.DCf(-143396709);
            }
            C11000Sk.A0p(c11000Sk, false);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59833TyP(i, 0, this));
        }
    }
}
