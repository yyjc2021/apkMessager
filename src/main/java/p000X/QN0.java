package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QN0 {
    public static final QN0 A01;
    public static final QN0 A02;
    public static final QN0 A03;
    public static final QN0 A04;
    public String A00;

    static {
        QN0 qn0 = new QN0();
        qn0.A00 = "TINK";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = qn0;
        QN0 qn02 = new QN0();
        qn02.A00 = "CRUNCHY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qn02;
        QN0 qn03 = new QN0();
        qn03.A00 = "LEGACY";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qn03;
        QN0 qn04 = new QN0();
        qn04.A00 = "NO_PREFIX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qn04;
    }

    public String toString() {
        return this.A00;
    }
}
