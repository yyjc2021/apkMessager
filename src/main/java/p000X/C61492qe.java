package p000X;

/* renamed from: X.2qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61492qe extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C61492qe(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A06 = z;
        this.A03 = z2;
        this.A05 = z3;
        this.A04 = z4;
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C61492qe) {
                C61492qe c61492qe = (C61492qe) obj;
                if (this.A06 != c61492qe.A06 || this.A03 != c61492qe.A03 || this.A05 != c61492qe.A05 || this.A04 != c61492qe.A04 || this.A02 != c61492qe.A02 || this.A00 != c61492qe.A00 || this.A01 != c61492qe.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A02(this.A06) * 31, this.A03), this.A05), this.A04) + this.A02) * 31) + this.A00) * 31) + this.A01;
    }
}
