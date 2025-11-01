package p000X;

/* loaded from: classes6.dex */
public final class BQK extends C0JW {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQK) {
                BQK bqk = (BQK) obj;
                if (!C24750yX.areEqual(this.A02, bqk.A02) || !C24750yX.areEqual(this.A00, bqk.A00) || this.A06 != bqk.A06 || !C24750yX.areEqual(this.A04, bqk.A04) || !C24750yX.areEqual(this.A05, bqk.A05) || !C24750yX.areEqual(this.A03, bqk.A03) || !C24750yX.areEqual(this.A01, bqk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, (AbstractC56782gY.A01(AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A02)), this.A06) + C18P.A05(this.A04)) * 31)));
    }
}
