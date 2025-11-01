package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qi1 {
    public static final InterfaceC55576Rkj A01;
    public static final Qi1 A02;
    public final Map A00 = AnonymousClass001.A0w();

    static {
        REV rev = new REV(9);
        A01 = rev;
        Qi1 qi1 = new Qi1();
        try {
            qi1.A01(rev, C51934POv.class);
            A02 = qi1;
        } catch (GeneralSecurityException e) {
            throw AbstractC50863Ofy.A0h("unexpected error.", e);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.Qi1) */
    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized PlJ A00(AbstractC52736PsU abstractC52736PsU, Qi1 qi1) {
        AbstractC51928POp abstractC51928POp;
        AbstractC51928POp abstractC51928POpA00;
        synchronized (qi1) {
            InterfaceC55576Rkj interfaceC55576Rkj = (InterfaceC55576Rkj) qi1.A00.get(abstractC52736PsU.getClass());
            if (interfaceC55576Rkj == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Cannot create a new key for parameters ");
                sbA0k.append(abstractC52736PsU);
                throw AbstractC44810L6p.A0w(AnonymousClass001.A0e(": no key creator for this class was registered.", sbA0k));
            }
            switch (((REV) interfaceC55576Rkj).f3192$t) {
                case 0:
                    PPA ppa = (PPA) abstractC52736PsU;
                    QJ8 qj8 = AbstractC53346QDc.A04;
                    int i = ppa.A00;
                    if (i != 16 && i != 32) {
                        throw AbstractC44810L6p.A0w("AES key size must be 16 or 32 bytes");
                    }
                    QYJ qyjA00 = QYJ.A00(i);
                    int i2 = ppa.A01;
                    QYJ qyjA002 = QYJ.A00(i2);
                    if (i != qyjA00.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("AES key size mismatch");
                    }
                    if (i2 != qyjA002.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("HMAC key size mismatch");
                    }
                    if (!ppa.A01()) {
                        QRP qrpA00 = QA2.A00(ppa, null);
                        C51938POz c51938POz = new C51938POz();
                        c51938POz.A00 = ppa;
                        c51938POz.A02 = qyjA00;
                        c51938POz.A03 = qyjA002;
                        c51938POz.A01 = qrpA00;
                        c51938POz.A04 = null;
                        abstractC51928POp = c51938POz;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                case 1:
                    PP7 pp7 = (PP7) abstractC52736PsU;
                    QJ8 qj82 = QD9.A02;
                    int i3 = pp7.A01;
                    if (i3 == 24) {
                        throw AbstractC44810L6p.A0w("192 bit AES GCM Parameters are not valid");
                    }
                    QYJ qyjA003 = QYJ.A00(i3);
                    if (i3 != qyjA003.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (!pp7.A01()) {
                        QRP qrpA002 = QA4.A00(pp7, null);
                        C51935POw c51935POw = new C51935POw();
                        c51935POw.A00 = pp7;
                        c51935POw.A02 = qyjA003;
                        c51935POw.A01 = qrpA002;
                        c51935POw.A03 = null;
                        abstractC51928POp = c51935POw;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                case 2:
                    PP8 pp8 = (PP8) abstractC52736PsU;
                    QJ8 qj83 = AbstractC53347QDd.A04;
                    int i4 = pp8.A01;
                    if (i4 == 24) {
                        throw AbstractC44810L6p.A0w("192 bit AES GCM Parameters are not valid");
                    }
                    QYJ qyjA004 = QYJ.A00(i4);
                    if (i4 != qyjA004.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (!pp8.A01()) {
                        QRP qrpA003 = QA6.A00(pp8, null);
                        C51936POx c51936POx = new C51936POx();
                        c51936POx.A00 = pp8;
                        c51936POx.A02 = qyjA004;
                        c51936POx.A01 = qrpA003;
                        c51936POx.A03 = null;
                        abstractC51928POp = c51936POx;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                case 3:
                    PPB ppb = (PPB) abstractC52736PsU;
                    QJ8 qj84 = QDN.A03;
                    int i5 = ppb.A00;
                    QYJ qyjA005 = QYJ.A00(i5);
                    if (i5 != qyjA005.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (!ppb.A01()) {
                        QRP qrpA004 = QA8.A00(ppb, null);
                        C51937POy c51937POy = new C51937POy();
                        c51937POy.A00 = ppb;
                        c51937POy.A02 = qyjA005;
                        c51937POy.A01 = qrpA004;
                        c51937POy.A03 = null;
                        abstractC51928POp = c51937POy;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                case 4:
                    QJ8 qj85 = QDA.A02;
                    abstractC51928POpA00 = PP2.A00(((PP4) abstractC52736PsU).A00, QYJ.A00(32), null);
                    break;
                case 5:
                    InterfaceC55576Rkj interfaceC55576Rkj2 = QDB.A01;
                    abstractC51928POpA00 = PP0.A00((PP6) abstractC52736PsU, null);
                    break;
                case 6:
                    InterfaceC55576Rkj interfaceC55576Rkj3 = QDC.A01;
                    abstractC51928POpA00 = PP1.A00((PP9) abstractC52736PsU, null);
                    break;
                case 7:
                    InterfaceC55576Rkj interfaceC55576Rkj4 = QDO.A01;
                    abstractC51928POpA00 = PP3.A00(((PP5) abstractC52736PsU).A00, QYJ.A00(32), null);
                    break;
                case 8:
                    PPD ppd = (PPD) abstractC52736PsU;
                    QJ8 qj86 = QDP.A03;
                    int i6 = ppd.A00;
                    if (i6 != 64) {
                        throw new InvalidAlgorithmParameterException(AbstractC10760Rg.A0q("invalid key size: ", ". Valid keys must have ", " bytes.", i6, 64));
                    }
                    QYJ qyjA006 = QYJ.A00(i6);
                    if (i6 != qyjA006.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (!ppd.A01()) {
                        QRP qrpA005 = QA9.A00(ppd, null);
                        C51931POs c51931POs = new C51931POs();
                        c51931POs.A00 = ppd;
                        c51931POs.A02 = qyjA006;
                        c51931POs.A01 = qrpA005;
                        c51931POs.A03 = null;
                        abstractC51928POp = c51931POs;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                case 9:
                    C51968PQd c51968PQd = ((C51934POv) abstractC52736PsU).A00.A00;
                    C53907QiP c53907QiP = C53907QiP.A02;
                    QO1 qo1A00 = C53907QiP.A00(c53907QiP, c51968PQd.typeUrl_);
                    if (!AnonymousClass001.A1U(c53907QiP.A01.get(c51968PQd.typeUrl_))) {
                        throw AbstractC44810L6p.A0w("Creating new keys is not allowed.");
                    }
                    C51967PQc c51967PQcA00 = qo1A00.A00(c51968PQd.value_);
                    String str = c51967PQcA00.typeUrl_;
                    C54619REb c54619REbA00 = C54619REb.A00(c51967PQcA00.A0H(), c51968PQd.A0H(), c51967PQcA00.value_, null, str);
                    C51930POr c51930POr = new C51930POr();
                    c51930POr.A00 = c54619REbA00;
                    abstractC51928POp = c51930POr;
                    break;
                case 10:
                    PPH pph = (PPH) abstractC52736PsU;
                    QJ8 qj87 = QDQ.A02;
                    int i7 = pph.A00;
                    if (i7 != 32) {
                        throw AbstractC44810L6p.A0w("AesCmacKey size wrong, must be 32 bytes");
                    }
                    QYJ qyjA007 = QYJ.A00(i7);
                    if (i7 != qyjA007.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (!pph.A01()) {
                        QRP qrpA006 = QAB.A00(pph, null);
                        PPF ppf = new PPF();
                        ppf.A00 = pph;
                        ppf.A02 = qyjA007;
                        ppf.A01 = qrpA006;
                        ppf.A03 = null;
                        abstractC51928POp = ppf;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                case 11:
                    PPI ppi = (PPI) abstractC52736PsU;
                    QJ8 qj88 = AbstractC53352QDi.A04;
                    int i8 = ppi.A00;
                    QYJ qyjA008 = QYJ.A00(i8);
                    if (i8 != qyjA008.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (!ppi.A01()) {
                        QRP qrpA007 = QAD.A00(ppi, null);
                        PPG ppg = new PPG();
                        ppg.A00 = ppi;
                        ppg.A02 = qyjA008;
                        ppg.A01 = qrpA007;
                        ppg.A03 = null;
                        abstractC51928POp = ppg;
                        break;
                    } else {
                        throw AbstractC50863Ofy.A0z();
                    }
                default:
                    abstractC51928POpA00 = null;
                    break;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC51928POpA00 = abstractC51928POp;
        }
        return abstractC51928POpA00;
    }

    public synchronized void A01(InterfaceC55576Rkj creator, Class parametersClass) {
        Map map = this.A00;
        InterfaceC55576Rkj interfaceC55576Rkj = (InterfaceC55576Rkj) map.get(parametersClass);
        if (interfaceC55576Rkj != null && !interfaceC55576Rkj.equals(creator)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Different key creator for parameters class ");
            sbA0k.append(parametersClass);
            throw AbstractC44810L6p.A0w(AnonymousClass001.A0e(" already inserted", sbA0k));
        }
        map.put(parametersClass, creator);
    }
}
