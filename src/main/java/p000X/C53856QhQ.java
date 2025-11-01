package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QhQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53856QhQ {
    public AbstractC65042x3 A00;
    public boolean A01;

    public static C53856QhQ A00(AbstractC65042x3 abstractC65042x3) {
        C53856QhQ c53856QhQ = new C53856QhQ();
        c53856QhQ.A00 = abstractC65042x3;
        c53856QhQ.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53856QhQ;
    }

    public static C53856QhQ A01(AbstractC65042x3 abstractC65042x3) {
        C53856QhQ c53856QhQ = new C53856QhQ();
        c53856QhQ.A00 = abstractC65042x3;
        c53856QhQ.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53856QhQ;
    }

    public static C53856QhQ A02(AbstractC65042x3 abstractC65042x3) {
        C53856QhQ c53856QhQ = new C53856QhQ();
        c53856QhQ.A00 = abstractC65042x3;
        c53856QhQ.A01 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53856QhQ;
    }
}
