package p000X;

/* renamed from: X.3RG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3RG implements InterfaceC44513Kxv {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    @Override // p000X.InterfaceC44513Kxv
    public void A4w(C4Ln c4Ln, int i, int i2) {
        int i3 = this.A03;
        if (this.A01 == 1) {
            i = i2;
        }
        this.A03 = i3 + i;
    }

    @Override // p000X.InterfaceC44513Kxv
    public int Aop() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44513Kxv
    public boolean DLN() {
        return this.A03 < (this.A01 == 1 ? this.A00 : this.A02);
    }
}
