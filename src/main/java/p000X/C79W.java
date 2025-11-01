package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.79W */
/* loaded from: classes4.dex */
public final class C79W implements C4JT {

    /* renamed from: $t */
    public final int f391$t;
    public final Object A00;
    public final Object A01;

    public C79W(FbUserSession fbUserSession, C95214d3 c95214d3, int i) {
        this.f391$t = i;
        this.A01 = c95214d3;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASb(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        C24750yX.A0I(interfaceC89604Fx, interfaceC162207iM);
        InterfaceC44248KtU interfaceC44248KtUA08 = ((C95214d3) this.A01).A08((FbUserSession) this.A00, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx);
        C24750yX.A0C(interfaceC44248KtUA08);
        return interfaceC44248KtUA08;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASc(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        C24750yX.A0I(interfaceC89604Fx, interfaceC162207iM);
        C24750yX.A0G(executor, 3);
        InterfaceC44248KtU interfaceC44248KtUA0A = ((C95214d3) this.A01).A0A((FbUserSession) this.A00, interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, executor);
        C24750yX.A0C(interfaceC44248KtUA0A);
        return interfaceC44248KtUA0A;
    }
}
