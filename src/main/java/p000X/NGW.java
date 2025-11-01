package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class NGW {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final Map A05;
    public final boolean A06;

    public NGW(String str, String str2, String str3, String str4, String str5, Map map, boolean z) {
        this.A01 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A05 = map;
        this.A00 = str5;
        this.A06 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NGW) {
                NGW ngw = (NGW) obj;
                if (!C24750yX.areEqual(this.A01, ngw.A01) || !C24750yX.areEqual(this.A02, ngw.A02) || !C24750yX.areEqual(this.A03, ngw.A03) || !C24750yX.areEqual(this.A04, ngw.A04) || !C24750yX.areEqual(this.A05, ngw.A05) || !C24750yX.areEqual(this.A00, ngw.A00) || this.A06 != ngw.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((((((((((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31 * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A04(this.A00)) * 31, this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PttRequestParams(paymentAccountId=");
        sbA0k.append(this.A01);
        sbA0k.append(", paymentOtcSessionId=");
        sbA0k.append(this.A02);
        sbA0k.append(", paymentOtcType=");
        sbA0k.append(this.A03);
        sbA0k.append(", paymentType=");
        sbA0k.append(this.A04);
        sbA0k.append(", receiverId=");
        sbA0k.append((String) null);
        sbA0k.append(", loggingData=");
        sbA0k.append(this.A05);
        sbA0k.append(", id=");
        sbA0k.append(this.A00);
        sbA0k.append(", enforceOptionalServerKey=");
        return AbstractC36440HSv.A0i(sbA0k, this.A06);
    }

    public NGW() {
        this(null, null, null, null, null, null, false);
    }
}
