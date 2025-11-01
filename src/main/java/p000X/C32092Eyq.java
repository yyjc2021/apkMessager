package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Eyq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32092Eyq extends AbstractC64162vT {

    @Comparable(type = 13)
    public FVN A00;

    @Comparable(type = 13)
    public FVO A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = (FVO) objArr[0];
        } else if (i == 1) {
            this.A00 = (FVN) objArr[0];
        }
    }
}
