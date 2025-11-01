package p000X;

/* renamed from: X.3RH */
/* loaded from: classes2.dex */
public final class C3RH implements InterfaceC44513Kxv {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;

    @Override // p000X.InterfaceC44513Kxv
    public void A4w(C4Ln c4Ln, int i, int i2) {
        C24750yX.A0G(c4Ln, 0);
        int i3 = this.A06;
        int i4 = this.A05;
        if (this.A01 == 1) {
            i = i2;
        }
        this.A06 = Math.max(i3, i4 + i);
        if (!c4Ln.BXt()) {
            int iBF3 = this.A04 + c4Ln.BF3();
            this.A04 = iBF3;
            if (iBF3 != this.A02) {
                return;
            }
        }
        this.A04 = 0;
        this.A05 = this.A06;
    }

    @Override // p000X.InterfaceC44513Kxv
    public int Aop() {
        return this.A06;
    }

    @Override // p000X.InterfaceC44513Kxv
    public boolean DLN() {
        return this.A06 < (this.A01 == 1 ? this.A00 : this.A03);
    }
}
