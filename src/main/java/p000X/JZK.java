package p000X;

/* loaded from: classes8.dex */
public final class JZK {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public JZK(String str, String str2, String str3, String str4) {
        C18P.A1I(str, str2);
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
        this.A00 = str4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZK) {
                JZK jzk = (JZK) obj;
                if (!C24750yX.areEqual(this.A02, jzk.A02) || !C24750yX.areEqual(this.A03, jzk.A03) || !C24750yX.areEqual(this.A01, jzk.A01) || !C24750yX.areEqual(this.A00, jzk.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A17("SourceAttributionLinkUIModel(title=", this.A02, ", uri=", this.A03, ", subtitle=", this.A01, ", favIconUrl=", this.A00);
    }
}
