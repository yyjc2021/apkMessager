package p000X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.AsM */
/* loaded from: classes6.dex */
public final class C22828AsM extends C4DG {
    public final int A00;
    public final long A01;
    public final InterfaceC44629Kzn A02;
    public final JLH A03;
    public final Function2 A04;
    public final Function3 A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final long A0B;
    public final C1GB A0C;
    public final C29X A0D;
    public final boolean A0E;

    public C22828AsM(C1GB c1gb, C29X c29x, InterfaceC44629Kzn interfaceC44629Kzn, JLH jlh, Function2 function2, Function3 function3, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C24750yX.A0G(c1gb, 15);
        this.A08 = z;
        this.A07 = z2;
        this.A0A = z3;
        this.A0E = z4;
        this.A09 = z5;
        this.A00 = 1;
        this.A0B = j;
        this.A01 = j2;
        this.A03 = jlh;
        this.A05 = function3;
        this.A04 = function2;
        this.A02 = interfaceC44629Kzn;
        this.A06 = z6;
        this.A0C = c1gb;
        this.A0D = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        int iA02 = AbstractC22356AkH.A02(c49352Fl, this.A0B);
        AnonymousClass050 anonymousClass050 = (AnonymousClass050) C2J4.A00(c49352Fl, new HTR(48, c49352Fl, this), AbstractC93744aC.A1a(this.A06));
        C1GB c1gb = this.A0C;
        C41681s6 c41681s6 = c49352Fl.A06;
        C03R c03rA00 = AbstractC36759Hcp.A00(C41681s6.A00(c41681s6), c1gb, c49352Fl, c41681s6.A07, anonymousClass050);
        Object obj = c03rA00.first;
        C2G5 c2g5 = (C2G5) c03rA00.second;
        C2JG c2jgA00 = C2JB.A00(c49352Fl, new HTR(49, c49352Fl, this));
        return new C2G1(this.A0D, new C36760Hcq(c2g5, this.A0E), new C49402Fq(AbstractC22358AkJ.A0p(C28325DUt.A00, false), C22834AsS.A00, new C22829AsN(iA02, 2, c2jgA00, this, obj), c49352Fl.A02()));
    }
}
