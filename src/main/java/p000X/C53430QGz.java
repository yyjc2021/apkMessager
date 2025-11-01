package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QGz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53430QGz {
    public static final C53430QGz A01;
    public static final C53430QGz A02;
    public Throwable A00;

    static {
        if (REH.A02) {
            return;
        }
        C53430QGz c53430QGz = new C53430QGz();
        c53430QGz.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53430QGz;
        C53430QGz c53430QGz2 = new C53430QGz();
        c53430QGz2.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53430QGz2;
    }
}
