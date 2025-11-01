package p000X;

/* loaded from: classes9.dex */
public final class MZU {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZU) {
                MZU mzu = (MZU) obj;
                if (!C24750yX.areEqual(this.A02, mzu.A02) || !C24750yX.areEqual(this.A00, mzu.A00) || !C24750yX.areEqual(this.A01, mzu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A02) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A14("FxThirdPartyOAuthResult(state=", this.A02, ", authCode=", this.A00, ", error=", this.A01, ')');
    }
}
