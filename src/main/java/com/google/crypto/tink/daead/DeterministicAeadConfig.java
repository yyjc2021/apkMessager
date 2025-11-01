package com.google.crypto.tink.daead;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC53356QDo;
import p000X.AnonymousClass001;
import p000X.C48596NBm;
import p000X.C53534QMz;
import p000X.C53736Qa2;
import p000X.C53907QiP;
import p000X.C54042Qmq;
import p000X.MF8;
import p000X.PPD;
import p000X.PQJ;
import p000X.QCF;
import p000X.QDP;
import p000X.QJ8;
import p000X.QYM;
import p000X.QYN;
import p000X.Qi1;
import p000X.RER;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class DeterministicAeadConfig {

    @Deprecated
    public static final PQJ A00;

    @Deprecated
    public static final PQJ A01;

    static {
        PQJ pqj = PQJ.DEFAULT_INSTANCE;
        A01 = pqj;
        A00 = pqj;
        try {
            A00();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void A00() {
        C53736Qa2 c53736Qa2 = C53736Qa2.A01;
        c53736Qa2.A01(RER.A00);
        c53736Qa2.A02(RER.A01);
        if (C48596NBm.A00.get()) {
            return;
        }
        QJ8 qj8 = QDP.A03;
        if (!MF8.A00.A00()) {
            throw AbstractC44810L6p.A0w("Registering AES SIV is not supported in FIPS mode");
        }
        C54042Qmq c54042Qmq = C54042Qmq.A01;
        c54042Qmq.A0B(AbstractC53356QDo.A03);
        c54042Qmq.A0A(AbstractC53356QDo.A02);
        c54042Qmq.A09(AbstractC53356QDo.A01);
        c54042Qmq.A08(AbstractC53356QDo.A00);
        c53736Qa2.A02(QDP.A03);
        QYN qyn = QYN.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("AES256_SIV", QCF.A00);
        C53534QMz c53534QMz = C53534QMz.A02;
        PPD ppd = new PPD();
        ppd.A00 = 64;
        ppd.A01 = c53534QMz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC50864Ofz.A1P(qyn, "AES256_SIV_RAW", ppd, mapA0w);
        QYM.A01.A00(QDP.A02, PPD.class);
        Qi1.A02.A01(QDP.A01, PPD.class);
        C53907QiP.A02.A02(QDP.A00);
    }
}
