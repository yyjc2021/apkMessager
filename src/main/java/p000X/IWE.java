package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWE extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Number numberValueOf = Integer.valueOf(this.A00);
            Number number = (Number) AbstractC36435HSq.A1I(objArr);
            int iIntValue = number.intValue();
            if (numberValueOf == null || numberValueOf.intValue() != iIntValue) {
                numberValueOf = number;
            }
            this.A00 = numberValueOf.intValue();
        }
    }
}
