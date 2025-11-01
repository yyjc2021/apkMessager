package p000X;

/* loaded from: classes6.dex */
public final class BQ4 extends C0JW {
    public float A00;
    public int A01;
    public int A02;
    public int A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ4) {
                BQ4 bq4 = (BQ4) obj;
                if (this.A02 != bq4.A02 || this.A03 != bq4.A03 || Float.compare(this.A00, bq4.A00) != 0 || this.A01 != bq4.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(((this.A02 * 31) + this.A03) * 31 * 31 * 31, this.A00) + this.A01;
    }
}
