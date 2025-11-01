package p000X;

/* renamed from: X.AFo */
/* loaded from: classes5.dex */
public final class C21285AFo implements C4ZH {

    /* renamed from: $t */
    public final int f803$t = 0;
    public final Object A00;

    public C21285AFo(C8RA c8ra) {
        this.A00 = c8ra;
    }

    @Override // p000X.C4ZH
    public void C4R() {
        if (this.f803$t != 0) {
            C97k c97k = (C97k) ((InterfaceC21897AcH) this.A00);
            c97k.A01.sendFailureCallback();
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(c97k.A00.A03);
            AbstractC22375Akb.A01(abstractC22375Akb, new C22396Akw(abstractC22375Akb, 2));
            return;
        }
        InterfaceC22240AiK interfaceC22240AiK = ((C8RA) this.A00).A00;
        if (interfaceC22240AiK != null) {
            interfaceC22240AiK.CGN();
        }
    }

    @Override // p000X.C4ZH
    public void CXd(long j) {
        if (this.f803$t != 0) {
            C97k c97k = (C97k) ((InterfaceC21897AcH) this.A00);
            c97k.A01.sendSuccessCallback();
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(c97k.A00.A03);
            AbstractC22375Akb.A01(abstractC22375Akb, new C22396Akw(abstractC22375Akb, 3));
            return;
        }
        InterfaceC22240AiK interfaceC22240AiK = ((C8RA) this.A00).A00;
        if (interfaceC22240AiK != null) {
            interfaceC22240AiK.CGO();
        }
    }

    public C21285AFo(InterfaceC21897AcH interfaceC21897AcH) {
        this.A00 = interfaceC21897AcH;
    }
}
