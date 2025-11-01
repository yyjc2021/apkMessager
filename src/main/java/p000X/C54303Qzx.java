package p000X;

/* renamed from: X.Qzx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54303Qzx implements InterfaceC56080RvV {
    public long A00;
    public long A01;
    public long A02;
    public QS4 A03;

    @Override // p000X.InterfaceC56080RvV
    public long Aed() {
        long j = this.A00;
        if (j < this.A01 || j > this.A02) {
            throw AnonymousClass001.A14();
        }
        return this.A03.A03(j);
    }

    @Override // p000X.InterfaceC56080RvV
    public long Aef() {
        long j = this.A00;
        if (j < this.A01 || j > this.A02) {
            throw AnonymousClass001.A14();
        }
        return InterfaceC56096Rvl.A00(this.A03, j);
    }

    @Override // p000X.InterfaceC56080RvV
    public boolean BlR() {
        this.A00 = this.A00 + 1;
        return !C18O.A1T((r3 > this.A02 ? 1 : (r3 == this.A02 ? 0 : -1)));
    }
}
