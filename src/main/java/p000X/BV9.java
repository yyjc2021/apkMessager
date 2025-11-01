package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BV9 extends C0JW implements E6P {
    public CJN A00;
    public boolean A01;

    public BV9(CJN cjn, boolean z) {
        C24750yX.A0G(cjn, 1);
        this.A00 = cjn;
        this.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BV9) {
                BV9 bv9 = (BV9) obj;
                if (this.A00 != bv9.A00 || this.A01 != bv9.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }
}
