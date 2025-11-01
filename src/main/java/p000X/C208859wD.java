package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208859wD {
    public static final C208859wD A01;
    public static final C208859wD A02;
    public String A00;

    static {
        C208859wD c208859wD = new C208859wD();
        c208859wD.A00 = "FOLD";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c208859wD;
        C208859wD c208859wD2 = new C208859wD();
        c208859wD2.A00 = "HINGE";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c208859wD2;
    }

    public String toString() {
        return this.A00;
    }
}
