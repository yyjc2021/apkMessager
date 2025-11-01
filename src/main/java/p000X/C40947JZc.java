package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZc */
/* loaded from: classes8.dex */
public final class C40947JZc {
    public C41746Jmr A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public List A05;

    public C40947JZc() {
        C17700kr c17700kr = C17700kr.A00;
        C41746Jmr c41746Jmr = new C41746Jmr(null, true);
        C24750yX.A0G(c17700kr, 1);
        this.A05 = c17700kr;
        this.A00 = c41746Jmr;
        this.A02 = null;
        this.A03 = null;
        this.A04 = null;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40947JZc) {
                C40947JZc c40947JZc = (C40947JZc) obj;
                if (!C24750yX.areEqual(this.A05, c40947JZc.A05) || !C24750yX.areEqual(this.A00, c40947JZc.A00) || !C24750yX.areEqual(this.A02, c40947JZc.A02) || !C24750yX.areEqual(this.A03, c40947JZc.A03) || !C24750yX.areEqual(this.A04, c40947JZc.A04) || !C24750yX.areEqual(this.A01, c40947JZc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(this.A00, C18N.A06(this.A05)) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAIGenerateSuggestionsResponse(result=");
        sbA0k.append(this.A05);
        sbA0k.append(", errorInfo=");
        sbA0k.append(this.A00);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A02);
        sbA0k.append(this.A03);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A04);
        sbA0k.append(", everstoreId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
