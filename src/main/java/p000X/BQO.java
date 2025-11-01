package p000X;

/* loaded from: classes6.dex */
public final class BQO extends C0JW {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQO) {
                BQO bqo = (BQO) obj;
                if (this.A01 != bqo.A01 || this.A02 != bqo.A02 || this.A03 != bqo.A03 || this.A05 != bqo.A05 || this.A04 != bqo.A04 || this.A06 != bqo.A06 || this.A07 != bqo.A07 || Float.compare(this.A00, bqo.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((this.A01 * 31) + this.A02) * 31) + this.A03) * 31) + this.A05) * 31) + this.A04) * 31) + this.A06) * 31) + this.A07) * 31) + Float.floatToIntBits(this.A00);
    }
}
