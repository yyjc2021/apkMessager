package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.9QW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QW extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public int A01;

    @Comparable(type = 13)
    public InterfaceC21881Ac0 A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            Number number = (Number) objArr[0];
            Number number2 = (Number) objArr[1];
            this.A01 = number.intValue();
            this.A00 = number2.intValue();
        }
    }
}
