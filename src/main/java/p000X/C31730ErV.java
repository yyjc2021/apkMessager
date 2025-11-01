package p000X;

/* renamed from: X.ErV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31730ErV extends C0JW {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31730ErV) {
                C31730ErV c31730ErV = (C31730ErV) obj;
                if (this.A00 != c31730ErV.A00 || this.A02 != c31730ErV.A02 || this.A03 != c31730ErV.A03 || this.A04 != c31730ErV.A04 || this.A01 != c31730ErV.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A02, this.A00 * 31)), this.A04);
        long j = this.A01;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }
}
