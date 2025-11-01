package p000X;

/* loaded from: classes6.dex */
public final class CZ5 {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZ5) {
                CZ5 cz5 = (CZ5) obj;
                if (!C24750yX.areEqual(this.A00, cz5.A00) || !C24750yX.areEqual(this.A01, cz5.A01) || !C24750yX.areEqual(this.A02, cz5.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        return AbstractC10760Rg.A14("MetaAiTransparencyData(adminText=", this.A00, ", ctaText=", this.A01, ", ctaUrl=", this.A02, ')');
    }
}
