package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53525QMq {
    public static final C53525QMq A01;
    public static final C53525QMq A02;
    public String A00;

    static {
        C53525QMq c53525QMq = new C53525QMq();
        c53525QMq.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53525QMq;
        C53525QMq c53525QMq2 = new C53525QMq();
        c53525QMq2.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53525QMq2;
    }

    public String toString() {
        return this.A00;
    }
}
