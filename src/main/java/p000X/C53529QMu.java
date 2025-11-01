package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53529QMu {
    public static final C53529QMu A01;
    public static final C53529QMu A02;
    public static final C53529QMu A03;
    public String A00;

    static {
        C53529QMu c53529QMu = new C53529QMu();
        c53529QMu.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53529QMu;
        C53529QMu c53529QMu2 = new C53529QMu();
        c53529QMu2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53529QMu2;
        C53529QMu c53529QMu3 = new C53529QMu();
        c53529QMu3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53529QMu3;
    }

    public String toString() {
        return this.A00;
    }
}
