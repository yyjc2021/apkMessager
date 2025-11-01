package p000X;

/* loaded from: classes6.dex */
public final class BQ5 extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public long A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ5) {
                BQ5 bq5 = (BQ5) obj;
                if (this.A00 != bq5.A00 || this.A01 != bq5.A01 || this.A02 != bq5.A02 || this.A03 != bq5.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A00 * 31) + this.A01) * 31) + this.A02) * 31) + C18O.A00(this.A03);
    }
}
