package p000X;

/* loaded from: classes6.dex */
public final class CZ4 {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ4) {
                CZ4 cz4 = (CZ4) obj;
                if (!C24750yX.areEqual(this.A00, cz4.A00) || !C24750yX.areEqual(this.A01, cz4.A01) || !C24750yX.areEqual(this.A02, cz4.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        return AbstractC10760Rg.A14("MetaAiMemoryNotificationsData(adminText=", this.A00, ", ctaText=", this.A01, ", ctaUrl=", this.A02, ')');
    }
}
