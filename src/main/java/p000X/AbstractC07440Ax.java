package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Ax */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC07440Ax {
    public static final Function1 A00 = new C18L(1);
    public static final Function2 A01 = new C18K(2);

    public static final InterfaceC17500kW A00(Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        Function1 function1 = A00;
        C24750yX.A0K(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        C07260Aa.A04(function2, 2);
        if (interfaceC17500kW instanceof C07460Az) {
            C07460Az c07460Az = (C07460Az) interfaceC17500kW;
            if (c07460Az.A00 == function1 && c07460Az.A01 == function2) {
                return interfaceC17500kW;
            }
        }
        return new C07460Az(function1, function2, interfaceC17500kW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0015, code lost:
    
        if (r1.A01 == r2) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC17500kW A01(InterfaceC17500kW interfaceC17500kW) {
        if (!(interfaceC17500kW instanceof C0WF)) {
            Function1 function1 = A00;
            Function2 function2 = A01;
            if (interfaceC17500kW instanceof C07460Az) {
                C07460Az c07460Az = (C07460Az) interfaceC17500kW;
                if (c07460Az.A00 == function1) {
                }
            }
            return new C07460Az(function1, function2, interfaceC17500kW);
        }
        return interfaceC17500kW;
    }
}
