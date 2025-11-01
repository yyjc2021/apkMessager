package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208839wB {
    public static final C208839wB A01;
    public static final C208839wB A02;
    public String A00;

    static {
        C208839wB c208839wB = new C208839wB();
        c208839wB.A00 = "VERTICAL";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c208839wB;
        C208839wB c208839wB2 = new C208839wB();
        c208839wB2.A00 = "HORIZONTAL";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c208839wB2;
    }

    public String toString() {
        return this.A00;
    }
}
