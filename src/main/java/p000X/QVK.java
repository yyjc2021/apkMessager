package p000X;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes10.dex */
public abstract class QVK {

    @Deprecated
    public static final PQJ A00;

    @Deprecated
    public static final PQJ A01;

    @Deprecated
    public static final PQJ A02;

    static {
        PQJ pqj = PQJ.DEFAULT_INSTANCE;
        A01 = pqj;
        A02 = pqj;
        A00 = pqj;
        try {
            A00();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void A00() throws GeneralSecurityException {
        C53736Qa2 c53736Qa2 = C53736Qa2.A01;
        c53736Qa2.A01(RES.A01);
        c53736Qa2.A02(RES.A00);
        c53736Qa2.A01(REP.A00);
        MF8 mf8 = AbstractC53352QDi.A00;
        if (!mf8.A00()) {
            throw AbstractC44810L6p.A0w("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        C54042Qmq c54042Qmq = C54042Qmq.A01;
        c54042Qmq.A0B(QVX.A05);
        c54042Qmq.A0A(QVX.A04);
        c54042Qmq.A09(QVX.A03);
        c54042Qmq.A08(QVX.A02);
        c53736Qa2.A02(AbstractC53352QDi.A04);
        c53736Qa2.A02(AbstractC53352QDi.A05);
        QYN qyn = QYN.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("HMAC_SHA256_128BITTAG", AbstractC53349QDf.A01);
        QN1 qn1 = QN1.A03;
        QN3 qn3 = QN3.A03;
        mapA0w.put("HMAC_SHA256_128BITTAG_RAW", QAE.A00(qn3, qn1, 32, 16));
        QN1 qn12 = QN1.A04;
        mapA0w.put("HMAC_SHA256_256BITTAG", QAE.A00(qn3, qn12, 32, 32));
        mapA0w.put("HMAC_SHA256_256BITTAG_RAW", QAE.A00(qn3, qn1, 32, 32));
        QN3 qn32 = QN3.A05;
        mapA0w.put("HMAC_SHA512_128BITTAG", QAE.A00(qn32, qn12, 64, 16));
        mapA0w.put("HMAC_SHA512_128BITTAG_RAW", QAE.A00(qn32, qn1, 64, 16));
        mapA0w.put("HMAC_SHA512_256BITTAG", QAE.A00(qn32, qn12, 64, 32));
        mapA0w.put("HMAC_SHA512_256BITTAG_RAW", QAE.A00(qn32, qn1, 64, 32));
        mapA0w.put("HMAC_SHA512_512BITTAG", AbstractC53349QDf.A04);
        AbstractC50864Ofz.A1P(qyn, "HMAC_SHA512_512BITTAG_RAW", QAE.A00(qn32, qn1, 64, 64), mapA0w);
        Qi1 qi1 = Qi1.A02;
        qi1.A01(AbstractC53352QDi.A02, PPI.class);
        QYM.A01.A00(AbstractC53352QDi.A03, PPI.class);
        C53907QiP c53907QiP = C53907QiP.A02;
        c53907QiP.A01(mf8, AbstractC53352QDi.A01);
        if (C48596NBm.A00.get()) {
            return;
        }
        QJ8 qj8 = QDQ.A02;
        if (!MF8.A00.A00()) {
            throw AbstractC44810L6p.A0w("Registering AES CMAC is not supported in FIPS mode");
        }
        c54042Qmq.A0B(AbstractC53848QhF.A03);
        c54042Qmq.A0A(AbstractC53848QhF.A02);
        c54042Qmq.A09(AbstractC53848QhF.A01);
        c54042Qmq.A08(AbstractC53848QhF.A00);
        qi1.A01(QDQ.A01, PPH.class);
        c53736Qa2.A02(QDQ.A02);
        c53736Qa2.A02(QDQ.A03);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        PPH pph = AbstractC53349QDf.A00;
        mapA0w2.put("AES_CMAC", pph);
        mapA0w2.put("AES256_CMAC", pph);
        AbstractC50864Ofz.A1P(qyn, "AES256_CMAC_RAW", QAC.A00(QN0.A03, 32, 16), mapA0w2);
        c53907QiP.A02(QDQ.A00);
    }
}
