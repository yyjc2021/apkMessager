package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bys, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25578Bys extends AbstractC64162vT {

    @Comparable(type = 13)
    public C57162hE A00;

    @Comparable(type = 13)
    public C52082Sn A01;

    @Comparable(type = 13)
    public C23201Ayt A02;

    @Comparable(type = 2)
    public int[] A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            C23201Ayt c23201Ayt = this.A02;
            int[] iArr = (int[]) objArr[0];
            C24750yX.A0G(iArr, 2);
            this.A03 = iArr;
            this.A02 = c23201Ayt;
        }
    }
}
