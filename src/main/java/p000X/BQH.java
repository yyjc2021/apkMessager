package p000X;

/* loaded from: classes6.dex */
public final class BQH extends C0JW {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQH) {
                BQH bqh = (BQH) obj;
                if (!C24750yX.areEqual(this.A06, bqh.A06) || !C24750yX.areEqual(this.A05, bqh.A05) || !C24750yX.areEqual(this.A04, bqh.A04) || this.A00 != bqh.A00 || this.A01 != bqh.A01 || !C24750yX.areEqual(this.A03, bqh.A03) || !C24750yX.areEqual(this.A02, bqh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, (((AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A06))) + this.A00) * 31) + this.A01) * 31) + C18P.A05(this.A02);
    }
}
