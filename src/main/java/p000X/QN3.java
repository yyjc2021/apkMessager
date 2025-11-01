package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QN3 {
    public static final QN3 A01;
    public static final QN3 A02;
    public static final QN3 A03;
    public static final QN3 A04;
    public static final QN3 A05;
    public String A00;

    static {
        QN3 qn3 = new QN3();
        qn3.A00 = "SHA1";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qn3;
        QN3 qn32 = new QN3();
        qn32.A00 = "SHA224";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qn32;
        QN3 qn33 = new QN3();
        qn33.A00 = "SHA256";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qn33;
        QN3 qn34 = new QN3();
        qn34.A00 = "SHA384";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = qn34;
        QN3 qn35 = new QN3();
        qn35.A00 = "SHA512";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = qn35;
    }

    public String toString() {
        return this.A00;
    }
}
