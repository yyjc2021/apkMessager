package p000X;

/* renamed from: X.2Sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51982Sb implements InterfaceC44603KzN {
    public final int A00;
    public final int A01;
    public final AbstractC36968HgI A02;
    public final C4FC A03;
    public final C2SY A04;
    public final boolean A05;
    public final boolean A06;

    public C51982Sb(AbstractC36968HgI abstractC36968HgI, C4FC c4fc, C2SY c2sy, int i, int i2, boolean z, boolean z2) {
        if (i == 1 && i2 != Integer.MIN_VALUE && i2 != -1 && i2 != Integer.MAX_VALUE) {
            throw AnonymousClass001.A0q("Only snap to start is implemented for vertical lists");
        }
        this.A00 = i;
        this.A05 = z;
        this.A06 = z2;
        this.A01 = i2;
        this.A02 = abstractC36968HgI;
        this.A04 = c2sy == null ? C2SW.A0B : c2sy;
        this.A03 = c4fc == null ? C2SW.A0A : c4fc;
    }

    @Override // p000X.InterfaceC44603KzN
    public /* bridge */ /* synthetic */ C47X A3p() {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 1;
        c2sw.A08 = false;
        c2sw.A09 = false;
        c2sw.A02 = Integer.MIN_VALUE;
        c2sw.A07 = C2SW.A0B;
        c2sw.A00 = Integer.MAX_VALUE;
        c2sw.A03 = 1;
        c2sw.A04 = 0;
        c2sw.A01 = this.A00;
        c2sw.A08 = this.A05;
        c2sw.A09 = this.A06;
        c2sw.A02 = this.A01;
        c2sw.A07 = this.A04;
        c2sw.A06 = this.A03;
        c2sw.A05 = this.A02;
        return c2sw;
    }

    @Override // p000X.InterfaceC44603KzN
    public AnonymousClass476 Avq(C41681s6 c41681s6) {
        return this.A03.AKn(c41681s6.A0C, this.A00, this.A05, this.A06);
    }

    @Override // p000X.InterfaceC44603KzN
    public int B3a() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44603KzN
    public C2SY B95() {
        return this.A04;
    }

    @Override // p000X.InterfaceC44603KzN
    public boolean BB0() {
        return this.A05;
    }

    @Override // p000X.InterfaceC44603KzN
    public AbstractC36968HgI BES() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44603KzN
    public int BET() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44603KzN
    public boolean BF7() {
        return this.A06;
    }
}
