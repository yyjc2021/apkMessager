package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.List;

/* renamed from: X.Byo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25574Byo extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 5)
    public List A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            Number numberValueOf = Integer.valueOf(this.A00);
            Number number = (Number) objArr[0];
            int iIntValue = number.intValue();
            if (numberValueOf == null || numberValueOf.intValue() != iIntValue) {
                numberValueOf = number;
            }
            this.A00 = numberValueOf.intValue();
            return;
        }
        if (i == 1) {
            this.A02 = true;
        } else if (i == 2) {
            List list = (List) objArr[0];
            C24750yX.A0G(list, 1);
            this.A01 = list;
        }
    }
}
