package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QDs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53360QDs {
    public static final PPA A00;
    public static final PPA A01;
    public static final PP7 A02;
    public static final PP7 A03;
    public static final PP8 A04;
    public static final PP8 A05;
    public static final PP4 A06;
    public static final PP5 A07;

    static {
        try {
            C53530QMv c53530QMv = C53530QMv.A03;
            A04 = QA7.A00(c53530QMv, 16);
            try {
                A05 = QA7.A00(c53530QMv, 32);
                try {
                    C53529QMu c53529QMu = C53529QMu.A03;
                    A02 = QA5.A00(c53529QMu, 16, 16);
                    try {
                        A03 = QA5.A00(c53529QMu, 16, 32);
                        try {
                            QN2 qn2 = QN2.A03;
                            C53528QMt c53528QMt = C53528QMt.A03;
                            A00 = QA3.A00(qn2, c53528QMt, 16, 32, 16, 16);
                            try {
                                A01 = QA3.A00(qn2, c53528QMt, 32, 32, 16, 32);
                                C53532QMx c53532QMx = C53532QMx.A03;
                                PP4 pp4 = new PP4();
                                pp4.A00 = c53532QMx;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                A06 = pp4;
                                C53533QMy c53533QMy = C53533QMy.A03;
                                PP5 pp5 = new PP5();
                                pp5.A00 = c53533QMy;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                A07 = pp5;
                            } catch (Exception e) {
                                throw new C55170Rbj(e);
                            }
                        } catch (Exception e2) {
                            throw new C55170Rbj(e2);
                        }
                    } catch (Exception e3) {
                        throw new C55170Rbj(e3);
                    }
                } catch (Exception e4) {
                    throw new C55170Rbj(e4);
                }
            } catch (Exception e5) {
                throw new C55170Rbj(e5);
            }
        } catch (Exception e6) {
            throw new C55170Rbj(e6);
        }
    }
}
