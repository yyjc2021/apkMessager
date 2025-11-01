package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Eyk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32086Eyk extends AbstractC64162vT {

    @Comparable(type = 13)
    public EnumC32438FKf A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == 1) {
            EnumC32438FKf enumC32438FKf = (EnumC32438FKf) objArr[0];
            C24750yX.A0G(enumC32438FKf, 1);
            this.A00 = enumC32438FKf;
        }
    }
}
