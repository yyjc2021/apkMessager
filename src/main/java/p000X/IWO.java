package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IWO extends AbstractC64162vT {

    @Comparable(type = 13)
    public AbstractC1521779z A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Boolean boolValueOf = Boolean.valueOf(this.A01);
            Boolean bool = (Boolean) AbstractC36435HSq.A1I(objArr);
            if (boolValueOf != null && !C24750yX.areEqual(bool, boolValueOf)) {
                boolValueOf = bool;
            }
            this.A01 = boolValueOf.booleanValue();
        }
    }
}
