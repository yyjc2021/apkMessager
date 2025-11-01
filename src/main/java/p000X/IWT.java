package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWT extends AbstractC64162vT {

    @Comparable(type = 3)
    public boolean A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Boolean bool = (Boolean) AbstractC36435HSq.A1I(objArr);
            Boolean bool2 = (Boolean) objArr[1];
            this.A00 = bool.booleanValue();
            this.A01 = bool2.booleanValue();
        }
    }
}
