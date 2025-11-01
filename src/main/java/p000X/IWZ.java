package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWZ extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public String A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = (String) objArr[0];
        } else if (i == 1) {
            this.A00 = AbstractC36437HSs.A0N(objArr, 0);
        }
    }
}
