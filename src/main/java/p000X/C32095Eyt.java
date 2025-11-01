package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Eyt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32095Eyt extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public String A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object obj2;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i != Integer.MIN_VALUE) {
            if (i == -2147483647) {
                obj2 = objArr[0];
            } else if (i == 0) {
                obj = (Integer) objArr[0];
            } else {
                if (i != 1) {
                    return;
                }
                obj2 = (String) objArr[0];
                C24750yX.A0G(obj2, 1);
            }
            this.A01 = (String) obj2;
            return;
        }
        obj = objArr[0];
        this.A00 = AnonymousClass001.A01(obj);
    }
}
