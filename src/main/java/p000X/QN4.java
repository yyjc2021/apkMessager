package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QN4 {
    public static final QN4 A01;
    public static final QN4 A02;
    public static final QN4 A03;
    public static final QN4 A04;
    public static final QN4 A05;
    public static final QN4 A06;
    public String A00;

    static {
        QN4 qn4 = new QN4();
        qn4.A00 = "ASSUME_AES_GCM";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qn4;
        QN4 qn42 = new QN4();
        qn42.A00 = "ASSUME_XCHACHA20POLY1305";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06 = qn42;
        QN4 qn43 = new QN4();
        qn43.A00 = "ASSUME_CHACHA20POLY1305";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = qn43;
        QN4 qn44 = new QN4();
        qn44.A00 = "ASSUME_AES_CTR_HMAC";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = qn44;
        QN4 qn45 = new QN4();
        qn45.A00 = "ASSUME_AES_EAX";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = qn45;
        QN4 qn46 = new QN4();
        qn46.A00 = "ASSUME_AES_GCM_SIV";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = qn46;
    }

    public String toString() {
        return this.A00;
    }
}
