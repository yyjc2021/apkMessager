package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JaX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41000JaX {
    public static final JA1 A00(C0PO c0po) {
        int i = c0po.A01;
        int i2 = c0po.A03;
        int i3 = c0po.A02;
        int i4 = c0po.A00;
        JA1 ja1 = new JA1();
        ja1.A01 = i;
        ja1.A03 = i2;
        ja1.A02 = i3;
        ja1.A00 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ja1;
    }

    public static void A01(K2F k2f, C0PO c0po) {
        k2f.A00.D60(A00(c0po));
    }
}
