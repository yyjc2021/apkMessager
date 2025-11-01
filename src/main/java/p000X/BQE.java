package p000X;

/* loaded from: classes6.dex */
public final class BQE extends C0JW {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQE) {
                BQE bqe = (BQE) obj;
                if (Float.compare(this.A00, bqe.A00) != 0 || Float.compare(this.A05, bqe.A05) != 0 || Float.compare(this.A04, bqe.A04) != 0 || Float.compare(this.A01, bqe.A01) != 0 || Float.compare(this.A03, bqe.A03) != 0 || Float.compare(this.A02, bqe.A02) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(C18N.A01(Float.floatToIntBits(this.A00) * 31, this.A05), this.A04), this.A01), this.A03) + Float.floatToIntBits(this.A02);
    }
}
