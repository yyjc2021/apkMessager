package p000X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TZz */
/* loaded from: classes11.dex */
public final class C58626TZz implements U99 {
    public static final U9A A04 = C58632Ta5.A00(new C59839TyV(4), 36);
    public UAR A00;
    public final C42121sv A01;
    public final Map A02;
    public final Function1 A03;

    public C58626TZz(Map map) {
        this.A02 = map;
        this.A01 = AbstractC56237Ryl.A03();
        this.A03 = C59831TyN.A00(this, 38);
    }

    @Override // p000X.U99
    public void A3W(InterfaceC10960Sg interfaceC10960Sg, Object obj, Function2 function2, int i) {
        interfaceC10960Sg.DCg(533563200);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, obj) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function2);
        }
        if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, this);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 147, 146))) {
            interfaceC10960Sg.DCh(obj);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            Object obj2 = C10950Sf.A00;
            Object obj3 = objA0G;
            if (objA0G == obj2) {
                Function1 function1 = this.A03;
                if (!AbstractC165627oS.A1Z(obj, function1)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Type of the key ");
                    sbA0k.append(obj);
                    throw AnonymousClass001.A0M(" is not supported. On Android you can only use types which can be stored inside the Bundle.", sbA0k);
                }
                C58629Ta2 c58629Ta2 = new C58629Ta2((Map) this.A02.get(obj), function1);
                C58631Ta4 c58631Ta4 = new C58631Ta4();
                c58631Ta4.A03 = c58629Ta2;
                AnonymousClass076 anonymousClass076A00 = AnonymousClass075.A00(c58631Ta4);
                c58631Ta4.A02 = anonymousClass076A00;
                c58631Ta4.A00 = new LifecycleRegistry(c58631Ta4, false);
                c58631Ta4.A01 = anonymousClass076A00.A00;
                Object objAHz = c58631Ta4.A03.AHz("androidx.savedstate.SavedStateRegistry");
                anonymousClass076A00.A01(objAHz instanceof Bundle ? (Bundle) objAHz : null);
                c58631Ta4.Cmc("androidx.savedstate.SavedStateRegistry", C59819TyB.A00(c58631Ta4, 31));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C11000Sk.A0n(c11000Sk, c58631Ta4);
                obj3 = c58631Ta4;
            }
            AbstractC58457THa.A01(interfaceC10960Sg, function2, new TDS[]{AbstractC57755Sud.A00.A02(obj3), AbstractC57780Sv2.A00.A02(obj3)}, (iA07 & 112) | 8);
            C0Es c0Es = C0Es.A00;
            boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, obj3, interfaceC10960Sg.AEi(this), interfaceC10960Sg.AEi(obj));
            Object objA0G2 = C11000Sk.A0G(c11000Sk);
            if (zA1S || objA0G2 == obj2) {
                objA0G2 = new C59824TyG(3, obj3, obj, this);
                C11000Sk.A0n(c11000Sk, objA0G2);
            }
            TUE.A01(interfaceC10960Sg, c0Es, (Function1) objA0G2);
            interfaceC10960Sg.ARS();
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59836TyS(i, 3, this, obj, function2));
        }
    }

    @Override // p000X.U99
    public void Cpb(Object obj) {
        if (this.A01.A0A(obj) == null) {
            this.A02.remove(obj);
        }
    }

    public C58626TZz() {
        this(new LinkedHashMap());
    }
}
