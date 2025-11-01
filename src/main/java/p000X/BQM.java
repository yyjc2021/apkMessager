package p000X;

/* loaded from: classes6.dex */
public final class BQM extends C0JW {
    public CMH A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BQM) {
                BQM bqm = (BQM) obj;
                if (this.A00 != bqm.A00 || !C24750yX.areEqual(this.A02, bqm.A02) || !C24750yX.areEqual(this.A03, bqm.A03) || !C24750yX.areEqual(this.A05, bqm.A05) || !C24750yX.areEqual(this.A06, bqm.A06) || !C24750yX.areEqual(this.A07, bqm.A07) || !C24750yX.areEqual(this.A01, bqm.A01) || !C24750yX.areEqual(this.A04, bqm.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((AnonymousClass001.A00(this.A00) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A04);
    }
}
