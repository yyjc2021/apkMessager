package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWL extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public int A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A00 = AbstractC36437HSs.A0N(objArr, 0);
            return;
        }
        if (i == -2147483647) {
            obj = objArr[0];
        } else if (i != 0) {
            return;
        } else {
            obj = (Integer) objArr[0];
        }
        this.A01 = AnonymousClass001.A01(obj);
    }
}
