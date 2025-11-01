package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Byu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25580Byu extends AbstractC64162vT {

    @Comparable(type = 13)
    public C57162hE A00;

    @Comparable(type = 3)
    public boolean A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = AbstractC165617oR.A1b(objArr, 0);
            return;
        }
        if (i == 1) {
            this.A02 = AbstractC165617oR.A1b(objArr, 0);
            return;
        }
        if (i == 2) {
            boolean z = this.A03;
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null) {
                boolValueOf = AbstractC22353AkE.A0q(z);
            }
            this.A03 = boolValueOf.booleanValue();
        }
    }
}
