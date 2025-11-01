package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9MK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MK extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public C166937rL A04;
    public InterfaceC21908AcS A05;
    public InterfaceC22072Af8 A06;
    public boolean A07;
    public boolean A08;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C5W2 c5w2;
        C24750yX.A0G(c479229a, 0);
        if (this.A08) {
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "multi_select_component_animation_key");
            c51932RwA00.A03(C2IU.A07);
            c51932RwA00.A01(0.0f);
            c51932RwA00.A02(0.0f);
            AbstractC165607oQ.A1R(c51932RwA00, 240);
            c123295rH = c51932RwA00;
        } else {
            c123295rH = new C123295rH(new AbstractC51872Rq[0]);
        }
        C2S1.A00(c479229a, c123295rH);
        C22930Au2 c22930Au2A05 = C22932Au4.A05(c479229a.A06);
        c22930Au2A05.A2P(this.A02);
        c22930Au2A05.A2M(true);
        c22930Au2A05.A0Z(0.0f);
        c22930Au2A05.A2S(this.A07);
        c22930Au2A05.A2Q(this.A03);
        AbstractC165617oR.A1L(c22930Au2A05, C187118rD.A00(this, 20));
        ((AbstractC88894Cm) c22930Au2A05).A00.A0J().A0g(true);
        c22930Au2A05.A1y(AnonymousClass277.TOP, this.A01);
        c22930Au2A05.A1y(AnonymousClass277.BOTTOM, this.A00);
        c22930Au2A05.A2C("multi_select_component_animation_key");
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) this.A05).A00;
        c22930Au2A05.A2L((!(interfaceC164647mX instanceof C5W2) || (c5w2 = (C5W2) interfaceC164647mX) == null) ? "" : c5w2.A03);
        return c22930Au2A05.A2N();
    }
}
