package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.Map;

/* renamed from: X.9QY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9QY extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public C113465Tw A01;

    @Comparable(type = 13)
    public Map A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        boolean z;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            c1287464t.A00 = Boolean.valueOf(this.A03);
            z = true;
        } else {
            if (i != 1) {
                return;
            }
            c1287464t = new C1287464t();
            c1287464t.A00 = Boolean.valueOf(this.A03);
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        c1287464t.A00 = boolValueOf;
        this.A03 = boolValueOf.booleanValue();
    }
}
