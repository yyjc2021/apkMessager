package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.ByS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25552ByS extends AbstractC64162vT {

    @Comparable(type = 3)
    public boolean A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            obj = objArr[0];
        } else if (i == -2147483647) {
            this.A01 = AbstractC165617oR.A1b(objArr, 0);
            return;
        } else if (i != 0) {
            return;
        } else {
            obj = (Boolean) objArr[0];
        }
        this.A00 = AnonymousClass001.A1U(obj);
    }
}
