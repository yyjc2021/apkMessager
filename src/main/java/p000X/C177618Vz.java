package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.8Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177618Vz extends AbstractC64162vT {

    @Comparable(type = 13)
    public C8W2 A00;

    @Comparable(type = 13)
    public C8W1 A01;

    @Comparable(type = 2)
    public C8W3[] A02;

    @Comparable(type = 2)
    public boolean[] A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = (C8W1) objArr[0];
        } else if (i == 1) {
            boolean[] zArr = this.A03;
            zArr[AnonymousClass001.A01(objArr[1])] = AbstractC165617oR.A1b(objArr, 0);
            this.A03 = zArr;
        }
    }
}
