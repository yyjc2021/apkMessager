package p000X;

/* loaded from: classes6.dex */
public final class DUI implements InterfaceC30165EAz {
    public final /* synthetic */ C1075453g A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C2JG A03;
    public final /* synthetic */ C2JG A04;
    public final /* synthetic */ C2JG A05;
    public final /* synthetic */ C2JG A06;
    public final /* synthetic */ C120855mo A07;
    public final /* synthetic */ C25224Bsb A08;
    public final /* synthetic */ C27547CxE A09;

    public DUI(C1075453g c1075453g, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C2JG c2jg6, C120855mo c120855mo, C25224Bsb c25224Bsb, C27547CxE c27547CxE) {
        this.A03 = c2jg;
        this.A04 = c2jg2;
        this.A01 = c2jg3;
        this.A08 = c25224Bsb;
        this.A07 = c120855mo;
        this.A00 = c1075453g;
        this.A06 = c2jg4;
        this.A05 = c2jg5;
        this.A09 = c27547CxE;
        this.A02 = c2jg6;
    }

    @Override // p000X.InterfaceC30165EAz
    public void CKM() {
        this.A02.A05(C29922E1p.A00);
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVD(float f) {
        if (AbstractC165627oS.A1Y(this.A01)) {
            return;
        }
        C25224Bsb c25224Bsb = this.A08;
        C27547CxE c27547CxE = this.A09;
        C25224Bsb.A06(this.A00, this.A06, this.A05, this.A03, this.A07, c25224Bsb, c27547CxE, f, true);
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVE() {
        this.A03.A01();
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVF() {
        this.A03.A02();
    }

    @Override // p000X.InterfaceC30165EAz
    public void CVG(float f) {
        C25224Bsb c25224Bsb = this.A08;
        C27547CxE c27547CxE = this.A09;
        C25224Bsb.A06(this.A00, this.A06, this.A05, this.A03, this.A07, c25224Bsb, c27547CxE, f, false);
    }

    @Override // p000X.InterfaceC30165EAz
    public void Cek() {
        long jRint;
        C25224Bsb c25224Bsb = this.A08;
        if (this.A07.A00() == null) {
            jRint = 0;
        } else {
            jRint = (long) Math.rint((c25224Bsb.A06.A00 - c25224Bsb.A00) * (r1.computeHorizontalScrollOffset() / (r1.computeHorizontalScrollRange() - r1.computeHorizontalScrollExtent())));
        }
        C1075453g c1075453g = this.A00;
        C2JG c2jg = this.A06;
        C2JG c2jg2 = this.A05;
        if (jRint != AnonymousClass001.A07(AbstractC22352AkD.A0m(c1075453g))) {
            Long lValueOf = Long.valueOf(jRint);
            c1075453g.A01(lValueOf);
            c2jg.A03(lValueOf);
            c2jg2.A01();
        }
        C27547CxE c27547CxE = this.A09;
        c27547CxE.A00(null, jRint * c27547CxE.A04, false);
    }

    @Override // p000X.InterfaceC30165EAz
    public void Cel(boolean z) {
        this.A03.A01();
        AbstractC22355AkG.A1P(this.A04, z);
        if (z) {
            this.A01.A02();
        }
    }

    @Override // p000X.InterfaceC30165EAz
    public void Cem() {
        this.A03.A02();
        this.A04.A02();
    }
}
