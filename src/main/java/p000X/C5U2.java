package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.5U2 */
/* loaded from: classes4.dex */
public abstract class C5U2 {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, long j) {
        if (j > 0) {
            return A02(function2, new C5U3(interfaceC09350Kg, j));
        }
        throw new C77013hp("Timed out immediately", null);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0057: IGET (r0 I:java.lang.Object) = (r3 I:X.03G) X.03G.element java.lang.Object, block:B:49:0x0055 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0026  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.03G] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, long j) throws Throwable {
        HIZ hiz;
        ?? r3;
        if (HIZ.A01(7, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(interfaceC09350Kg);
            }
        }
        Object obj = hiz.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        Object objA02 = null;
        try {
        } catch (C77013hp e) {
            if (e.A00 != r3.element) {
                throw e;
            }
        }
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        if (j > 0) {
            C03G c03g = new C03G();
            hiz.A02 = function2;
            hiz.A03 = c03g;
            hiz.A01 = j;
            hiz.A00 = 1;
            C5U3 c5u3 = new C5U3(hiz, j);
            c03g.element = c5u3;
            objA02 = A02(function2, c5u3);
            if (objA02 == c0ay) {
                return c0ay;
            }
        }
        return objA02;
    }

    public static final Object A02(Function2 function2, C5U3 c5u3) throws Throwable {
        Object c42821uL;
        Object objA0E;
        AbstractC42901uW.A01(c5u3, new C4MX(AbstractC43451vZ.A04(((C42841uO) c5u3).A00.getContext()).BUw(c5u3, ((AbstractC63412tu) c5u3).A00, c5u3.A00)) { // from class: X.5U5
            public final InterfaceC76093eU A00;

            public C5U5(InterfaceC76093eU interfaceC76093eU) {
                this.A00 = interfaceC76093eU;
            }

            @Override // p000X.C4MX
            public void A06(Throwable th) {
                this.A00.dispose();
            }

            @Override // p000X.C4MX
            public boolean A07() {
                return false;
            }
        }, true);
        try {
            if (function2 instanceof AbstractC09620Lt) {
                C07260Aa.A04(function2, 2);
                c42821uL = function2.invoke(c5u3, c5u3);
            } else {
                c42821uL = C0AV.A00(c5u3, c5u3, function2);
            }
        } catch (Throwable th) {
            c42821uL = new C42821uL(th, false);
        }
        C0AY c0ay = C0AY.A02;
        if (c42821uL == c0ay || (objA0E = c5u3.A0E(c42821uL)) == AbstractC42461tk.A04) {
            return c0ay;
        }
        if (!(objA0E instanceof C42821uL)) {
            return AbstractC42461tk.A00(objA0E);
        }
        Throwable th2 = ((C42821uL) objA0E).A00;
        if (!(th2 instanceof C77013hp) || ((C77013hp) th2).A00 != c5u3) {
            throw th2;
        }
        if (c42821uL instanceof C42821uL) {
            throw ((C42821uL) c42821uL).A00;
        }
        return c42821uL;
    }
}
