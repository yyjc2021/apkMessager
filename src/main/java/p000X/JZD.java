package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZD {
    public String A00;
    public String A01;
    public boolean A02 = true;
    public boolean A03;

    public JZD(String str, String str2, boolean z) {
        this.A03 = z;
        this.A00 = str;
        this.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZD) {
                JZD jzd = (JZD) obj;
                if (this.A03 != jzd.A03 || this.A02 != jzd.A02 || !C24750yX.areEqual(this.A00, jzd.A00) || !C24750yX.areEqual(this.A01, jzd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A02) + C18P.A05(this.A00)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HeaderUiState(showFeedbackMenu=");
        sbA0k.append(this.A03);
        sbA0k.append(", enableFeedbackMenu=");
        sbA0k.append(this.A02);
        sbA0k.append(", requestId=");
        AbstractC36440HSv.A1N(sbA0k, this.A00);
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
