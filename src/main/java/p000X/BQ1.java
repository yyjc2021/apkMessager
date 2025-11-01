package p000X;

/* loaded from: classes6.dex */
public final class BQ1 extends C0JW {
    public int A00;
    public long A01;
    public long A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ1) {
                BQ1 bq1 = (BQ1) obj;
                if (this.A00 != bq1.A00 || this.A02 != bq1.A02 || this.A01 != bq1.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A02, this.A00 * 31);
        long j = this.A01;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }
}
