package p000X;

/* renamed from: X.6Bm */
/* loaded from: classes4.dex */
public final class C130376Bm implements InterfaceC22347Ak8 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final boolean A05;
    public final boolean A06;

    public C130376Bm(int i, int i2, int i3, long j, long j2, boolean z, boolean z2) {
        this.A00 = i;
        this.A05 = z;
        this.A06 = z2;
        this.A03 = j;
        this.A01 = i2;
        this.A02 = i3;
        this.A04 = j2;
    }

    @Override // p000X.InterfaceC22186AhF
    public int Apc() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22186AhF
    public boolean Ar6() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22186AhF
    public boolean Ar7() {
        return this.A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C130376Bm) {
                C130376Bm c130376Bm = (C130376Bm) obj;
                if (this.A00 != c130376Bm.A00 || this.A05 != c130376Bm.A05 || this.A06 != c130376Bm.A06 || this.A03 != c130376Bm.A03 || this.A01 != c130376Bm.A01 || this.A02 != c130376Bm.A02 || this.A04 != c130376Bm.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01((((C2N6.A01(C2N6.A02(C2N6.A02(this.A00 + 31, this.A05), this.A06), this.A03) * 31) + this.A01) * 31) + this.A02, this.A04);
    }
}
