package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bya, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25560Bya extends AbstractC64162vT {

    @Comparable(type = 13)
    public InterfaceC44586Kz6 A00;

    @Comparable(type = 13)
    public String A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A01 = (String) objArr[0];
        } else if (i == 0) {
            this.A02 = AbstractC165617oR.A1b(objArr, 0);
        }
    }
}
