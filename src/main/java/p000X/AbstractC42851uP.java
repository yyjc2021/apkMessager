package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.1uP */
/* loaded from: classes2.dex */
public abstract class AbstractC42851uP {
    public static final Object A00(Object obj, Function2 function2, C42841uO c42841uO) throws Throwable {
        Object c42821uL;
        Object objA0E;
        try {
            if (function2 instanceof AbstractC09620Lt) {
                C07260Aa.A04(function2, 2);
                c42821uL = function2.invoke(obj, c42841uO);
            } else {
                c42821uL = C0AV.A00(obj, c42841uO, function2);
            }
        } catch (Throwable th) {
            c42821uL = new C42821uL(th, false);
        }
        C0AY c0ay = C0AY.A02;
        if (c42821uL == c0ay || (objA0E = c42841uO.A0E(c42821uL)) == AbstractC42461tk.A04) {
            return c0ay;
        }
        if (objA0E instanceof C42821uL) {
            throw ((C42821uL) objA0E).A00;
        }
        return AbstractC42461tk.A00(objA0E);
    }
}
