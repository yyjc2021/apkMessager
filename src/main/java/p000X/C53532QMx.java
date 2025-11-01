package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53532QMx {
    public static final C53532QMx A01;
    public static final C53532QMx A02;
    public static final C53532QMx A03;
    public String A00;

    static {
        C53532QMx c53532QMx = new C53532QMx();
        c53532QMx.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53532QMx;
        C53532QMx c53532QMx2 = new C53532QMx();
        c53532QMx2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53532QMx2;
        C53532QMx c53532QMx3 = new C53532QMx();
        c53532QMx3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53532QMx3;
    }

    public String toString() {
        return this.A00;
    }
}
