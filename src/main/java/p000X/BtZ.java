package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BtZ extends C4DG {
    public final int A00;
    public final long A01;
    public final JLD A02;
    public final InterfaceC44629Kzn A03;
    public final C22518Amw A04;
    public final boolean A05;
    public final long A06;
    public final C1GB A07;
    public final C29X A08;
    public final boolean A09;

    public BtZ(C1GB c1gb, C29X c29x, JLD jld, InterfaceC44629Kzn interfaceC44629Kzn, C22518Amw c22518Amw, int i, long j, long j2, boolean z, boolean z2) {
        this.A07 = c1gb;
        this.A05 = z;
        this.A09 = z2;
        this.A00 = i;
        this.A06 = j;
        this.A01 = j2;
        this.A02 = jld;
        this.A04 = c22518Amw;
        this.A03 = interfaceC44629Kzn;
        this.A08 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        int iA02 = AbstractC22356AkH.A02(c49352Fl, this.A06);
        AnonymousClass050 anonymousClass050 = (AnonymousClass050) C2J4.A00(c49352Fl, new HTR(45, c49352Fl, this), AbstractC93744aC.A1a(false));
        C1GB c1gb = this.A07;
        C41681s6 c41681s6 = c49352Fl.A06;
        C03R c03rA00 = AbstractC36759Hcp.A00(C41681s6.A00(c41681s6), c1gb, c49352Fl, c41681s6.A07, anonymousClass050);
        Object obj = c03rA00.first;
        C2G5 c2g5 = (C2G5) c03rA00.second;
        C2JG c2jgA00 = C2JB.A00(c49352Fl, new HTR(46, c49352Fl, this));
        boolean z = this.A09;
        C24750yX.A0G(c2g5, 1);
        KGH kgh = new KGH();
        kgh.A00 = c2g5;
        kgh.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(this.A08, kgh, new C49402Fq(AbstractC22358AkJ.A0p(C28324DUs.A00, false), C29141Dno.A00, new C22829AsN(iA02, 1, c2jgA00, this, obj), c49352Fl.A02()));
    }
}
