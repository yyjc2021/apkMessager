package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.IWd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38714IWd extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Number number;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            number = (Number) objArr[0];
            C41115JcO.A00((C89744Gn) objArr[1]);
        } else if (i == 1) {
            this.A01 = AbstractC165617oR.A1b(objArr, 0);
            return;
        } else {
            if (i != 2) {
                return;
            }
            Boolean bool = (Boolean) objArr[0];
            number = (Number) objArr[1];
            C41115JcO.A00((C89744Gn) objArr[2]);
            this.A01 = bool.booleanValue();
        }
        this.A00 = number.intValue();
    }
}
