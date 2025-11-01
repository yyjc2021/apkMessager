package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.9QF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QF extends AbstractC64162vT {

    @Comparable(type = 3)
    public boolean A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        boolean z;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            c1287464t.A00 = Boolean.valueOf(this.A00);
            z = true;
        } else {
            if (i != 1) {
                return;
            }
            c1287464t = new C1287464t();
            c1287464t.A00 = Boolean.valueOf(this.A00);
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c1287464t.A00 = boolValueOf;
        this.A00 = boolValueOf.booleanValue();
    }
}
