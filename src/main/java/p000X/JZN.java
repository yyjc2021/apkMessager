package p000X;

/* loaded from: classes8.dex */
public final class JZN {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public JZN(String str, String str2, String str3, String str4, String str5) {
        this.A04 = str;
        this.A03 = str2;
        this.A00 = str3;
        this.A01 = str4;
        this.A02 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZN) {
                JZN jzn = (JZN) obj;
                if (!C24750yX.areEqual(this.A04, jzn.A04) || !C24750yX.areEqual(this.A03, jzn.A03) || !C24750yX.areEqual(this.A00, jzn.A00) || !C24750yX.areEqual(this.A01, jzn.A01) || !C24750yX.areEqual(this.A02, jzn.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupConsumptionCardEntity(title=");
        sbA0k.append(this.A04);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A03);
        sbA0k.append(", bottomSubtitle=");
        AbstractC36440HSv.A1J(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", mediaId=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
