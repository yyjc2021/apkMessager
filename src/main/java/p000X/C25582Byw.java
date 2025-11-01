package p000X;

import com.facebook.litho.annotations.Comparable;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Byw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25582Byw extends AbstractC64162vT {

    @Comparable(type = 13)
    public C57162hE A00;

    @Comparable(type = 13)
    public CYM A01;

    @Comparable(type = 5)
    public ImmutableList A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 3)
    public boolean A04;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            CYM cym = (CYM) objArr[0];
            C24750yX.A0G(cym, 1);
            this.A01 = cym;
        } else if (i == 1) {
            this.A04 = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == 2) {
            this.A03 = AbstractC165617oR.A1b(objArr, 0);
        }
    }
}
