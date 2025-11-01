package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BR0 extends C0JW {
    public static final BR0 A02;
    public static final BR0 A03;
    public static final BQ7 A04;
    public BQ7 A00;
    public boolean A01;

    static {
        BQ7 bq7A00 = AbstractC26316CbP.A00(C17700kr.A00);
        A04 = bq7A00;
        BR0 br0 = new BR0();
        br0.A00 = bq7A00;
        br0.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = br0;
        Integer num = C0RG.A00;
        BRP brp = new BRP(num, num, null, null, null, null, null, null, null, null, null, 0, 0);
        Integer num2 = C0RG.A0C;
        BQ7 bq7A002 = AbstractC26316CbP.A00(AbstractC16250gj.A1H(brp, new BRP(num, num2, null, null, null, null, null, null, null, null, null, 0, 1), new BRP(num, num2, null, null, null, null, null, null, null, null, null, 1, 0), new BRP(num, num, null, null, null, null, null, null, null, null, null, 1, 1)));
        BR0 br02 = new BR0();
        br02.A00 = bq7A002;
        br02.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = br02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR0) {
                BR0 br0 = (BR0) obj;
                if (!C24750yX.areEqual(this.A00, br0.A00) || this.A01 != br0.A01) {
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
