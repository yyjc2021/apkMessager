package p000X;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class Nn7 implements C4JT {

    /* renamed from: $t */
    public final int f2891$t;
    public final Object A00;
    public final Object A01;

    public Nn7(Object obj, Object obj2, int i) {
        this.f2891$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASb(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        int i = this.f2891$t;
        C24750yX.A0I(interfaceC89604Fx, interfaceC162207iM);
        C95214d3 c95214d3A00 = C1O9.A00((Context) this.A00);
        Object obj = this.A01;
        InterfaceC44248KtU interfaceC44248KtUA08 = c95214d3A00.A08(i != 0 ? ((OI3) obj).A00 : ((OI2) obj).A00, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx);
        C24750yX.A0C(interfaceC44248KtUA08);
        return interfaceC44248KtUA08;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASc(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        int i = this.f2891$t;
        C24750yX.A0I(interfaceC89604Fx, interfaceC162207iM);
        C24750yX.A0G(executor, 3);
        C95214d3 c95214d3A00 = C1O9.A00((Context) this.A00);
        Object obj = this.A01;
        InterfaceC44248KtU interfaceC44248KtUA0A = c95214d3A00.A0A(i != 0 ? ((OI3) obj).A00 : ((OI2) obj).A00, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, executor);
        C24750yX.A0C(interfaceC44248KtUA0A);
        return interfaceC44248KtUA0A;
    }
}
