package p000X;

/* renamed from: X.59F */
/* loaded from: classes4.dex */
public final class C59F implements C47X {
    public AbstractC36968HgI A06;
    public InterfaceC162257iR A07;
    public static final C2SY A0D = new C2SX().A00();
    public static final InterfaceC162257iR A0C = new C59G();
    public int A02 = 1;
    public int A01 = 2;
    public boolean A0A = false;
    public boolean A0B = false;
    public boolean A09 = false;
    public C2SY A08 = A0D;
    public int A00 = Integer.MAX_VALUE;
    public int A04 = 1;
    public int A03 = Integer.MIN_VALUE;
    public int A05 = 0;

    @Override // p000X.C47X
    /* renamed from: A00 */
    public C59H ACS() {
        AbstractC36968HgI abstractC36968HgIA01 = this.A06;
        if (abstractC36968HgIA01 == null) {
            int i = this.A03;
            int i2 = this.A00;
            int i3 = this.A04;
            int i4 = this.A05;
            abstractC36968HgIA01 = null;
            if (i != Integer.MIN_VALUE) {
                abstractC36968HgIA01 = AbstractC51972Sa.A01(i, i2, i3, i4);
            }
        }
        int i5 = this.A02;
        int i6 = this.A01;
        boolean z = this.A0A;
        boolean z2 = this.A0B;
        C59H c59h = new C59H(abstractC36968HgIA01, this.A07, this.A08, i5, i6, this.A03, z, z2, this.A09);
        int i7 = c59h.A02;
        if (c59h.A01 != 1 || i7 == Integer.MIN_VALUE || i7 == -1) {
            return c59h;
        }
        throw AnonymousClass001.A0q(C18M.A00(815));
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void CgJ(int i) {
        this.A02 = i;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void Clj(C2SY c2sy) {
        this.A08 = c2sy;
    }

    @Override // p000X.C47X
    public /* bridge */ /* synthetic */ void Cso() {
        this.A0A = false;
    }
}
