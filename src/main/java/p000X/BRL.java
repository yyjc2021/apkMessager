package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BRL extends C0JW {
    public boolean A05 = false;
    public boolean A07 = false;
    public boolean A03 = false;
    public boolean A04 = true;
    public boolean A06 = false;
    public String A02 = null;
    public Long A01 = null;
    public CQB A00 = null;

    public BRL() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRL) {
                BRL brl = (BRL) obj;
                if (this.A05 != brl.A05 || this.A07 != brl.A07 || this.A03 != brl.A03 || this.A04 != brl.A04 || this.A06 != brl.A06 || !C24750yX.areEqual(this.A02, brl.A02) || !C24750yX.areEqual(this.A01, brl.A01) || !C24750yX.areEqual(this.A00, brl.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A05), this.A07), this.A03), this.A04), this.A06) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }
}
