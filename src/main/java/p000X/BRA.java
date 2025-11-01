package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRA extends C0JW {
    public String A00;
    public List A01;
    public List A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public BRA() {
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 5);
        this.A03 = false;
        this.A05 = false;
        this.A04 = false;
        this.A00 = null;
        this.A01 = c17700kr;
        this.A02 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRA) {
                BRA bra = (BRA) obj;
                if (this.A03 != bra.A03 || this.A05 != bra.A05 || this.A04 != bra.A04 || !C24750yX.areEqual(this.A00, bra.A00) || !C24750yX.areEqual(this.A01, bra.A01) || !C24750yX.areEqual(this.A02, bra.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, (AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A05), this.A04) + C18P.A05(this.A00)) * 31));
    }
}
