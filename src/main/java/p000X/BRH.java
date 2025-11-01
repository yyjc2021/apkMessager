package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRH extends C0JW {
    public boolean A05 = false;
    public int A02 = 0;
    public boolean A04 = false;
    public boolean A06 = false;
    public int A01 = 0;
    public long A03 = 0;
    public int A00 = 0;

    public BRH() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRH) {
                BRH brh = (BRH) obj;
                if (this.A05 != brh.A05 || this.A02 != brh.A02 || this.A04 != brh.A04 || this.A06 != brh.A06 || this.A01 != brh.A01 || this.A03 != brh.A03 || this.A00 != brh.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A03, (AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC93734aB.A06(this.A05) + this.A02) * 31, this.A04), this.A06) + this.A01) * 31) + this.A00;
    }
}
