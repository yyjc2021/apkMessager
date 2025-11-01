package p000X;

/* loaded from: classes6.dex */
public final class BQ0 extends C0JW {
    public double A00;
    public int A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ0) {
                BQ0 bq0 = (BQ0) obj;
                if (this.A01 != bq0.A01 || this.A02 != bq0.A02 || Double.compare(this.A00, bq0.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(this.A01 * 31, this.A02) + AbstractC123145qx.A00(this.A00);
    }
}
