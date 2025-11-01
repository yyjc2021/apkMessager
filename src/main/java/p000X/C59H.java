package p000X;

/* renamed from: X.59H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59H implements InterfaceC44603KzN {
    public final int A00;
    public final int A01;
    public final int A02;
    public final AbstractC36968HgI A03;
    public final InterfaceC162257iR A04;
    public final C2SY A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C59H(AbstractC36968HgI abstractC36968HgI, InterfaceC162257iR interfaceC162257iR, C2SY c2sy, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.A01 = i;
        this.A00 = i2;
        this.A07 = z;
        this.A08 = z2;
        this.A05 = c2sy;
        this.A06 = z3;
        this.A04 = interfaceC162257iR == null ? C59F.A0C : interfaceC162257iR;
        this.A02 = i3;
        this.A03 = abstractC36968HgI;
    }

    @Override // p000X.InterfaceC44603KzN
    public /* bridge */ /* synthetic */ C47X A3p() {
        C59F c59f = new C59F();
        c59f.A02 = 1;
        c59f.A01 = 2;
        c59f.A0A = false;
        c59f.A0B = false;
        c59f.A09 = false;
        c59f.A08 = C59F.A0D;
        c59f.A00 = Integer.MAX_VALUE;
        c59f.A04 = 1;
        c59f.A03 = Integer.MIN_VALUE;
        c59f.A05 = 0;
        c59f.A02 = this.A01;
        c59f.A01 = this.A00;
        c59f.A0A = this.A07;
        c59f.A0B = this.A08;
        c59f.A09 = this.A06;
        c59f.A08 = this.A05;
        c59f.A07 = this.A04;
        c59f.A03 = this.A02;
        c59f.A06 = this.A03;
        return c59f;
    }

    @Override // p000X.InterfaceC44603KzN
    public AnonymousClass476 Avq(C41681s6 c41681s6) {
        return this.A04.AKU(c41681s6.A0C, this.A00, this.A01, this.A07, this.A06);
    }

    @Override // p000X.InterfaceC44603KzN
    public int B3a() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44603KzN
    public C2SY B95() {
        return this.A05;
    }

    @Override // p000X.InterfaceC44603KzN
    public boolean BB0() {
        return this.A07;
    }

    @Override // p000X.InterfaceC44603KzN
    public AbstractC36968HgI BES() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44603KzN
    public int BET() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44603KzN
    public boolean BF7() {
        return this.A08;
    }
}
