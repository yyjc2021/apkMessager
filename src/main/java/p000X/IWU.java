package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWU extends AbstractC64162vT {

    @Comparable(type = 13)
    public C118825ig A00;

    @Comparable(type = 13)
    public String A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A00 = (C118825ig) objArr[0];
        } else if (i == -2147483647) {
            this.A01 = (String) objArr[0];
        }
    }
}
