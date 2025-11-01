package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53530QMv {
    public static final C53530QMv A01;
    public static final C53530QMv A02;
    public static final C53530QMv A03;
    public String A00;

    static {
        C53530QMv c53530QMv = new C53530QMv();
        c53530QMv.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53530QMv;
        C53530QMv c53530QMv2 = new C53530QMv();
        c53530QMv2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53530QMv2;
        C53530QMv c53530QMv3 = new C53530QMv();
        c53530QMv3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53530QMv3;
    }

    public String toString() {
        return this.A00;
    }
}
