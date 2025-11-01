package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRB extends C0JW {
    public String A00;
    public List A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public BRB() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 6);
        this.A02 = false;
        this.A04 = false;
        this.A03 = false;
        this.A05 = false;
        this.A00 = null;
        this.A01 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRB) {
                BRB brb = (BRB) obj;
                if (this.A02 != brb.A02 || this.A04 != brb.A04 || this.A03 != brb.A03 || this.A05 != brb.A05 || !C24750yX.areEqual(this.A00, brb.A00) || !C24750yX.areEqual(this.A01, brb.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A04), this.A03), this.A05) + C18P.A05(this.A00)) * 31);
    }
}
