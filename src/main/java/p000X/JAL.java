package p000X;

/* loaded from: classes8.dex */
public final class JAL {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAL) {
                JAL jal = (JAL) obj;
                if (!C24750yX.areEqual(this.A03, jal.A03) || !C24750yX.areEqual(this.A01, jal.A01) || !C24750yX.areEqual(this.A00, jal.A00) || !C24750yX.areEqual(this.A02, jal.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A03) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        return AbstractC10760Rg.A17("SourceAttributionQueryUIModel(query=", this.A03, AbstractC22351AkC.A00(200), this.A01, ", attributionDomain=", this.A00, ", iconUrl=", this.A02);
    }
}
