package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class MZW {
    public String A00;
    public String A01;
    public String A02;
    public Map A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZW) {
                MZW mzw = (MZW) obj;
                if (!C24750yX.areEqual(this.A00, mzw.A00) || !C24750yX.areEqual(this.A01, mzw.A01) || !C24750yX.areEqual(this.A02, mzw.A02) || !C24750yX.areEqual(this.A03, mzw.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A01, C18P.A05(this.A00) * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VerifyAuthFactor(authType=");
        sbA0k.append(this.A00);
        sbA0k.append(", paymentType=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(54));
        sbA0k.append(this.A02);
        sbA0k.append(", authParam=");
        sbA0k.append(this.A03);
        sbA0k.append(", targetAccountId=");
        return AbstractC22360AkL.A0t(null, sbA0k);
    }
}
