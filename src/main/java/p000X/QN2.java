package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QN2 {
    public static final QN2 A01;
    public static final QN2 A02;
    public static final QN2 A03;
    public static final QN2 A04;
    public static final QN2 A05;
    public String A00;

    static {
        QN2 qn2 = new QN2();
        qn2.A00 = "SHA1";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qn2;
        QN2 qn22 = new QN2();
        qn22.A00 = "SHA224";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qn22;
        QN2 qn23 = new QN2();
        qn23.A00 = "SHA256";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qn23;
        QN2 qn24 = new QN2();
        qn24.A00 = "SHA384";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = qn24;
        QN2 qn25 = new QN2();
        qn25.A00 = "SHA512";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = qn25;
    }

    public String toString() {
        return this.A00;
    }
}
