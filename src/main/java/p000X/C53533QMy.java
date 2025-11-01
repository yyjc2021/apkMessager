package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53533QMy {
    public static final C53533QMy A01;
    public static final C53533QMy A02;
    public static final C53533QMy A03;
    public String A00;

    static {
        C53533QMy c53533QMy = new C53533QMy();
        c53533QMy.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53533QMy;
        C53533QMy c53533QMy2 = new C53533QMy();
        c53533QMy2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53533QMy2;
        C53533QMy c53533QMy3 = new C53533QMy();
        c53533QMy3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53533QMy3;
    }

    public String toString() {
        return this.A00;
    }
}
