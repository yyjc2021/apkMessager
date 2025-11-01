package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BVH extends C0JW implements E6R {
    public BR7 A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;

    public static final BVH A00(BR7 br7, Integer num, boolean z, boolean z2) {
        AbstractC93754aD.A1K(br7, num);
        BVH bvh = new BVH();
        bvh.A00 = br7;
        bvh.A02 = z;
        bvh.A01 = num;
        bvh.A03 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bvh;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVH) {
                BVH bvh = (BVH) obj;
                if (!C24750yX.areEqual(this.A00, bvh.A00) || this.A02 != bvh.A02 || this.A01 != bvh.A01 || this.A03 != bvh.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA01 = AbstractC56782gY.A01(C18N.A06(this.A00), this.A02);
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case 1:
                str = "FETCH_USER_FAILURE";
                break;
            case 2:
                str = "ADD_DUPLICATE_USER";
                break;
            default:
                str = "NONE";
                break;
        }
        return AbstractC93734aB.A00(AbstractC93754aD.A05(str, iIntValue, iA01), this.A03);
    }
}
