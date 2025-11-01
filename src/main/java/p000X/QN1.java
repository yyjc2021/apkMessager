package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QN1 {
    public static final QN1 A01;
    public static final QN1 A02;
    public static final QN1 A03;
    public static final QN1 A04;
    public String A00;

    static {
        QN1 qn1 = new QN1();
        qn1.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = qn1;
        QN1 qn12 = new QN1();
        qn12.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qn12;
        QN1 qn13 = new QN1();
        qn13.A00 = "LEGACY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qn13;
        QN1 qn14 = new QN1();
        qn14.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qn14;
    }

    public String toString() {
        return this.A00;
    }
}
