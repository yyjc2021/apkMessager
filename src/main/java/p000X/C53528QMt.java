package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53528QMt {
    public static final C53528QMt A01;
    public static final C53528QMt A02;
    public static final C53528QMt A03;
    public String A00;

    static {
        C53528QMt c53528QMt = new C53528QMt();
        c53528QMt.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53528QMt;
        C53528QMt c53528QMt2 = new C53528QMt();
        c53528QMt2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53528QMt2;
        C53528QMt c53528QMt3 = new C53528QMt();
        c53528QMt3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53528QMt3;
    }

    public String toString() {
        return this.A00;
    }
}
