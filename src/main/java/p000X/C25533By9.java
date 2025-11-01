package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.By9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25533By9 extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Number numberValueOf = Integer.valueOf(this.A00);
            Number number = (Number) objArr[0];
            int iIntValue = number.intValue();
            if (numberValueOf == null || numberValueOf.intValue() != iIntValue) {
                numberValueOf = number;
            }
            this.A00 = numberValueOf.intValue();
        }
    }
}
