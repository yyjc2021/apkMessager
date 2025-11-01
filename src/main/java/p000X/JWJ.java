package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JWJ {
    public int A00;
    public C1P1 A01;

    public static final AbstractC39108Igg A00(JWJ jwj, String str, boolean z) {
        C1P1 c1p1 = jwj.A01;
        int iA00 = c1p1.A00();
        int i = 0;
        while (i < iA00) {
            Object objA02 = c1p1.A02(i);
            C24750yX.A0C(objA02);
            C40169J3i c40169J3i = (C40169J3i) objA02;
            if (C24750yX.areEqual(c40169J3i.A01, str)) {
                AbstractC39108Igg abstractC39108Igg = c40169J3i.A00;
                if (z) {
                    synchronized (c1p1) {
                        int i2 = c1p1.A01;
                        if (i2 <= i) {
                            throw new IndexOutOfBoundsException();
                        }
                        int i3 = c1p1.A02;
                        Object[] objArr = c1p1.A03;
                        int length = objArr.length;
                        while (i + 1 < i2) {
                            objArr[(i + i3) % length] = objArr[((i + 1) + i3) % length];
                            i++;
                        }
                        int i4 = (i + i3) % length;
                        c1p1.A00 = i4;
                        objArr[i4] = null;
                        c1p1.A01 = i2 - 1;
                    }
                }
                return abstractC39108Igg;
            }
            i++;
        }
        return null;
    }

    public void A01(AbstractC39108Igg abstractC39108Igg, C6J9 c6j9) {
        C24750yX.A0G(abstractC39108Igg, 1);
        if (c6j9 != null) {
            String strA03 = c6j9.A03();
            if (strA03.length() != 0) {
                A00(this, strA03, true);
                C1P1 c1p1 = this.A01;
                C40169J3i c40169J3i = new C40169J3i();
                c40169J3i.A01 = strA03;
                c40169J3i.A00 = abstractC39108Igg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1p1.A04(c40169J3i);
            }
        }
        abstractC39108Igg.hashCode();
        synchronized (this.A01) {
        }
    }
}
