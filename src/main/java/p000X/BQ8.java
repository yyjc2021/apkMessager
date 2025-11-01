package p000X;

/* loaded from: classes6.dex */
public final class BQ8 extends C0JW {
    public C5VO A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQ8) {
                BQ8 bq8 = (BQ8) obj;
                if (this.A04 != bq8.A04 || !C24750yX.areEqual(this.A03, bq8.A03) || this.A00 != bq8.A00 || !C24750yX.areEqual(this.A01, bq8.A01) || !C24750yX.areEqual(this.A02, bq8.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A03, AbstractC93734aB.A06(this.A04)))));
    }
}
