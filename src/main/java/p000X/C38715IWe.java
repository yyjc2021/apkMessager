package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.IWe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38715IWe extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public Boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = AbstractC22353AkE.A0q(this.A01.booleanValue());
        } else if (i == 1) {
            this.A00 = AbstractC22360AkL.A07(objArr);
        }
    }
}
