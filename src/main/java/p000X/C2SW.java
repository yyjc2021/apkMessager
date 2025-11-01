package p000X;

/* renamed from: X.2SW */
/* loaded from: classes2.dex */
public final class C2SW implements C47X {
    public AbstractC36968HgI A05;
    public C4FC A06;
    public static final C2SY A0B = new C2SX().A00();
    public static final C4FC A0A = new C2SZ();
    public int A01 = 1;
    public boolean A08 = false;
    public boolean A09 = false;
    public int A02 = Integer.MIN_VALUE;
    public C2SY A07 = A0B;
    public int A00 = Integer.MAX_VALUE;
    public int A03 = 1;
    public int A04 = 0;

    @Override // p000X.C47X
    /* renamed from: A00 */
    public C51982Sb ACS() {
        AbstractC36968HgI abstractC36968HgIA01 = this.A05;
        if (abstractC36968HgIA01 == null) {
            int i = this.A02;
            int i2 = this.A00;
            int i3 = this.A03;
            int i4 = this.A04;
            abstractC36968HgIA01 = null;
            if (i != Integer.MIN_VALUE) {
                abstractC36968HgIA01 = AbstractC51972Sa.A01(i, i2, i3, i4);
            }
        }
        int i5 = this.A01;
        boolean z = this.A08;
        boolean z2 = this.A09;
        int i6 = this.A02;
        C51982Sb c51982Sb = new C51982Sb(abstractC36968HgIA01, this.A06, this.A07, i5, i6, z, z2);
        int i7 = c51982Sb.A01;
        if (c51982Sb.A00 != 1 || i7 == Integer.MIN_VALUE || i7 == -1 || i7 == Integer.MAX_VALUE) {
            return c51982Sb;
        }
        throw AnonymousClass001.A0q("Only snap to start is implemented for vertical lists");
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void CgJ(int i) {
        this.A01 = i;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void Clj(C2SY c2sy) {
        this.A07 = c2sy;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void Cso() {
        this.A08 = false;
    }
}
