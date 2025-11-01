package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53531QMw {
    public static final C53531QMw A01;
    public static final C53531QMw A02;
    public static final C53531QMw A03;
    public String A00;

    static {
        C53531QMw c53531QMw = new C53531QMw();
        c53531QMw.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53531QMw;
        C53531QMw c53531QMw2 = new C53531QMw();
        c53531QMw2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53531QMw2;
        C53531QMw c53531QMw3 = new C53531QMw();
        c53531QMw3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53531QMw3;
    }

    public String toString() {
        return this.A00;
    }
}
