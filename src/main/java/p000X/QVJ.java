package p000X;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QVJ {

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

    public static void A00() {
        C53736Qa2 c53736Qa2 = C53736Qa2.A01;
        c53736Qa2.A01(REQ.A00);
        c53736Qa2.A02(REQ.A01);
        QVK.A00();
        MF8 mf8 = AbstractC53346QDc.A00;
        if (!mf8.A00()) {
            throw AbstractC44810L6p.A0w("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        C54042Qmq c54042Qmq = C54042Qmq.A01;
        c54042Qmq.A0B(AbstractC53967Qk3.A03);
        c54042Qmq.A0A(AbstractC53967Qk3.A02);
        c54042Qmq.A09(AbstractC53967Qk3.A01);
        c54042Qmq.A08(AbstractC53967Qk3.A00);
        c53736Qa2.A02(AbstractC53346QDc.A04);
        QYN qyn = QYN.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("AES128_CTR_HMAC_SHA256", AbstractC53360QDs.A00);
        C53528QMt c53528QMt = C53528QMt.A02;
        QN2 qn2 = QN2.A03;
        mapA0w.put("AES128_CTR_HMAC_SHA256_RAW", QA3.A00(qn2, c53528QMt, 16, 32, 16, 16));
        mapA0w.put("AES256_CTR_HMAC_SHA256", AbstractC53360QDs.A01);
        AbstractC50864Ofz.A1P(qyn, "AES256_CTR_HMAC_SHA256_RAW", QA3.A00(qn2, c53528QMt, 32, 32, 16, 32), mapA0w);
        QYM qym = QYM.A01;
        qym.A00(AbstractC53346QDc.A03, PPA.class);
        Qi1 qi1 = Qi1.A02;
        qi1.A01(AbstractC53346QDc.A02, PPA.class);
        C53907QiP c53907QiP = C53907QiP.A02;
        c53907QiP.A01(mf8, AbstractC53346QDc.A01);
        MF8 mf82 = AbstractC53347QDd.A00;
        if (!mf82.A00()) {
            throw AbstractC44810L6p.A0w("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        c54042Qmq.A0B(AbstractC53847QhE.A03);
        c54042Qmq.A0A(AbstractC53847QhE.A02);
        c54042Qmq.A09(AbstractC53847QhE.A01);
        c54042Qmq.A08(AbstractC53847QhE.A00);
        c53736Qa2.A02(AbstractC53347QDd.A04);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w2.put("AES128_GCM", AbstractC53360QDs.A04);
        C53530QMv c53530QMv = C53530QMv.A02;
        mapA0w2.put("AES128_GCM_RAW", QA7.A00(c53530QMv, 16));
        mapA0w2.put("AES256_GCM", AbstractC53360QDs.A05);
        AbstractC50864Ofz.A1P(qyn, "AES256_GCM_RAW", QA7.A00(c53530QMv, 32), mapA0w2);
        qym.A00(AbstractC53347QDd.A03, PP8.class);
        qi1.A01(AbstractC53347QDd.A02, PP8.class);
        c53907QiP.A01(mf82, AbstractC53347QDd.A01);
        if (C48596NBm.A00.get()) {
            return;
        }
        QJ8 qj8 = QD9.A02;
        MF8 mf83 = MF8.A00;
        if (!mf83.A00()) {
            throw AbstractC44810L6p.A0w("Registering AES EAX is not supported in FIPS mode");
        }
        c54042Qmq.A0B(AbstractC53846QhD.A03);
        c54042Qmq.A0A(AbstractC53846QhD.A02);
        c54042Qmq.A09(AbstractC53846QhD.A01);
        c54042Qmq.A08(AbstractC53846QhD.A00);
        c53736Qa2.A02(QD9.A02);
        HashMap mapA0w3 = AnonymousClass001.A0w();
        mapA0w3.put("AES128_EAX", AbstractC53360QDs.A02);
        C53529QMu c53529QMu = C53529QMu.A02;
        mapA0w3.put("AES128_EAX_RAW", QA5.A00(c53529QMu, 16, 16));
        mapA0w3.put("AES256_EAX", AbstractC53360QDs.A03);
        AbstractC50864Ofz.A1P(qyn, "AES256_EAX_RAW", QA5.A00(c53529QMu, 16, 32), mapA0w3);
        qi1.A01(QD9.A01, PP7.class);
        c53907QiP.A02(QD9.A00);
        QJ8 qj82 = QDN.A03;
        if (!mf83.A00()) {
            throw AbstractC44810L6p.A0w("Registering AES GCM SIV is not supported in FIPS mode");
        }
        c54042Qmq.A0B(QVS.A03);
        c54042Qmq.A0A(QVS.A02);
        c54042Qmq.A09(QVS.A01);
        c54042Qmq.A08(QVS.A00);
        try {
            Cipher.getInstance(AbstractC44809L6o.A00(183));
            c53736Qa2.A02(QDN.A03);
            HashMap mapA0w4 = AnonymousClass001.A0w();
            C53531QMw c53531QMw = C53531QMw.A02;
            C53531QMw c53531QMw2 = C53531QMw.A03;
            mapA0w4.put("AES128_GCM_SIV", new PPB(c53531QMw2, 16));
            mapA0w4.put("AES128_GCM_SIV_RAW", new PPB(c53531QMw, 16));
            mapA0w4.put("AES256_GCM_SIV", new PPB(c53531QMw2, 32));
            AbstractC50864Ofz.A1P(qyn, "AES256_GCM_SIV_RAW", new PPB(c53531QMw, 32), mapA0w4);
            qym.A00(QDN.A02, PPB.class);
            qi1.A01(QDN.A01, PPB.class);
            c53907QiP.A02(QDN.A00);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        QJ8 qj83 = QDA.A02;
        if (!mf83.A00()) {
            throw AbstractC44810L6p.A0w("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        c54042Qmq.A0B(QVT.A03);
        c54042Qmq.A0A(QVT.A02);
        c54042Qmq.A09(QVT.A01);
        c54042Qmq.A08(QVT.A00);
        c53736Qa2.A02(QDA.A02);
        qi1.A01(QDA.A01, PP4.class);
        HashMap mapA0w5 = AnonymousClass001.A0w();
        C53532QMx c53532QMx = C53532QMx.A03;
        PP4 pp4 = new PP4();
        pp4.A00 = c53532QMx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w5.put("CHACHA20_POLY1305", pp4);
        C53532QMx c53532QMx2 = C53532QMx.A02;
        PP4 pp42 = new PP4();
        pp42.A00 = c53532QMx2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC50864Ofz.A1P(qyn, "CHACHA20_POLY1305_RAW", pp42, mapA0w5);
        c53907QiP.A02(QDA.A00);
        InterfaceC55576Rkj interfaceC55576Rkj = QDB.A01;
        if (!mf83.A00()) {
            throw AbstractC44810L6p.A0w("Registering KMS AEAD is not supported in FIPS mode");
        }
        c54042Qmq.A0B(AbstractC53348QDe.A03);
        c54042Qmq.A0A(AbstractC53348QDe.A02);
        c54042Qmq.A09(AbstractC53348QDe.A01);
        c54042Qmq.A08(AbstractC53348QDe.A00);
        c53736Qa2.A02(QDB.A02);
        qi1.A01(QDB.A01, PP6.class);
        c53907QiP.A02(QDB.A00);
        InterfaceC55576Rkj interfaceC55576Rkj2 = QDC.A01;
        if (!mf83.A00()) {
            throw AbstractC44810L6p.A0w("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        c54042Qmq.A0B(AbstractC53845QhC.A03);
        c54042Qmq.A0A(AbstractC53845QhC.A02);
        c54042Qmq.A09(AbstractC53845QhC.A01);
        c54042Qmq.A08(AbstractC53845QhC.A00);
        qi1.A01(QDC.A01, PP9.class);
        c53736Qa2.A02(QDC.A02);
        c53907QiP.A02(QDC.A00);
        InterfaceC55576Rkj interfaceC55576Rkj3 = QDO.A01;
        if (!mf83.A00()) {
            throw AbstractC44810L6p.A0w("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        c54042Qmq.A0B(QVU.A03);
        c54042Qmq.A0A(QVU.A02);
        c54042Qmq.A09(QVU.A01);
        c54042Qmq.A08(QVU.A00);
        c53736Qa2.A02(QDO.A03);
        HashMap mapA0w6 = AnonymousClass001.A0w();
        C53533QMy c53533QMy = C53533QMy.A03;
        PP5 pp5 = new PP5();
        pp5.A00 = c53533QMy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w6.put("XCHACHA20_POLY1305", pp5);
        C53533QMy c53533QMy2 = C53533QMy.A02;
        PP5 pp52 = new PP5();
        pp52.A00 = c53533QMy2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC50864Ofz.A1P(qyn, "XCHACHA20_POLY1305_RAW", pp52, mapA0w6);
        qi1.A01(QDO.A01, PP5.class);
        qym.A00(QDO.A02, PP5.class);
        c53907QiP.A02(QDO.A00);
    }
}
