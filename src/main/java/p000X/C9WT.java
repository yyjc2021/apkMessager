package p000X;

/* renamed from: X.9WT */
/* loaded from: classes5.dex */
public final class C9WT extends AnonymousClass794 implements InterfaceC112105Nb {
    public final C112135Ne A01;
    public final C112225Nn A02;
    public final C7M1 A03;
    public final C5Nu A04;
    public final AnonymousClass289 A06;
    public final InterfaceC112105Nb A07;
    public C112255Nq A00 = C112255Nq.A01;
    public final HOW A05 = new AK5(this, 0);

    public C9WT(C7M1 c7m1, C112135Ne c112135Ne, InterfaceC112105Nb interfaceC112105Nb, C112225Nn c112225Nn) {
        this.A07 = interfaceC112105Nb;
        this.A03 = c7m1;
        this.A02 = c112225Nn;
        this.A01 = c112135Ne;
        this.A04 = new C5Nu(interfaceC112105Nb, c7m1, new C22595AoE(this, 1));
        this.A06 = interfaceC112105Nb.Auy();
    }

    @Override // p000X.AnonymousClass794
    public void A08(HOW how) {
        how.CHP(this.A00);
        C112135Ne c112135Ne = this.A01;
        C112225Nn c112225Nn = this.A02;
        int i = c112225Nn.A00;
        ((C112185Nj) C273418w.A0D(c112135Ne.A04)).A01(c112225Nn.A01, i, "on_observer_added");
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        this.A04.A6p(this.A05);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        this.A04.Cp8(this.A05);
    }

    @Override // p000X.InterfaceC22134AgK
    public void AFN(boolean z) {
        this.A03.AFN(z);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A06;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i == 2) {
            this.A07.CrH(i);
        }
        this.A03.CrH(i);
        if (i != 3) {
            C112135Ne c112135Ne = this.A01;
            int i2 = this.A02.A00;
            c112135Ne.A05(i == 2 ? C0RG.A00 : C0RG.A01, AbstractC130696Cx.A00(i), i2);
        }
    }

    @Override // p000X.InterfaceC22134AgK
    public void DHY(String str) {
        C24750yX.A0G(str, 0);
        this.A03.DHY(str);
    }
}
