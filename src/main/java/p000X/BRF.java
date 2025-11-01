package p000X;

/* loaded from: classes6.dex */
public final class BRF extends C0JW {
    public String A05 = null;
    public String A03 = null;
    public Long A00 = null;
    public String A04 = null;
    public Long A01 = null;
    public String A06 = null;
    public String A02 = null;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRF) {
                BRF brf = (BRF) obj;
                if (!C24750yX.areEqual(this.A05, brf.A05) || !C24750yX.areEqual(this.A03, brf.A03) || !C24750yX.areEqual(this.A00, brf.A00) || !C24750yX.areEqual(this.A04, brf.A04) || !C24750yX.areEqual(this.A01, brf.A01) || !C24750yX.areEqual(this.A06, brf.A06) || !C24750yX.areEqual(this.A02, brf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((C18P.A05(this.A05) * 31) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A04(this.A02);
    }
}
