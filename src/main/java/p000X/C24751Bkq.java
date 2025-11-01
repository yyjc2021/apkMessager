package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.Bkq */
/* loaded from: classes6.dex */
public final class C24751Bkq extends C1H4 {
    public FbUserSession A00;
    public AnonymousClass873 A01;
    public C188138tl A02;
    public C44101wk A03;
    public InterfaceC875945w A04;
    public C2YN A05;
    public InterfaceC22078AfE A06;
    public List A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0J(AbstractC22361AkM.A0Q(C0RG.A15, zA1b ? 1 : 0, Double.doubleToRawLongBits(250.0d)), 8.0d, zA1b ? 1 : 0), C0RG.A0Y, new C36872Heh(this, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C44101wk c44101wk = this.A03;
        C188138tl c188138tl = this.A02;
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c188138tl.A02;
        C24750yX.A0K(interfaceC164647mX, AbstractC165597oP.A00(212));
        InterfaceC22078AfE interfaceC22078AfE = this.A06;
        InterfaceC875945w interfaceC875945w = this.A04;
        List list = this.A07;
        C2YN c2yn = this.A05;
        C6ER c6er = C6ER.A05;
        Capabilities capabilities = (Capabilities) c188138tl.A00;
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        return AbstractC165607oQ.A0Y(new C25123Bqq(c44101wk, capabilities, interfaceC875945w, c6er, c2yn, (C113955Wf) interfaceC164647mX, interfaceC22078AfE, Integer.valueOf(enumC45451zD.A00()), Integer.valueOf(enumC45451zD.A00()), list, true, true), c41681s6, c2h4A0V, c29xA0Y);
    }
}
