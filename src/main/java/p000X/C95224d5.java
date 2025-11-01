package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* renamed from: X.4d5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95224d5 implements C4JT {
    public C1Ae A00;
    public C273418w A01;

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASb(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx) {
        C24750yX.A0I(interfaceC89604Fx, interfaceC162207iM);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93744aC.A0f(this.A00, 65552));
        C273418w.A0G(this.A01);
        InterfaceC44248KtU interfaceC44248KtUASb = C1O9.A02(fbUserSessionA08).ASb(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx);
        C24750yX.A0C(interfaceC44248KtUASb);
        return interfaceC44248KtUASb;
    }

    @Override // p000X.C4JT
    public InterfaceC44248KtU ASc(InterfaceC50456OTm interfaceC50456OTm, InterfaceC162207iM interfaceC162207iM, InterfaceC89604Fx interfaceC89604Fx, Executor executor) {
        C24750yX.A0I(interfaceC89604Fx, interfaceC162207iM);
        C24750yX.A0G(executor, 3);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93744aC.A0f(this.A00, 65552));
        C273418w.A0G(this.A01);
        InterfaceC44248KtU interfaceC44248KtUASc = C1O9.A02(fbUserSessionA08).ASc(interfaceC50456OTm, interfaceC162207iM, interfaceC89604Fx, executor);
        C24750yX.A0C(interfaceC44248KtUASc);
        return interfaceC44248KtUASc;
    }
}
