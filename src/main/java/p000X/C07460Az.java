package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Az */
/* loaded from: classes.dex */
public final class C07460Az implements InterfaceC17500kW {
    public final Function1 A00;
    public final Function2 A01;
    public final InterfaceC17500kW A02;

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        C03G c03g = new C03G();
        c03g.element = AbstractC07280Ac.A01;
        Object objCollect = this.A02.collect(new C0BM(c03g, this, interfaceC17470kT), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }

    public C07460Az(Function1 function1, Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        this.A02 = interfaceC17500kW;
        this.A00 = function1;
        this.A01 = function2;
    }
}
