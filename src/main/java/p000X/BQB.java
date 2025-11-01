package p000X;

/* loaded from: classes6.dex */
public final class BQB extends C0JW {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQB) {
                BQB bqb = (BQB) obj;
                if (this.A03 != bqb.A03 || this.A02 != bqb.A02 || this.A05 != bqb.A05 || this.A04 != bqb.A04 || this.A00 != bqb.A00 || this.A01 != bqb.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A02), this.A05), this.A04) + AbstractC56782gY.A00()) * 31) + this.A00) * 31, this.A01);
    }
}
