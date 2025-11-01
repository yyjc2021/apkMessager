package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.6lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142666lp extends C0JW implements InterfaceC118405he {
    public static final InterfaceC21907AcR A01 = C130086Ah.A00;
    public boolean A00 = false;

    public C142666lp() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C142666lp) && this.A00 == ((C142666lp) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }
}
