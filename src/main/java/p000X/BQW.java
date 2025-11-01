package p000X;

/* loaded from: classes6.dex */
public final class BQW extends C0JW {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQW) {
                BQW bqw = (BQW) obj;
                if (this.A04 != bqw.A04 || !C24750yX.areEqual(this.A09, bqw.A09) || !C24750yX.areEqual(this.A08, bqw.A08) || !C24750yX.areEqual(this.A07, bqw.A07) || !C24750yX.areEqual(this.A06, bqw.A06) || !C24750yX.areEqual(this.A05, bqw.A05) || this.A00 != bqw.A00 || this.A01 != bqw.A01 || this.A03 != bqw.A03 || this.A02 != bqw.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A01, (AnonymousClass001.A04(this.A05, (AnonymousClass001.A04(this.A07, (AnonymousClass001.A04(this.A09, AnonymousClass002.A00(this.A04)) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A04(this.A06)) * 31) + this.A00) * 31));
        long j = this.A02;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }
}
