package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N3G {
    public String A04 = null;
    public String A01 = null;
    public String A02 = null;
    public String A03 = null;
    public String A00 = null;

    public N3G() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3G) {
                N3G n3g = (N3G) obj;
                if (!C24750yX.areEqual(this.A04, n3g.A04) || !C24750yX.areEqual(this.A01, n3g.A01) || !C24750yX.areEqual(this.A02, n3g.A02) || !C24750yX.areEqual(this.A03, n3g.A03) || !C24750yX.areEqual(this.A00, n3g.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31 * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ServerKeyQuery(targetAccountId=");
        sbA0k.append(this.A04);
        sbA0k.append(", otcSessionId=");
        sbA0k.append(this.A01);
        sbA0k.append(", otcType=");
        sbA0k.append(this.A02);
        sbA0k.append(", receiverId=");
        sbA0k.append((String) null);
        sbA0k.append(", paymentType=");
        sbA0k.append(this.A03);
        sbA0k.append(", id=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
