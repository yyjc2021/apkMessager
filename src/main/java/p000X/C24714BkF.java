package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkF */
/* loaded from: classes6.dex */
public final class C24714BkF extends C1H4 {
    public C188138tl A00;
    public C44101wk A01;
    public MigColorScheme A02;
    public InterfaceC875945w A03;
    public C2YN A04;
    public InterfaceC22078AfE A05;
    public List A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, AbstractC165627oS.A0B());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C44101wk c44101wk = this.A01;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 1);
        AO1 ao1 = new AO1();
        ao1.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C188138tl c188138tl = this.A00;
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c188138tl.A02;
        C24750yX.A0K(interfaceC164647mX, AbstractC165597oP.A00(212));
        InterfaceC22078AfE interfaceC22078AfE = this.A05;
        InterfaceC875945w interfaceC875945w = this.A03;
        List list = this.A06;
        C2YN c2yn = this.A04;
        return AbstractC165607oQ.A0Y(new C9OQ(null, c44101wk, migColorScheme, (Capabilities) c188138tl.A00, interfaceC875945w, c2yn, (C113955Wf) interfaceC164647mX, interfaceC22078AfE, ao1, Float.valueOf(250.0f), list, true, true), c41681s6, c2h4A0V, c29xA00);
    }
}
