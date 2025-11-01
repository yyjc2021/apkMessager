package p000X;

/* renamed from: X.R0h, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54313R0h implements InterfaceC55853Rr5 {
    public int A00;
    public int A01;
    public C6OJ A02;
    public int A03;
    public int A04;

    @Override // p000X.InterfaceC55853Rr5
    public int Aoz() {
        return -1;
    }

    @Override // p000X.InterfaceC55853Rr5
    public int BBY() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55853Rr5
    public int Ckz() {
        int i = this.A00;
        if (i == 8) {
            return this.A02.A0B();
        }
        if (i == 16) {
            return this.A02.A0G();
        }
        int i2 = this.A04;
        this.A04 = i2 + 1;
        if (i2 % 2 != 0) {
            return this.A03 & 15;
        }
        int iA0B = this.A02.A0B();
        this.A03 = iA0B;
        return (iA0B & 240) >> 4;
    }
}
