package p000X;

/* renamed from: X.QDf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53349QDf {
    public static final PPH A00;
    public static final PPI A01;
    public static final PPI A02;
    public static final PPI A03;
    public static final PPI A04;

    static {
        try {
            QN1 qn1 = QN1.A04;
            QN3 qn3 = QN3.A03;
            A01 = QAE.A00(qn3, qn1, 32, 16);
            try {
                A02 = QAE.A00(qn3, qn1, 32, 32);
                try {
                    QN3 qn32 = QN3.A05;
                    A03 = QAE.A00(qn32, qn1, 64, 32);
                    try {
                        A04 = QAE.A00(qn32, qn1, 64, 64);
                        try {
                            A00 = QAC.A00(QN0.A04, 32, 16);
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
    }
}
