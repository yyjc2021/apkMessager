package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53526QMr {
    public static final C53526QMr A01;
    public static final C53526QMr A02;
    public String A00;

    static {
        C53526QMr c53526QMr = new C53526QMr();
        c53526QMr.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53526QMr;
        C53526QMr c53526QMr2 = new C53526QMr();
        c53526QMr2.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53526QMr2;
    }

    public String toString() {
        return this.A00;
    }
}
