package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.0OE */
/* loaded from: classes.dex */
public abstract /* synthetic */ class C0OE {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0022  */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.03G] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW, InterfaceC17470kT interfaceC17470kT) throws Throwable {
        C0OF c0of;
        C03G c03g;
        if (interfaceC09350Kg instanceof C0OF) {
            c0of = (C0OF) interfaceC09350Kg;
            int i = c0of.label;
            c03g = -2147483648;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0of.label = i - Integer.MIN_VALUE;
            } else {
                c0of = new C0OF(interfaceC09350Kg);
            }
        }
        Object obj = c0of.result;
        Object obj2 = C0AY.A02;
        int i2 = c0of.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c03g = (C03G) c0of.L$0;
                C0AX.A01(obj);
                return null;
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C03G c03g2 = new C03G();
            InterfaceC17470kT c0og = new C0OG(c03g2, interfaceC17470kT);
            c0of.L$0 = c03g2;
            c0of.label = 1;
            if (interfaceC17500kW.collect(c0og, c0of) == obj2) {
                return obj2;
            }
            return null;
        } catch (Throwable th) {
            Throwable th2 = (Throwable) c03g.element;
            if ((th2 != null && th2.equals(th)) || A01(th, c0of.getContext())) {
                throw th;
            }
            if (th2 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                AbstractC22810u3.A01(th2, th);
                throw th2;
            }
            AbstractC22810u3.A01(th, th2);
            throw th;
        }
    }

    public static final boolean A01(Throwable th, InterfaceC09530Lf interfaceC09530Lf) {
        CancellationException cancellationExceptionAdu;
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00);
        return interfaceC880948m != null && interfaceC880948m.isCancelled() && (cancellationExceptionAdu = interfaceC880948m.Adu()) != null && cancellationExceptionAdu.equals(th);
    }
}
