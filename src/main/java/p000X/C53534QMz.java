package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53534QMz {
    public static final C53534QMz A01;
    public static final C53534QMz A02;
    public static final C53534QMz A03;
    public String A00;

    static {
        C53534QMz c53534QMz = new C53534QMz();
        c53534QMz.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53534QMz;
        C53534QMz c53534QMz2 = new C53534QMz();
        c53534QMz2.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53534QMz2;
        C53534QMz c53534QMz3 = new C53534QMz();
        c53534QMz3.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53534QMz3;
    }

    public String toString() {
        return this.A00;
    }
}
