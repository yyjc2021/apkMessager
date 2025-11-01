package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208849wC {
    public static final C208849wC A01;
    public static final C208849wC A02;
    public String A00;

    static {
        C208849wC c208849wC = new C208849wC();
        c208849wC.A00 = "FLAT";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c208849wC;
        C208849wC c208849wC2 = new C208849wC();
        c208849wC2.A00 = "HALF_OPENED";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c208849wC2;
    }

    public String toString() {
        return this.A00;
    }
}
