package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.ByU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25554ByU extends AbstractC64162vT {

    @Comparable(type = 13)
    public CYD A00;

    @Comparable(type = 3)
    public boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    @Override // p000X.AbstractC64162vT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C52122Sr c52122Sr) {
        boolean z;
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            CYD cyd = this.A00;
            CYD cyd2 = (CYD) objArr[0];
            C24750yX.A0G(cyd2, 2);
            CYW cyw = cyd != null ? cyd.A00 : null;
            CYW cyw2 = cyd2.A00;
            if (cyw != null) {
                z = cyw2 == null;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.A00 = cyd2;
            this.A01 = boolValueOf.booleanValue();
        }
    }
}
