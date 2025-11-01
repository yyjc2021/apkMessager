package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.4QQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4QQ extends AbstractC64162vT {

    @Comparable(type = 13)
    public C57162hE A00;

    @Comparable(type = 13)
    public C22947AuK A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        boolean z;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            c1287464t.A00 = Boolean.valueOf(this.A02);
            z = true;
        } else {
            if (i != 1) {
                return;
            }
            c1287464t = new C1287464t();
            c1287464t.A00 = Boolean.valueOf(this.A02);
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c1287464t.A00 = boolValueOf;
        this.A02 = boolValueOf.booleanValue();
    }
}
