package p000X;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qmq */
/* loaded from: classes10.dex */
public final class C54042Qmq {
    public static final C54042Qmq A01;
    public final AtomicReference A00;

    static {
        try {
            C54042Qmq c54042Qmq = new C54042Qmq();
            c54042Qmq.A09(new C53451QHx(new REU(9), C51930POr.class));
            A01 = c54042Qmq;
        } catch (Exception e) {
            throw new C55170Rbj(e);
        }
    }

    public C54042Qmq() {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A00 = AbstractC50863Ofy.A19(new C53486QJp(AnonymousClass001.A0w(), mapA0w, AnonymousClass001.A0w(), AnonymousClass001.A0w()));
    }

    public static PPP A00(PPJ ppj) {
        return ppj.A04().A0E();
    }

    public static PPP A01(PPJ ppj, QYJ qyj) {
        byte[] bArrA01 = qyj.A00.A01();
        PPP pppA01 = RKR.A01(bArrA01, 0, bArrA01.length);
        ppj.A05();
        return pppA01;
    }

    public static QYJ A02(RKR rkr) {
        return QYJ.A01(rkr.A04());
    }

    public static void A03(PQ3 pq3, PPJ ppj) {
        pq3.A08(ppj.A04().A0E());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlJ A04(InterfaceC55751Rnv interfaceC55751Rnv) {
        C53525QMq c53525QMq;
        C53528QMt c53528QMt;
        C53529QMu c53529QMu;
        C53530QMv c53530QMv;
        C53531QMw c53531QMw;
        C53532QMx c53532QMx;
        C53533QMy c53533QMy;
        C51938POz c51938POz;
        C53486QJp c53486QJp = (C53486QJp) this.A00.get();
        C53591QQf c53591QQf = new C53591QQf(interfaceC55751Rnv.B2y(), interfaceC55751Rnv.getClass());
        Map map = c53486QJp.A00;
        if (!map.containsKey(c53591QQf)) {
            throw AbstractC50865Og0.A13(c53591QQf, "No Key Parser for requested key type ", AnonymousClass001.A0k());
        }
        switch (((RET) ((C53450QHw) map.get(c53591QQf)).A01).f3190$t) {
            case 0:
                C54619REb c54619REb = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb.A05.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                }
                try {
                    PQQ pqq = (PQQ) PPK.A01(c54619REb.A02, C53853QhN.A00(), PQQ.DEFAULT_INSTANCE);
                    if (pqq.version_ != 0) {
                        throw AbstractC50865Og0.A14(pqq, "KmsAeadKey are only accepted with version 0, got ", AnonymousClass001.A0k());
                    }
                    PQ8 pq8 = pqq.params_;
                    if (pq8 == null) {
                        pq8 = PQ8.DEFAULT_INSTANCE;
                    }
                    String str = pq8.keyUri_;
                    PjK pjK = c54619REb.A01;
                    int iOrdinal = pjK.ordinal();
                    if (iOrdinal == 1) {
                        c53525QMq = C53525QMq.A02;
                    } else {
                        if (iOrdinal != 3) {
                            throw AbstractC50865Og0.A12(pjK);
                        }
                        c53525QMq = C53525QMq.A01;
                    }
                    PP6 pp6 = new PP6();
                    pp6.A01 = str;
                    pp6.A00 = c53525QMq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return PP0.A00(pp6, c54619REb.A04);
                } catch (Pd2 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
                }
            case 1:
                C54619REb c54619REb2 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb2.A05.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                }
                try {
                    PQR pqr = (PQR) PPK.A01(c54619REb2.A02, C53853QhN.A00(), PQR.DEFAULT_INSTANCE);
                    if (pqr.version_ != 0) {
                        throw AbstractC50865Og0.A14(pqr, "KmsEnvelopeAeadKeys are only accepted with version 0, got ", AnonymousClass001.A0k());
                    }
                    PQS pqs = pqr.params_;
                    if (pqs == null) {
                        pqs = PQS.DEFAULT_INSTANCE;
                    }
                    return PP1.A00(AbstractC53845QhC.A00(pqs, c54619REb2.A01), c54619REb2.A04);
                } catch (Pd2 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e2);
                }
            case 2:
                C54619REb c54619REb3 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb3.A05.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    PQU pqu = (PQU) PPK.A01(c54619REb3.A02, C53853QhN.A00(), PQU.DEFAULT_INSTANCE);
                    if (pqu.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    PQV pqv = pqu.aesCtrKey_;
                    PQV pqv2 = pqv;
                    if (pqv == null) {
                        pqv = PQV.DEFAULT_INSTANCE;
                    }
                    if (pqv.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    PQX pqx = pqu.hmacKey_;
                    PQX pqx2 = pqx;
                    if (pqx == null) {
                        pqx = PQX.DEFAULT_INSTANCE;
                    }
                    if (pqx.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys inner HMAC keys are accepted");
                    }
                    PQV pqv3 = pqv2;
                    if (pqv2 == null) {
                        pqv3 = PQV.DEFAULT_INSTANCE;
                    }
                    int iA02 = pqv3.keyValue_.A02();
                    if (iA02 != 16 && iA02 != 24 && iA02 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(iA02)});
                    }
                    Integer numValueOf = Integer.valueOf(iA02);
                    PQX pqx3 = pqx2;
                    if (pqx2 == null) {
                        pqx3 = PQX.DEFAULT_INSTANCE;
                    }
                    int iA022 = pqx3.keyValue_.A02();
                    if (iA022 < 16) {
                        throw AbstractC50864Ofz.A1B("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", new Object[]{Integer.valueOf(iA022)});
                    }
                    Integer numValueOf2 = Integer.valueOf(iA022);
                    if (pqv2 == null) {
                        pqv2 = PQV.DEFAULT_INSTANCE;
                    }
                    PQ6 pq6 = pqv2.params_;
                    if (pq6 == null) {
                        pq6 = PQ6.DEFAULT_INSTANCE;
                    }
                    int i = pq6.ivSize_;
                    if (i < 12 || i > 16) {
                        throw AbstractC50864Ofz.A1A("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", new Object[]{Integer.valueOf(i)});
                    }
                    Integer numValueOf3 = Integer.valueOf(i);
                    PQX pqx4 = pqx2;
                    if (pqx2 == null) {
                        pqx4 = PQX.DEFAULT_INSTANCE;
                    }
                    C51966PQb c51966PQb = pqx4.params_;
                    if (c51966PQb == null) {
                        c51966PQb = C51966PQb.DEFAULT_INSTANCE;
                    }
                    int i2 = c51966PQb.tagSize_;
                    if (i2 < 10) {
                        throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; must be at least 10 bytes", new Object[]{Integer.valueOf(i2)});
                    }
                    Integer numValueOf4 = Integer.valueOf(i2);
                    if (pqx2 == null) {
                        pqx2 = PQX.DEFAULT_INSTANCE;
                    }
                    C51966PQb c51966PQb2 = pqx2.params_;
                    if (c51966PQb2 == null) {
                        c51966PQb2 = C51966PQb.DEFAULT_INSTANCE;
                    }
                    QN2 qn2A00 = AbstractC53967Qk3.A00(c51966PQb2.A0H());
                    PjK pjK2 = c54619REb3.A01;
                    int iOrdinal2 = pjK2.ordinal();
                    if (iOrdinal2 == 1) {
                        c53528QMt = C53528QMt.A03;
                    } else if (iOrdinal2 == 4 || iOrdinal2 == 2) {
                        c53528QMt = C53528QMt.A01;
                    } else {
                        if (iOrdinal2 != 3) {
                            throw AbstractC50865Og0.A12(pjK2);
                        }
                        c53528QMt = C53528QMt.A02;
                    }
                    PPA ppaA00 = QA3.A00(qn2A00, c53528QMt, numValueOf, numValueOf2, numValueOf3, numValueOf4);
                    PQV pqv4 = pqu.aesCtrKey_;
                    if (pqv4 == null) {
                        pqv4 = PQV.DEFAULT_INSTANCE;
                    }
                    QYJ qyjA02 = A02(pqv4.keyValue_);
                    PQX pqx5 = pqu.hmacKey_;
                    if (pqx5 == null) {
                        pqx5 = PQX.DEFAULT_INSTANCE;
                    }
                    QYJ qyjA022 = A02(pqx5.keyValue_);
                    Integer num = c54619REb3.A04;
                    if (ppaA00.A00 != qyjA02.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("AES key size mismatch");
                    }
                    if (ppaA00.A01 != qyjA022.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("HMAC key size mismatch");
                    }
                    if (ppaA00.A01()) {
                        if (num == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA00 = QA2.A00(ppaA00, num);
                    C51938POz c51938POz2 = new C51938POz();
                    c51938POz2.A00 = ppaA00;
                    c51938POz2.A02 = qyjA02;
                    c51938POz2.A03 = qyjA022;
                    c51938POz2.A01 = qrpA00;
                    c51938POz2.A04 = num;
                    c51938POz = c51938POz2;
                    break;
                } catch (Pd2 unused) {
                    throw AbstractC44810L6p.A0w("Parsing AesCtrHmacAeadKey failed");
                }
                break;
            case 3:
                C54619REb c54619REb4 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb4.A05.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                }
                try {
                    PQW pqw = (PQW) PPK.A01(c54619REb4.A02, C53853QhN.A00(), PQW.DEFAULT_INSTANCE);
                    if (pqw.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    int iA023 = pqw.keyValue_.A02();
                    if (iA023 != 16 && iA023 != 24 && iA023 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(iA023)});
                    }
                    Integer numValueOf5 = Integer.valueOf(iA023);
                    PQ7 pq7 = pqw.params_;
                    if (pq7 == null) {
                        pq7 = PQ7.DEFAULT_INSTANCE;
                    }
                    int i3 = pq7.ivSize_;
                    if (i3 != 12 && i3 != 16) {
                        throw AbstractC50864Ofz.A1A("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", new Object[]{Integer.valueOf(i3)});
                    }
                    Integer numValueOf6 = Integer.valueOf(i3);
                    PjK pjK3 = c54619REb4.A01;
                    int iOrdinal3 = pjK3.ordinal();
                    if (iOrdinal3 == 1) {
                        c53529QMu = C53529QMu.A03;
                    } else if (iOrdinal3 == 4 || iOrdinal3 == 2) {
                        c53529QMu = C53529QMu.A01;
                    } else {
                        if (iOrdinal3 != 3) {
                            throw AbstractC50865Og0.A12(pjK3);
                        }
                        c53529QMu = C53529QMu.A02;
                    }
                    PP7 pp7A00 = QA5.A00(c53529QMu, numValueOf6, numValueOf5);
                    QYJ qyjA023 = A02(pqw.keyValue_);
                    Integer num2 = c54619REb4.A04;
                    if (pp7A00.A01 != qyjA023.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (pp7A00.A01()) {
                        if (num2 == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num2 != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA002 = QA4.A00(pp7A00, num2);
                    C51935POw c51935POw = new C51935POw();
                    c51935POw.A00 = pp7A00;
                    c51935POw.A02 = qyjA023;
                    c51935POw.A01 = qrpA002;
                    c51935POw.A03 = num2;
                    c51938POz = c51935POw;
                    break;
                } catch (Pd2 unused2) {
                    throw AbstractC44810L6p.A0w("Parsing AesEaxcKey failed");
                }
                break;
            case 4:
                C54619REb c54619REb5 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb5.A05.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                }
                try {
                    PQA pqa = (PQA) PPK.A01(c54619REb5.A02, C53853QhN.A00(), PQA.DEFAULT_INSTANCE);
                    if (pqa.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    int iA024 = pqa.keyValue_.A02();
                    if (iA024 != 16 && iA024 != 24 && iA024 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(iA024)});
                    }
                    Integer numValueOf7 = Integer.valueOf(iA024);
                    PjK pjK4 = c54619REb5.A01;
                    int iOrdinal4 = pjK4.ordinal();
                    if (iOrdinal4 == 1) {
                        c53530QMv = C53530QMv.A03;
                    } else if (iOrdinal4 == 4 || iOrdinal4 == 2) {
                        c53530QMv = C53530QMv.A01;
                    } else {
                        if (iOrdinal4 != 3) {
                            throw AbstractC50865Og0.A12(pjK4);
                        }
                        c53530QMv = C53530QMv.A02;
                    }
                    PP8 pp8A00 = QA7.A00(c53530QMv, numValueOf7);
                    QYJ qyjA024 = A02(pqa.keyValue_);
                    Integer num3 = c54619REb5.A04;
                    if (pp8A00.A01 != qyjA024.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (pp8A00.A01()) {
                        if (num3 == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num3 != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA003 = QA6.A00(pp8A00, num3);
                    C51936POx c51936POx = new C51936POx();
                    c51936POx.A00 = pp8A00;
                    c51936POx.A02 = qyjA024;
                    c51936POx.A01 = qrpA003;
                    c51936POx.A03 = num3;
                    c51938POz = c51936POx;
                    break;
                } catch (Pd2 unused3) {
                    throw AbstractC44810L6p.A0w("Parsing AesGcmKey failed");
                }
            case 5:
                C54619REb c54619REb6 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb6.A05.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                }
                try {
                    PQC pqc = (PQC) PPK.A01(c54619REb6.A02, C53853QhN.A00(), PQC.DEFAULT_INSTANCE);
                    if (pqc.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    int iA025 = pqc.keyValue_.A02();
                    if (iA025 != 16 && iA025 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", new Object[]{Integer.valueOf(iA025)});
                    }
                    Integer numValueOf8 = Integer.valueOf(iA025);
                    PjK pjK5 = c54619REb6.A01;
                    int iOrdinal5 = pjK5.ordinal();
                    if (iOrdinal5 == 1) {
                        c53531QMw = C53531QMw.A03;
                    } else if (iOrdinal5 == 4 || iOrdinal5 == 2) {
                        c53531QMw = C53531QMw.A01;
                    } else {
                        if (iOrdinal5 != 3) {
                            throw AbstractC50865Og0.A12(pjK5);
                        }
                        c53531QMw = C53531QMw.A02;
                    }
                    if (numValueOf8 == null) {
                        throw AbstractC44810L6p.A0w("Key size is not set");
                    }
                    PPB ppb = new PPB(c53531QMw, numValueOf8.intValue());
                    QYJ qyjA025 = A02(pqc.keyValue_);
                    Integer num4 = c54619REb6.A04;
                    if (ppb.A00 != qyjA025.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (ppb.A01()) {
                        if (num4 == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num4 != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA004 = QA8.A00(ppb, num4);
                    C51937POy c51937POy = new C51937POy();
                    c51937POy.A00 = ppb;
                    c51937POy.A02 = qyjA025;
                    c51937POy.A01 = qrpA004;
                    c51937POy.A03 = num4;
                    c51938POz = c51937POy;
                    break;
                } catch (Pd2 unused4) {
                    throw AbstractC44810L6p.A0w("Parsing AesGcmSivKey failed");
                }
                break;
            case 6:
                C54619REb c54619REb7 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb7.A05.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    PQG pqg = (PQG) PPK.A01(c54619REb7.A02, C53853QhN.A00(), PQG.DEFAULT_INSTANCE);
                    if (pqg.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    PjK pjK6 = c54619REb7.A01;
                    int iOrdinal6 = pjK6.ordinal();
                    if (iOrdinal6 == 1) {
                        c53532QMx = C53532QMx.A03;
                    } else if (iOrdinal6 == 4 || iOrdinal6 == 2) {
                        c53532QMx = C53532QMx.A01;
                    } else {
                        if (iOrdinal6 != 3) {
                            throw AbstractC50865Og0.A12(pjK6);
                        }
                        c53532QMx = C53532QMx.A02;
                    }
                    return PP2.A00(c53532QMx, A02(pqg.keyValue_), c54619REb7.A04);
                } catch (Pd2 unused5) {
                    throw AbstractC44810L6p.A0w("Parsing ChaCha20Poly1305Key failed");
                }
            case 7:
                C54619REb c54619REb8 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb8.A05.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    PQK pqk = (PQK) PPK.A01(c54619REb8.A02, C53853QhN.A00(), PQK.DEFAULT_INSTANCE);
                    if (pqk.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    PjK pjK7 = c54619REb8.A01;
                    int iOrdinal7 = pjK7.ordinal();
                    if (iOrdinal7 == 1) {
                        c53533QMy = C53533QMy.A03;
                    } else if (iOrdinal7 == 4 || iOrdinal7 == 2) {
                        c53533QMy = C53533QMy.A01;
                    } else {
                        if (iOrdinal7 != 3) {
                            throw AbstractC50865Og0.A12(pjK7);
                        }
                        c53533QMy = C53533QMy.A02;
                    }
                    return PP3.A00(c53533QMy, A02(pqk.keyValue_), c54619REb8.A04);
                } catch (Pd2 unused6) {
                    throw AbstractC44810L6p.A0w("Parsing XChaCha20Poly1305Key failed");
                }
            case 8:
                C54619REb c54619REb9 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb9.A05.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to AesSivParameters.parseParameters");
                }
                try {
                    PQE pqe = (PQE) PPK.A01(c54619REb9.A02, C53853QhN.A00(), PQE.DEFAULT_INSTANCE);
                    if (pqe.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    int iA026 = pqe.keyValue_.A02();
                    if (iA026 != 32 && iA026 != 48 && iA026 != 64) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", new Object[]{Integer.valueOf(iA026)});
                    }
                    Integer numValueOf9 = Integer.valueOf(iA026);
                    PjK pjK8 = c54619REb9.A01;
                    Map map2 = AbstractC53356QDo.A04;
                    if (!map2.containsKey(pjK8)) {
                        throw AbstractC50865Og0.A12(pjK8);
                    }
                    C53534QMz c53534QMz = (C53534QMz) map2.get(pjK8);
                    if (numValueOf9 == null) {
                        throw AbstractC44810L6p.A0w("Key size is not set");
                    }
                    if (c53534QMz == null) {
                        throw AbstractC44810L6p.A0w("Variant is not set");
                    }
                    int iIntValue = numValueOf9.intValue();
                    PPD ppd = new PPD();
                    ppd.A00 = iIntValue;
                    ppd.A01 = c53534QMz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    QYJ qyjA026 = A02(pqe.keyValue_);
                    Integer num5 = c54619REb9.A04;
                    if (ppd.A00 != qyjA026.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (ppd.A01()) {
                        if (num5 == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num5 != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA005 = QA9.A00(ppd, num5);
                    C51931POs c51931POs = new C51931POs();
                    c51931POs.A00 = ppd;
                    c51931POs.A02 = qyjA026;
                    c51931POs.A01 = qrpA005;
                    c51931POs.A03 = num5;
                    c51938POz = c51931POs;
                    break;
                } catch (Pd2 unused7) {
                    throw AbstractC44810L6p.A0w("Parsing AesSivKey failed");
                }
            case 9:
                C54619REb c54619REb10 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb10.A05.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                }
                try {
                    PQT pqt = (PQT) PPK.A01(c54619REb10.A02, C53853QhN.A00(), PQT.DEFAULT_INSTANCE);
                    if (pqt.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    int iA027 = pqt.keyValue_.A02();
                    if (iA027 != 16 && iA027 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(iA027 * 8)});
                    }
                    Integer numValueOf10 = Integer.valueOf(iA027);
                    PQ5 pq5 = pqt.params_;
                    if (pq5 == null) {
                        pq5 = PQ5.DEFAULT_INSTANCE;
                    }
                    int i4 = pq5.tagSize_;
                    if (i4 < 10 || 16 < i4) {
                        throw AbstractC50864Ofz.A19("Invalid tag size for AesCmacParameters: ", i4);
                    }
                    PPH pphA00 = QAC.A00(AbstractC53848QhF.A00(c54619REb10.A01), numValueOf10, Integer.valueOf(i4));
                    QYJ qyjA027 = A02(pqt.keyValue_);
                    Integer num6 = c54619REb10.A04;
                    if (pphA00.A00 != qyjA027.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (pphA00.A01()) {
                        if (num6 == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num6 != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA006 = QAB.A00(pphA00, num6);
                    PPF ppf = new PPF();
                    ppf.A00 = pphA00;
                    ppf.A02 = qyjA027;
                    ppf.A01 = qrpA006;
                    ppf.A03 = num6;
                    c51938POz = ppf;
                    break;
                } catch (Pd2 | IllegalArgumentException unused8) {
                    throw AbstractC44810L6p.A0w("Parsing AesCmacKey failed");
                }
                break;
            case 10:
                C54619REb c54619REb11 = (C54619REb) interfaceC55751Rnv;
                if (!c54619REb11.A05.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw AnonymousClass001.A0L("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    PQX pqx6 = (PQX) PPK.A01(c54619REb11.A02, C53853QhN.A00(), PQX.DEFAULT_INSTANCE);
                    if (pqx6.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    Integer numValueOf11 = Integer.valueOf(pqx6.keyValue_.A02());
                    C51966PQb c51966PQb3 = pqx6.params_;
                    C51966PQb c51966PQb4 = c51966PQb3;
                    if (c51966PQb3 == null) {
                        c51966PQb3 = C51966PQb.DEFAULT_INSTANCE;
                    }
                    Integer numValueOf12 = Integer.valueOf(c51966PQb3.tagSize_);
                    C52760Psv c52760Psv = QVX.A00;
                    if (c51966PQb4 == null) {
                        c51966PQb4 = C51966PQb.DEFAULT_INSTANCE;
                    }
                    PPI ppiA00 = QAE.A00((QN3) c52760Psv.A00(c51966PQb4.A0H()), (QN1) QVX.A01.A00(c54619REb11.A01), numValueOf11, numValueOf12);
                    QYJ qyjA028 = A02(pqx6.keyValue_);
                    Integer num7 = c54619REb11.A04;
                    if (ppiA00.A00 != qyjA028.A00.A00.length) {
                        throw AbstractC44810L6p.A0w("Key size mismatch");
                    }
                    if (ppiA00.A01()) {
                        if (num7 == null) {
                            throw AbstractC50863Ofy.A0z();
                        }
                    } else if (num7 != null) {
                        throw AbstractC44810L6p.A0w("Cannot create key with ID requirement with parameters without ID requirement");
                    }
                    QRP qrpA007 = QAD.A00(ppiA00, num7);
                    PPG ppg = new PPG();
                    ppg.A00 = ppiA00;
                    ppg.A02 = qyjA028;
                    ppg.A01 = qrpA007;
                    ppg.A03 = num7;
                    c51938POz = ppg;
                    break;
                } catch (Pd2 | IllegalArgumentException unused9) {
                    throw AbstractC44810L6p.A0w("Parsing HmacKey failed");
                }
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51938POz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC52736PsU A05(InterfaceC55751Rnv interfaceC55751Rnv) throws Throwable {
        C53525QMq c53525QMq;
        C53528QMt c53528QMt;
        C53529QMu c53529QMu;
        C53530QMv c53530QMv;
        C53531QMw c53531QMw;
        C53532QMx c53532QMx;
        C53533QMy c53533QMy;
        PP6 pp6;
        C53486QJp c53486QJp = (C53486QJp) this.A00.get();
        C53591QQf c53591QQf = new C53591QQf(interfaceC55751Rnv.B2y(), interfaceC55751Rnv.getClass());
        Map map = c53486QJp.A02;
        if (!map.containsKey(c53591QQf)) {
            throw AbstractC50865Og0.A13(c53591QQf, "No Parameters Parser for requested key type ", AnonymousClass001.A0k());
        }
        switch (((REX) ((C53452QHy) map.get(c53591QQf)).A01).f3194$t) {
            case 0:
                C51968PQd c51968PQd = ((C54618REa) interfaceC55751Rnv).A00;
                String str = c51968PQd.typeUrl_;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ", str);
                }
                try {
                    String str2 = ((PQ8) PPK.A01(c51968PQd.value_, C53853QhN.A00(), PQ8.DEFAULT_INSTANCE)).keyUri_;
                    PjK pjKA0H = c51968PQd.A0H();
                    int iOrdinal = pjKA0H.ordinal();
                    if (iOrdinal == 1) {
                        c53525QMq = C53525QMq.A02;
                    } else {
                        if (iOrdinal != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H);
                        }
                        c53525QMq = C53525QMq.A01;
                    }
                    PP6 pp62 = new PP6();
                    pp62.A01 = str2;
                    pp62.A00 = c53525QMq;
                    pp6 = pp62;
                    break;
                } catch (Pd2 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
                }
            case 1:
                C51968PQd c51968PQd2 = ((C54618REa) interfaceC55751Rnv).A00;
                String str3 = c51968PQd2.typeUrl_;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ", str3);
                }
                try {
                    return AbstractC53845QhC.A00((PQS) PPK.A01(c51968PQd2.value_, C53853QhN.A00(), PQS.DEFAULT_INSTANCE), c51968PQd2.A0H());
                } catch (Pd2 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
                }
            case 2:
                C51968PQd c51968PQd3 = ((C54618REa) interfaceC55751Rnv).A00;
                String str4 = c51968PQd3.typeUrl_;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ", str4);
                }
                try {
                    PQM pqm = (PQM) PPK.A01(c51968PQd3.value_, C53853QhN.A00(), PQM.DEFAULT_INSTANCE);
                    PQY pqy = pqm.hmacKeyFormat_;
                    PQY pqy2 = pqy;
                    if (pqy == null) {
                        pqy = PQY.DEFAULT_INSTANCE;
                    }
                    if (pqy.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    PQN pqn = pqm.aesCtrKeyFormat_;
                    PQN pqn2 = pqn;
                    if (pqn == null) {
                        pqn = PQN.DEFAULT_INSTANCE;
                    }
                    int i = pqn.keySize_;
                    if (i != 16 && i != 24 && i != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", AnonymousClass001.A1Z(i));
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    PQY pqy3 = pqy2;
                    if (pqy2 == null) {
                        pqy3 = PQY.DEFAULT_INSTANCE;
                    }
                    int i2 = pqy3.keySize_;
                    if (i2 < 16) {
                        throw AbstractC50864Ofz.A1B("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", AnonymousClass001.A1Z(i2));
                    }
                    Integer numValueOf2 = Integer.valueOf(i2);
                    if (pqn2 == null) {
                        pqn2 = PQN.DEFAULT_INSTANCE;
                    }
                    PQ6 pq6 = pqn2.params_;
                    if (pq6 == null) {
                        pq6 = PQ6.DEFAULT_INSTANCE;
                    }
                    int i3 = pq6.ivSize_;
                    if (i3 < 12 || i3 > 16) {
                        throw AbstractC50864Ofz.A1A("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", AnonymousClass001.A1Z(i3));
                    }
                    Integer numValueOf3 = Integer.valueOf(i3);
                    PQY pqy4 = pqy2;
                    if (pqy2 == null) {
                        pqy4 = PQY.DEFAULT_INSTANCE;
                    }
                    C51966PQb c51966PQb = pqy4.params_;
                    if (c51966PQb == null) {
                        c51966PQb = C51966PQb.DEFAULT_INSTANCE;
                    }
                    int i4 = c51966PQb.tagSize_;
                    if (i4 < 10) {
                        throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d; must be at least 10 bytes", AnonymousClass001.A1Z(i4));
                    }
                    Integer numValueOf4 = Integer.valueOf(i4);
                    if (pqy2 == null) {
                        pqy2 = PQY.DEFAULT_INSTANCE;
                    }
                    C51966PQb c51966PQb2 = pqy2.params_;
                    if (c51966PQb2 == null) {
                        c51966PQb2 = C51966PQb.DEFAULT_INSTANCE;
                    }
                    QN2 qn2A00 = AbstractC53967Qk3.A00(c51966PQb2.A0H());
                    PjK pjKA0H2 = c51968PQd3.A0H();
                    int iOrdinal2 = pjKA0H2.ordinal();
                    if (iOrdinal2 == 1) {
                        c53528QMt = C53528QMt.A03;
                    } else if (iOrdinal2 == 4 || iOrdinal2 == 2) {
                        c53528QMt = C53528QMt.A01;
                    } else {
                        if (iOrdinal2 != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H2);
                        }
                        c53528QMt = C53528QMt.A02;
                    }
                    return QA3.A00(qn2A00, c53528QMt, numValueOf, numValueOf2, numValueOf3, numValueOf4);
                } catch (Pd2 e3) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e3);
                }
            case 3:
                C51968PQd c51968PQd4 = ((C54618REa) interfaceC55751Rnv).A00;
                String str5 = c51968PQd4.typeUrl_;
                if (!str5.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ", str5);
                }
                try {
                    PQO pqo = (PQO) PPK.A01(c51968PQd4.value_, C53853QhN.A00(), PQO.DEFAULT_INSTANCE);
                    int i5 = pqo.keySize_;
                    if (i5 != 16 && i5 != 24 && i5 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", AnonymousClass001.A1Z(i5));
                    }
                    Integer numValueOf5 = Integer.valueOf(i5);
                    PQ7 pq7 = pqo.params_;
                    if (pq7 == null) {
                        pq7 = PQ7.DEFAULT_INSTANCE;
                    }
                    int i6 = pq7.ivSize_;
                    if (i6 != 12 && i6 != 16) {
                        throw AbstractC50864Ofz.A1A("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", AnonymousClass001.A1Z(i6));
                    }
                    Integer numValueOf6 = Integer.valueOf(i6);
                    PjK pjKA0H3 = c51968PQd4.A0H();
                    int iOrdinal3 = pjKA0H3.ordinal();
                    if (iOrdinal3 == 1) {
                        c53529QMu = C53529QMu.A03;
                    } else if (iOrdinal3 == 4 || iOrdinal3 == 2) {
                        c53529QMu = C53529QMu.A01;
                    } else {
                        if (iOrdinal3 != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H3);
                        }
                        c53529QMu = C53529QMu.A02;
                    }
                    return QA5.A00(c53529QMu, numValueOf6, numValueOf5);
                } catch (Pd2 e4) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e4);
                }
            case 4:
                C51968PQd c51968PQd5 = ((C54618REa) interfaceC55751Rnv).A00;
                String str6 = c51968PQd5.typeUrl_;
                if (!str6.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ", str6);
                }
                try {
                    PQB pqb = (PQB) PPK.A01(c51968PQd5.value_, C53853QhN.A00(), PQB.DEFAULT_INSTANCE);
                    if (pqb.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 parameters are accepted");
                    }
                    int i7 = pqb.keySize_;
                    if (i7 != 16 && i7 != 24 && i7 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", AnonymousClass001.A1Z(i7));
                    }
                    Integer numValueOf7 = Integer.valueOf(i7);
                    PjK pjKA0H4 = c51968PQd5.A0H();
                    int iOrdinal4 = pjKA0H4.ordinal();
                    if (iOrdinal4 == 1) {
                        c53530QMv = C53530QMv.A03;
                    } else if (iOrdinal4 == 4 || iOrdinal4 == 2) {
                        c53530QMv = C53530QMv.A01;
                    } else {
                        if (iOrdinal4 != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H4);
                        }
                        c53530QMv = C53530QMv.A02;
                    }
                    return QA7.A00(c53530QMv, numValueOf7);
                } catch (Pd2 e5) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e5);
                }
            case 5:
                C51968PQd c51968PQd6 = ((C54618REa) interfaceC55751Rnv).A00;
                String str7 = c51968PQd6.typeUrl_;
                if (!str7.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ", str7);
                }
                try {
                    PQD pqd = (PQD) PPK.A01(c51968PQd6.value_, C53853QhN.A00(), PQD.DEFAULT_INSTANCE);
                    if (pqd.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 parameters are accepted");
                    }
                    int i8 = pqd.keySize_;
                    if (i8 != 16 && i8 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", AnonymousClass001.A1Z(i8));
                    }
                    Integer numValueOf8 = Integer.valueOf(i8);
                    PjK pjKA0H5 = c51968PQd6.A0H();
                    int iOrdinal5 = pjKA0H5.ordinal();
                    if (iOrdinal5 == 1) {
                        c53531QMw = C53531QMw.A03;
                    } else if (iOrdinal5 == 4 || iOrdinal5 == 2) {
                        c53531QMw = C53531QMw.A01;
                    } else {
                        if (iOrdinal5 != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H5);
                        }
                        c53531QMw = C53531QMw.A02;
                    }
                    if (numValueOf8 != null) {
                        return new PPB(c53531QMw, numValueOf8.intValue());
                    }
                    throw AbstractC44810L6p.A0w("Key size is not set");
                } catch (Pd2 e6) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e6);
                }
            case 6:
                C51968PQd c51968PQd7 = ((C54618REa) interfaceC55751Rnv).A00;
                String str8 = c51968PQd7.typeUrl_;
                if (!str8.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ", str8);
                }
                try {
                    PPK.A01(c51968PQd7.value_, C53853QhN.A00(), PQ4.DEFAULT_INSTANCE);
                    PjK pjKA0H6 = c51968PQd7.A0H();
                    int iOrdinal6 = pjKA0H6.ordinal();
                    if (iOrdinal6 == 1) {
                        c53532QMx = C53532QMx.A03;
                    } else if (iOrdinal6 == 4 || iOrdinal6 == 2) {
                        c53532QMx = C53532QMx.A01;
                    } else {
                        if (iOrdinal6 != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H6);
                        }
                        c53532QMx = C53532QMx.A02;
                    }
                    PP4 pp4 = new PP4();
                    pp4.A00 = c53532QMx;
                    pp6 = pp4;
                    break;
                } catch (Pd2 e7) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e7);
                }
                break;
            case 7:
                C51968PQd c51968PQd8 = ((C54618REa) interfaceC55751Rnv).A00;
                String str9 = c51968PQd8.typeUrl_;
                if (!str9.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ", str9);
                }
                try {
                    if (((PQ9) PPK.A01(c51968PQd8.value_, C53853QhN.A00(), PQ9.DEFAULT_INSTANCE)).version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 parameters are accepted");
                    }
                    PjK pjKA0H7 = c51968PQd8.A0H();
                    int iOrdinal7 = pjKA0H7.ordinal();
                    if (iOrdinal7 == 1) {
                        c53533QMy = C53533QMy.A03;
                    } else if (iOrdinal7 == 4 || iOrdinal7 == 2) {
                        c53533QMy = C53533QMy.A01;
                    } else {
                        if (iOrdinal7 != 3) {
                            throw AbstractC50865Og0.A12(pjKA0H7);
                        }
                        c53533QMy = C53533QMy.A02;
                    }
                    PP5 pp5 = new PP5();
                    pp5.A00 = c53533QMy;
                    pp6 = pp5;
                    break;
                } catch (Pd2 e8) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e8);
                }
                break;
            case 8:
                C51968PQd c51968PQd9 = ((C54618REa) interfaceC55751Rnv).A00;
                String str10 = c51968PQd9.typeUrl_;
                if (!str10.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to AesSivParameters.parseParameters: ", str10);
                }
                try {
                    PQF pqf = (PQF) PPK.A01(c51968PQd9.value_, C53853QhN.A00(), PQF.DEFAULT_INSTANCE);
                    if (pqf.version_ != 0) {
                        throw AbstractC44810L6p.A0w("Only version 0 keys are accepted");
                    }
                    int i9 = pqf.keySize_;
                    if (i9 != 32 && i9 != 48 && i9 != 64) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", AnonymousClass001.A1Z(i9));
                    }
                    Integer numValueOf9 = Integer.valueOf(i9);
                    PjK pjKA0H8 = c51968PQd9.A0H();
                    Map map2 = AbstractC53356QDo.A04;
                    if (!map2.containsKey(pjKA0H8)) {
                        throw AbstractC50865Og0.A12(pjKA0H8);
                    }
                    C53534QMz c53534QMz = (C53534QMz) map2.get(pjKA0H8);
                    if (numValueOf9 == null) {
                        throw AbstractC44810L6p.A0w("Key size is not set");
                    }
                    if (c53534QMz == null) {
                        throw AbstractC44810L6p.A0w("Variant is not set");
                    }
                    int iIntValue = numValueOf9.intValue();
                    PPD ppd = new PPD();
                    ppd.A00 = iIntValue;
                    ppd.A01 = c53534QMz;
                    pp6 = ppd;
                    break;
                } catch (Pd2 e9) {
                    throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e9);
                }
                break;
            case 9:
                C51968PQd c51968PQd10 = ((C54618REa) interfaceC55751Rnv).A00;
                String str11 = c51968PQd10.typeUrl_;
                if (!str11.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ", str11);
                }
                try {
                    PQL pql = (PQL) PPK.A01(c51968PQd10.value_, C53853QhN.A00(), PQL.DEFAULT_INSTANCE);
                    int i10 = pql.keySize_;
                    if (i10 != 16 && i10 != 32) {
                        throw AbstractC50864Ofz.A1B("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", AnonymousClass001.A1Z(i10 * 8));
                    }
                    Integer numValueOf10 = Integer.valueOf(i10);
                    PQ5 pq5 = pql.params_;
                    if (pq5 == null) {
                        pq5 = PQ5.DEFAULT_INSTANCE;
                    }
                    int i11 = pq5.tagSize_;
                    if (i11 < 10 || 16 < i11) {
                        throw AbstractC50864Ofz.A19("Invalid tag size for AesCmacParameters: ", i11);
                    }
                    return QAC.A00(AbstractC53848QhF.A00(c51968PQd10.A0H()), numValueOf10, Integer.valueOf(i11));
                } catch (Pd2 e10) {
                    throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
                }
            case 10:
                C51968PQd c51968PQd11 = ((C54618REa) interfaceC55751Rnv).A00;
                String str12 = c51968PQd11.typeUrl_;
                if (!str12.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw AbstractC10760Rg.A04("Wrong type URL in call to HmacProtoSerialization.parseParameters: ", str12);
                }
                try {
                    PQY pqy5 = (PQY) PPK.A01(c51968PQd11.value_, C53853QhN.A00(), PQY.DEFAULT_INSTANCE);
                    int i12 = pqy5.version_;
                    if (i12 != 0) {
                        throw AbstractC50864Ofz.A19("Parsing HmacParameters failed: unknown Version ", i12);
                    }
                    Integer numValueOf11 = Integer.valueOf(pqy5.keySize_);
                    C51966PQb c51966PQb3 = pqy5.params_;
                    C51966PQb c51966PQb4 = c51966PQb3;
                    if (c51966PQb3 == null) {
                        c51966PQb3 = C51966PQb.DEFAULT_INSTANCE;
                    }
                    Integer numValueOf12 = Integer.valueOf(c51966PQb3.tagSize_);
                    C52760Psv c52760Psv = QVX.A00;
                    if (c51966PQb4 == null) {
                        c51966PQb4 = C51966PQb.DEFAULT_INSTANCE;
                    }
                    return QAE.A00((QN3) c52760Psv.A00(c51966PQb4.A0H()), (QN1) QVX.A01.A00(c51968PQd11.A0H()), numValueOf11, numValueOf12);
                } catch (Pd2 e11) {
                    throw new GeneralSecurityException("Parsing HmacParameters failed: ", e11);
                }
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp6;
    }

    public InterfaceC55751Rnv A06(PlJ plJ) throws GeneralSecurityException {
        PPP pppA00;
        PjI pjI;
        PjK pjKA02;
        Integer num;
        String str;
        C53486QJp c53486QJp = (C53486QJp) this.A00.get();
        Class<?> cls = plJ.getClass();
        C52854PuZ c52854PuZ = new C52854PuZ();
        c52854PuZ.A00 = cls;
        c52854PuZ.A01 = C54619REb.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = c53486QJp.A01;
        if (!map.containsKey(c52854PuZ)) {
            throw AbstractC50865Og0.A13(c52854PuZ, "No Key serializer for ", AnonymousClass001.A0k());
        }
        switch (((REU) ((C53451QHx) map.get(c52854PuZ)).A01).f3191$t) {
            case 0:
                PP0 pp0 = (PP0) plJ;
                PQQ pqq = PQQ.DEFAULT_INSTANCE;
                Integer num2 = C0RG.A0Y;
                PPJ ppj = (PPJ) pqq.A0G(num2);
                PPJ ppj2 = (PPJ) PQ8.DEFAULT_INSTANCE.A0G(num2);
                PP6 pp6 = pp0.A00;
                String str2 = pp6.A01;
                PQ8 pq8 = (PQ8) PPJ.A00(ppj2);
                str2.getClass();
                pq8.keyUri_ = str2;
                PQ8 pq82 = (PQ8) ppj2.A04();
                PQQ pqq2 = (PQQ) PPJ.A00(ppj);
                pq82.getClass();
                pqq2.params_ = pq82;
                pqq2.bitField0_ |= 1;
                pppA00 = A00(ppj);
                pjI = PjI.REMOTE;
                C53525QMq c53525QMq = pp6.A00;
                if (C53525QMq.A02.equals(c53525QMq)) {
                    pjKA02 = PjK.TINK;
                } else {
                    if (!C53525QMq.A01.equals(c53525QMq)) {
                        throw AbstractC50865Og0.A14(c53525QMq, "Unable to serialize variant: ", AnonymousClass001.A0k());
                    }
                    pjKA02 = PjK.RAW;
                }
                num = pp0.A02;
                str = "type.googleapis.com/google.crypto.tink.KmsAeadKey";
                break;
            case 1:
                PP1 pp1 = (PP1) plJ;
                PPJ ppjA0C = AbstractC54628REk.A0C(PQR.DEFAULT_INSTANCE);
                PP9 pp9 = pp1.A00;
                PQS pqsA01 = AbstractC53845QhC.A01(pp9);
                PQR pqr = (PQR) PPJ.A00(ppjA0C);
                pqsA01.getClass();
                pqr.params_ = pqsA01;
                pqr.bitField0_ |= 1;
                pppA00 = A00(ppjA0C);
                pjI = PjI.REMOTE;
                C53526QMr c53526QMr = pp9.A02;
                if (C53526QMr.A02.equals(c53526QMr)) {
                    pjKA02 = PjK.TINK;
                } else {
                    if (!C53526QMr.A01.equals(c53526QMr)) {
                        throw AbstractC50865Og0.A14(c53526QMr, "Unable to serialize variant: ", AnonymousClass001.A0k());
                    }
                    pjKA02 = PjK.RAW;
                }
                num = pp1.A02;
                str = "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
                break;
            case 2:
                C51938POz c51938POz = (C51938POz) plJ;
                PQU pqu = PQU.DEFAULT_INSTANCE;
                Integer num3 = C0RG.A0Y;
                PPJ ppj3 = (PPJ) pqu.A0G(num3);
                PPJ ppj4 = (PPJ) PQV.DEFAULT_INSTANCE.A0G(num3);
                PPJ ppj5 = (PPJ) PQ6.DEFAULT_INSTANCE.A0G(num3);
                PPA ppa = c51938POz.A00;
                ((PQ6) PPJ.A00(ppj5)).ivSize_ = ppa.A02;
                PQ6 pq6 = (PQ6) ppj5.A04();
                PQV pqv = (PQV) PPJ.A00(ppj4);
                pq6.getClass();
                pqv.params_ = pq6;
                pqv.bitField0_ |= 1;
                byte[] bArrA01 = c51938POz.A02.A00.A01();
                ((PQV) PPJ.A00(ppj4)).keyValue_ = RKR.A01(bArrA01, 0, bArrA01.length);
                PQV pqv2 = (PQV) ppj4.A04();
                PQU pqu2 = (PQU) PPJ.A00(ppj3);
                pqv2.getClass();
                pqu2.aesCtrKey_ = pqv2;
                pqu2.bitField0_ |= 1;
                PPJ ppj6 = (PPJ) PQX.DEFAULT_INSTANCE.A0G(num3);
                C51966PQb c51966PQbA01 = AbstractC53967Qk3.A01(ppa);
                PQX pqx = (PQX) PPJ.A00(ppj6);
                c51966PQbA01.getClass();
                pqx.params_ = c51966PQbA01;
                pqx.bitField0_ |= 1;
                byte[] bArrA012 = c51938POz.A03.A00.A01();
                ((PQX) PPJ.A00(ppj6)).keyValue_ = RKR.A01(bArrA012, 0, bArrA012.length);
                PQX pqx2 = (PQX) ppj6.A04();
                PQU pqu3 = (PQU) PPJ.A00(ppj3);
                pqx2.getClass();
                pqu3.hmacKey_ = pqx2;
                pqu3.bitField0_ |= 2;
                pppA00 = A00(ppj3);
                pjI = PjI.SYMMETRIC;
                pjKA02 = AbstractC53967Qk3.A02(ppa.A05);
                num = c51938POz.A04;
                str = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
                break;
            case 3:
                C51935POw c51935POw = (C51935POw) plJ;
                PPJ ppjA0C2 = AbstractC54628REk.A0C(PQW.DEFAULT_INSTANCE);
                PP7 pp7 = c51935POw.A00;
                PQ7 pq7A00 = AbstractC53846QhD.A00(pp7);
                PQW pqw = (PQW) PPJ.A00(ppjA0C2);
                pq7A00.getClass();
                pqw.params_ = pq7A00;
                pqw.bitField0_ |= 1;
                ((PQW) ppjA0C2.A00).keyValue_ = A01(ppjA0C2, c51935POw.A02);
                pppA00 = A00(ppjA0C2);
                pjI = PjI.SYMMETRIC;
                pjKA02 = AbstractC53846QhD.A01(pp7.A03);
                num = c51935POw.A03;
                str = "type.googleapis.com/google.crypto.tink.AesEaxKey";
                break;
            case 4:
                C51936POx c51936POx = (C51936POx) plJ;
                PP8 pp8 = c51936POx.A00;
                AbstractC53847QhE.A01(pp8);
                PPJ ppjA0C3 = AbstractC54628REk.A0C(PQA.DEFAULT_INSTANCE);
                ((PQA) ppjA0C3.A00).keyValue_ = A01(ppjA0C3, c51936POx.A02);
                pppA00 = A00(ppjA0C3);
                pjI = PjI.SYMMETRIC;
                pjKA02 = AbstractC53847QhE.A00(pp8.A03);
                num = c51936POx.A03;
                str = "type.googleapis.com/google.crypto.tink.AesGcmKey";
                break;
            case 5:
                C51937POy c51937POy = (C51937POy) plJ;
                PPJ ppjA0C4 = AbstractC54628REk.A0C(PQC.DEFAULT_INSTANCE);
                ((PQC) ppjA0C4.A00).keyValue_ = A01(ppjA0C4, c51937POy.A02);
                pppA00 = A00(ppjA0C4);
                pjI = PjI.SYMMETRIC;
                pjKA02 = QVS.A00(c51937POy.A00.A01);
                num = c51937POy.A03;
                str = "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
                break;
            case 6:
                PP2 pp2 = (PP2) plJ;
                PPJ ppjA0C5 = AbstractC54628REk.A0C(PQG.DEFAULT_INSTANCE);
                ((PQG) ppjA0C5.A00).keyValue_ = A01(ppjA0C5, pp2.A02);
                pppA00 = A00(ppjA0C5);
                pjI = PjI.SYMMETRIC;
                pjKA02 = QVT.A00(pp2.A00.A00);
                num = pp2.A03;
                str = "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
                break;
            case 7:
                PP3 pp3 = (PP3) plJ;
                PPJ ppjA0C6 = AbstractC54628REk.A0C(PQK.DEFAULT_INSTANCE);
                ((PQK) ppjA0C6.A00).keyValue_ = A01(ppjA0C6, pp3.A02);
                pppA00 = A00(ppjA0C6);
                pjI = PjI.SYMMETRIC;
                pjKA02 = QVU.A00(pp3.A00.A00);
                num = pp3.A03;
                str = "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
                break;
            case 8:
                C51931POs c51931POs = (C51931POs) plJ;
                PPJ ppjA0C7 = AbstractC54628REk.A0C(PQE.DEFAULT_INSTANCE);
                ((PQE) ppjA0C7.A00).keyValue_ = A01(ppjA0C7, c51931POs.A02);
                pppA00 = A00(ppjA0C7);
                pjI = PjI.SYMMETRIC;
                C53534QMz c53534QMz = c51931POs.A00.A01;
                Map map2 = AbstractC53356QDo.A05;
                if (!map2.containsKey(c53534QMz)) {
                    throw AbstractC50865Og0.A14(c53534QMz, "Unable to serialize variant: ", AnonymousClass001.A0k());
                }
                pjKA02 = (PjK) map2.get(c53534QMz);
                num = c51931POs.A03;
                str = "type.googleapis.com/google.crypto.tink.AesSivKey";
                break;
            case 9:
                return ((C51930POr) plJ).A00;
            case 10:
                PPF ppf = (PPF) plJ;
                PQT pqt = PQT.DEFAULT_INSTANCE;
                Integer num4 = C0RG.A0Y;
                PPJ ppj7 = (PPJ) pqt.A0G(num4);
                PPH pph = ppf.A00;
                PPJ ppj8 = (PPJ) PQ5.DEFAULT_INSTANCE.A0G(num4);
                ((PQ5) PPJ.A00(ppj8)).tagSize_ = pph.A01;
                PQ5 pq5 = (PQ5) ppj8.A04();
                PQT pqt2 = (PQT) PPJ.A00(ppj7);
                pq5.getClass();
                pqt2.params_ = pq5;
                pqt2.bitField0_ |= 1;
                ((PQT) ppj7.A00).keyValue_ = A01(ppj7, ppf.A02);
                pppA00 = A00(ppj7);
                pjI = PjI.SYMMETRIC;
                pjKA02 = AbstractC53848QhF.A01(pph.A02);
                num = ppf.A03;
                str = "type.googleapis.com/google.crypto.tink.AesCmacKey";
                break;
            case 11:
                PPG ppg = (PPG) plJ;
                PPJ ppjA0C8 = AbstractC54628REk.A0C(PQX.DEFAULT_INSTANCE);
                PPI ppi = ppg.A00;
                C51966PQb c51966PQbA00 = QVX.A00(ppi);
                PQX pqx3 = (PQX) PPJ.A00(ppjA0C8);
                c51966PQbA00.getClass();
                pqx3.params_ = c51966PQbA00;
                pqx3.bitField0_ |= 1;
                ((PQX) ppjA0C8.A00).keyValue_ = A01(ppjA0C8, ppg.A02);
                pppA00 = A00(ppjA0C8);
                pjI = PjI.SYMMETRIC;
                C52760Psv c52760Psv = QVX.A01;
                QN1 qn1 = ppi.A03;
                Enum r0 = (Enum) c52760Psv.A01.get(qn1);
                if (r0 == null) {
                    throw AbstractC50865Og0.A14(qn1, "Unable to convert object enum: ", AnonymousClass001.A0k());
                }
                pjKA02 = (PjK) r0;
                num = ppg.A03;
                str = "type.googleapis.com/google.crypto.tink.HmacKey";
                break;
            default:
                return null;
        }
        return C54619REb.A00(pjI, pjKA02, pppA00, num, str);
    }

    public InterfaceC55751Rnv A07(AbstractC52736PsU abstractC52736PsU) throws GeneralSecurityException {
        PQ3 pq3;
        PjK pjKA02;
        C53486QJp c53486QJp = (C53486QJp) this.A00.get();
        Class<?> cls = abstractC52736PsU.getClass();
        C52854PuZ c52854PuZ = new C52854PuZ();
        c52854PuZ.A00 = cls;
        c52854PuZ.A01 = C54618REa.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map map = c53486QJp.A03;
        if (!map.containsKey(c52854PuZ)) {
            throw AbstractC50865Og0.A13(c52854PuZ, "No Key Format serializer for ", AnonymousClass001.A0k());
        }
        switch (((REY) ((C53453QHz) map.get(c52854PuZ)).A01).f3195$t) {
            case 0:
                PP6 pp6 = (PP6) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.KmsAeadKey");
                PPJ ppjA0C = AbstractC54628REk.A0C(PQ8.DEFAULT_INSTANCE);
                String str = pp6.A01;
                PQ8 pq8 = (PQ8) PPJ.A00(ppjA0C);
                str.getClass();
                pq8.keyUri_ = str;
                A03(pq3, ppjA0C);
                C53525QMq c53525QMq = pp6.A00;
                if (!C53525QMq.A02.equals(c53525QMq)) {
                    if (!C53525QMq.A01.equals(c53525QMq)) {
                        throw AbstractC50865Og0.A14(c53525QMq, "Unable to serialize variant: ", AnonymousClass001.A0k());
                    }
                    pjKA02 = PjK.RAW;
                    pq3.A07(pjKA02);
                    C51968PQd c51968PQd = (C51968PQd) pq3.A04();
                    QRP qrpA01 = AbstractC53963Qjz.A01(c51968PQd.typeUrl_);
                    C54618REa c54618REa = new C54618REa();
                    c54618REa.A00 = c51968PQd;
                    c54618REa.A01 = qrpA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c54618REa;
                }
                pjKA02 = PjK.TINK;
                pq3.A07(pjKA02);
                C51968PQd c51968PQd2 = (C51968PQd) pq3.A04();
                QRP qrpA012 = AbstractC53963Qjz.A01(c51968PQd2.typeUrl_);
                C54618REa c54618REa2 = new C54618REa();
                c54618REa2.A00 = c51968PQd2;
                c54618REa2.A01 = qrpA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa2;
            case 1:
                PP9 pp9 = (PP9) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
                pq3.A08(AbstractC53845QhC.A01(pp9).A0E());
                C53526QMr c53526QMr = pp9.A02;
                if (!C53526QMr.A02.equals(c53526QMr)) {
                    if (!C53526QMr.A01.equals(c53526QMr)) {
                        throw AbstractC50865Og0.A14(c53526QMr, "Unable to serialize variant: ", AnonymousClass001.A0k());
                    }
                    pjKA02 = PjK.RAW;
                    pq3.A07(pjKA02);
                    C51968PQd c51968PQd22 = (C51968PQd) pq3.A04();
                    QRP qrpA0122 = AbstractC53963Qjz.A01(c51968PQd22.typeUrl_);
                    C54618REa c54618REa22 = new C54618REa();
                    c54618REa22.A00 = c51968PQd22;
                    c54618REa22.A01 = qrpA0122;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c54618REa22;
                }
                pjKA02 = PjK.TINK;
                pq3.A07(pjKA02);
                C51968PQd c51968PQd222 = (C51968PQd) pq3.A04();
                QRP qrpA01222 = AbstractC53963Qjz.A01(c51968PQd222.typeUrl_);
                C54618REa c54618REa222 = new C54618REa();
                c54618REa222.A00 = c51968PQd222;
                c54618REa222.A01 = qrpA01222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa222;
            case 2:
                PPA ppa = (PPA) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
                PQM pqm = PQM.DEFAULT_INSTANCE;
                Integer num = C0RG.A0Y;
                PPJ ppj = (PPJ) pqm.A0G(num);
                PPJ ppj2 = (PPJ) PQN.DEFAULT_INSTANCE.A0G(num);
                PPJ ppj3 = (PPJ) PQ6.DEFAULT_INSTANCE.A0G(num);
                ((PQ6) PPJ.A00(ppj3)).ivSize_ = ppa.A02;
                PQ6 pq6 = (PQ6) ppj3.A04();
                PQN pqn = (PQN) PPJ.A00(ppj2);
                pq6.getClass();
                pqn.params_ = pq6;
                pqn.bitField0_ |= 1;
                ((PQN) PPJ.A00(ppj2)).keySize_ = ppa.A00;
                PQN pqn2 = (PQN) ppj2.A04();
                PQM pqm2 = (PQM) PPJ.A00(ppj);
                pqn2.getClass();
                pqm2.aesCtrKeyFormat_ = pqn2;
                pqm2.bitField0_ |= 1;
                PPJ ppj4 = (PPJ) PQY.DEFAULT_INSTANCE.A0G(num);
                C51966PQb c51966PQbA01 = AbstractC53967Qk3.A01(ppa);
                PQY pqy = (PQY) PPJ.A00(ppj4);
                c51966PQbA01.getClass();
                pqy.params_ = c51966PQbA01;
                pqy.bitField0_ |= 1;
                ((PQY) PPJ.A00(ppj4)).keySize_ = ppa.A01;
                PQY pqy2 = (PQY) ppj4.A04();
                PQM pqm3 = (PQM) PPJ.A00(ppj);
                pqy2.getClass();
                pqm3.hmacKeyFormat_ = pqy2;
                pqm3.bitField0_ |= 2;
                A03(pq3, ppj);
                pjKA02 = AbstractC53967Qk3.A02(ppa.A05);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd2222 = (C51968PQd) pq3.A04();
                QRP qrpA012222 = AbstractC53963Qjz.A01(c51968PQd2222.typeUrl_);
                C54618REa c54618REa2222 = new C54618REa();
                c54618REa2222.A00 = c51968PQd2222;
                c54618REa2222.A01 = qrpA012222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa2222;
            case 3:
                PP7 pp7 = (PP7) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.AesEaxKey");
                PPJ ppjA0C2 = AbstractC54628REk.A0C(PQO.DEFAULT_INSTANCE);
                PQ7 pq7A00 = AbstractC53846QhD.A00(pp7);
                PQO pqo = (PQO) PPJ.A00(ppjA0C2);
                pq7A00.getClass();
                pqo.params_ = pq7A00;
                pqo.bitField0_ |= 1;
                ((PQO) PPJ.A00(ppjA0C2)).keySize_ = pp7.A01;
                A03(pq3, ppjA0C2);
                pjKA02 = AbstractC53846QhD.A01(pp7.A03);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd22222 = (C51968PQd) pq3.A04();
                QRP qrpA0122222 = AbstractC53963Qjz.A01(c51968PQd22222.typeUrl_);
                C54618REa c54618REa22222 = new C54618REa();
                c54618REa22222.A00 = c51968PQd22222;
                c54618REa22222.A01 = qrpA0122222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa22222;
            case 4:
                PP8 pp8 = (PP8) abstractC52736PsU;
                AbstractC53847QhE.A01(pp8);
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.AesGcmKey");
                PPJ ppjA0C3 = AbstractC54628REk.A0C(PQB.DEFAULT_INSTANCE);
                ((PQB) PPJ.A00(ppjA0C3)).keySize_ = pp8.A01;
                A03(pq3, ppjA0C3);
                pjKA02 = AbstractC53847QhE.A00(pp8.A03);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd222222 = (C51968PQd) pq3.A04();
                QRP qrpA01222222 = AbstractC53963Qjz.A01(c51968PQd222222.typeUrl_);
                C54618REa c54618REa222222 = new C54618REa();
                c54618REa222222.A00 = c51968PQd222222;
                c54618REa222222.A01 = qrpA01222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa222222;
            case 5:
                PPB ppb = (PPB) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
                PPJ ppjA0C4 = AbstractC54628REk.A0C(PQD.DEFAULT_INSTANCE);
                ((PQD) PPJ.A00(ppjA0C4)).keySize_ = ppb.A00;
                A03(pq3, ppjA0C4);
                pjKA02 = QVS.A00(ppb.A01);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd2222222 = (C51968PQd) pq3.A04();
                QRP qrpA012222222 = AbstractC53963Qjz.A01(c51968PQd2222222.typeUrl_);
                C54618REa c54618REa2222222 = new C54618REa();
                c54618REa2222222.A00 = c51968PQd2222222;
                c54618REa2222222.A01 = qrpA012222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa2222222;
            case 6:
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
                pq3.A08(PQ4.DEFAULT_INSTANCE.A0E());
                pjKA02 = QVT.A00(((PP4) abstractC52736PsU).A00);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd22222222 = (C51968PQd) pq3.A04();
                QRP qrpA0122222222 = AbstractC53963Qjz.A01(c51968PQd22222222.typeUrl_);
                C54618REa c54618REa22222222 = new C54618REa();
                c54618REa22222222.A00 = c51968PQd22222222;
                c54618REa22222222.A01 = qrpA0122222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa22222222;
            case 7:
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
                pq3.A08(PQ9.DEFAULT_INSTANCE.A0E());
                pjKA02 = QVU.A00(((PP5) abstractC52736PsU).A00);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd222222222 = (C51968PQd) pq3.A04();
                QRP qrpA01222222222 = AbstractC53963Qjz.A01(c51968PQd222222222.typeUrl_);
                C54618REa c54618REa222222222 = new C54618REa();
                c54618REa222222222.A00 = c51968PQd222222222;
                c54618REa222222222.A01 = qrpA01222222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa222222222;
            case 8:
                PPD ppd = (PPD) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.AesSivKey");
                PPJ ppjA0C5 = AbstractC54628REk.A0C(PQF.DEFAULT_INSTANCE);
                ((PQF) PPJ.A00(ppjA0C5)).keySize_ = ppd.A00;
                A03(pq3, ppjA0C5);
                C53534QMz c53534QMz = ppd.A01;
                Map map2 = AbstractC53356QDo.A05;
                if (!map2.containsKey(c53534QMz)) {
                    throw AbstractC50865Og0.A14(c53534QMz, "Unable to serialize variant: ", AnonymousClass001.A0k());
                }
                pjKA02 = (PjK) map2.get(c53534QMz);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd2222222222 = (C51968PQd) pq3.A04();
                QRP qrpA012222222222 = AbstractC53963Qjz.A01(c51968PQd2222222222.typeUrl_);
                C54618REa c54618REa2222222222 = new C54618REa();
                c54618REa2222222222.A00 = c51968PQd2222222222;
                c54618REa2222222222.A01 = qrpA012222222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa2222222222;
            case 9:
                PPH pph = (PPH) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.AesCmacKey");
                PQL pql = PQL.DEFAULT_INSTANCE;
                Integer num2 = C0RG.A0Y;
                PPJ ppj5 = (PPJ) pql.A0G(num2);
                PPJ ppj6 = (PPJ) PQ5.DEFAULT_INSTANCE.A0G(num2);
                ((PQ5) PPJ.A00(ppj6)).tagSize_ = pph.A01;
                PQ5 pq5 = (PQ5) ppj6.A04();
                PQL pql2 = (PQL) PPJ.A00(ppj5);
                pq5.getClass();
                pql2.params_ = pq5;
                pql2.bitField0_ |= 1;
                ((PQL) PPJ.A00(ppj5)).keySize_ = pph.A00;
                A03(pq3, ppj5);
                pjKA02 = AbstractC53848QhF.A01(pph.A02);
                pq3.A07(pjKA02);
                C51968PQd c51968PQd22222222222 = (C51968PQd) pq3.A04();
                QRP qrpA0122222222222 = AbstractC53963Qjz.A01(c51968PQd22222222222.typeUrl_);
                C54618REa c54618REa22222222222 = new C54618REa();
                c54618REa22222222222.A00 = c51968PQd22222222222;
                c54618REa22222222222.A01 = qrpA0122222222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa22222222222;
            case 10:
                PPI ppi = (PPI) abstractC52736PsU;
                pq3 = (PQ3) AbstractC54628REk.A0C(C51968PQd.DEFAULT_INSTANCE);
                pq3.A09("type.googleapis.com/google.crypto.tink.HmacKey");
                PPJ ppjA0C6 = AbstractC54628REk.A0C(PQY.DEFAULT_INSTANCE);
                C51966PQb c51966PQbA00 = QVX.A00(ppi);
                PQY pqy3 = (PQY) PPJ.A00(ppjA0C6);
                c51966PQbA00.getClass();
                pqy3.params_ = c51966PQbA00;
                pqy3.bitField0_ |= 1;
                ((PQY) PPJ.A00(ppjA0C6)).keySize_ = ppi.A00;
                A03(pq3, ppjA0C6);
                C52760Psv c52760Psv = QVX.A01;
                QN1 qn1 = ppi.A03;
                Enum r0 = (Enum) c52760Psv.A01.get(qn1);
                if (r0 == null) {
                    throw AbstractC50865Og0.A14(qn1, "Unable to convert object enum: ", AnonymousClass001.A0k());
                }
                pjKA02 = (PjK) r0;
                pq3.A07(pjKA02);
                C51968PQd c51968PQd222222222222 = (C51968PQd) pq3.A04();
                QRP qrpA01222222222222 = AbstractC53963Qjz.A01(c51968PQd222222222222.typeUrl_);
                C54618REa c54618REa222222222222 = new C54618REa();
                c54618REa222222222222.A00 = c51968PQd222222222222;
                c54618REa222222222222.A01 = qrpA01222222222222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c54618REa222222222222;
            default:
                return null;
        }
    }

    public synchronized void A08(C53450QHw parser) {
        AtomicReference atomicReference = this.A00;
        C53486QJp c53486QJp = (C53486QJp) atomicReference.get();
        HashMap mapA12 = AbstractC50863Ofy.A12(c53486QJp.A01);
        HashMap mapA122 = AbstractC50863Ofy.A12(c53486QJp.A00);
        HashMap mapA123 = AbstractC50863Ofy.A12(c53486QJp.A03);
        HashMap mapA124 = AbstractC50863Ofy.A12(c53486QJp.A02);
        C53591QQf c53591QQf = new C53591QQf(parser.A00, C54619REb.class);
        if (mapA122.containsKey(c53591QQf)) {
            Object obj = mapA122.get(c53591QQf);
            if (!obj.equals(parser) || !parser.equals(obj)) {
                throw AbstractC50865Og0.A14(c53591QQf, "Attempt to register non-equal parser for already existing object of type: ", AnonymousClass001.A0k());
            }
        } else {
            mapA122.put(c53591QQf, parser);
        }
        atomicReference.set(new C53486QJp(mapA122, mapA12, mapA124, mapA123));
    }

    public synchronized void A09(C53451QHx serializer) {
        AtomicReference atomicReference = this.A00;
        C53486QJp c53486QJp = (C53486QJp) atomicReference.get();
        HashMap mapA12 = AbstractC50863Ofy.A12(c53486QJp.A01);
        HashMap mapA122 = AbstractC50863Ofy.A12(c53486QJp.A00);
        HashMap mapA123 = AbstractC50863Ofy.A12(c53486QJp.A03);
        HashMap mapA124 = AbstractC50863Ofy.A12(c53486QJp.A02);
        Class cls = serializer.A00;
        C52854PuZ c52854PuZ = new C52854PuZ();
        c52854PuZ.A00 = cls;
        c52854PuZ.A01 = C54619REb.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (mapA12.containsKey(c52854PuZ)) {
            Object obj = mapA12.get(c52854PuZ);
            if (!obj.equals(serializer) || !serializer.equals(obj)) {
                throw AbstractC50865Og0.A14(c52854PuZ, "Attempt to register non-equal serializer for already existing object of type: ", AnonymousClass001.A0k());
            }
        } else {
            mapA12.put(c52854PuZ, serializer);
        }
        atomicReference.set(new C53486QJp(mapA122, mapA12, mapA124, mapA123));
    }

    public synchronized void A0A(C53452QHy parser) {
        AtomicReference atomicReference = this.A00;
        C53486QJp c53486QJp = (C53486QJp) atomicReference.get();
        HashMap mapA12 = AbstractC50863Ofy.A12(c53486QJp.A01);
        HashMap mapA122 = AbstractC50863Ofy.A12(c53486QJp.A00);
        HashMap mapA123 = AbstractC50863Ofy.A12(c53486QJp.A03);
        HashMap mapA124 = AbstractC50863Ofy.A12(c53486QJp.A02);
        C53591QQf c53591QQf = new C53591QQf(parser.A00, C54618REa.class);
        if (mapA124.containsKey(c53591QQf)) {
            Object obj = mapA124.get(c53591QQf);
            if (!obj.equals(parser) || !parser.equals(obj)) {
                throw AbstractC50865Og0.A14(c53591QQf, "Attempt to register non-equal parser for already existing object of type: ", AnonymousClass001.A0k());
            }
        } else {
            mapA124.put(c53591QQf, parser);
        }
        atomicReference.set(new C53486QJp(mapA122, mapA12, mapA124, mapA123));
    }

    public synchronized void A0B(C53453QHz serializer) {
        AtomicReference atomicReference = this.A00;
        C53486QJp c53486QJp = (C53486QJp) atomicReference.get();
        HashMap mapA12 = AbstractC50863Ofy.A12(c53486QJp.A01);
        HashMap mapA122 = AbstractC50863Ofy.A12(c53486QJp.A00);
        HashMap mapA123 = AbstractC50863Ofy.A12(c53486QJp.A03);
        HashMap mapA124 = AbstractC50863Ofy.A12(c53486QJp.A02);
        Class cls = serializer.A00;
        C52854PuZ c52854PuZ = new C52854PuZ();
        c52854PuZ.A00 = cls;
        c52854PuZ.A01 = C54618REa.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (mapA123.containsKey(c52854PuZ)) {
            Object obj = mapA123.get(c52854PuZ);
            if (!obj.equals(serializer) || !serializer.equals(obj)) {
                throw AbstractC50865Og0.A14(c52854PuZ, "Attempt to register non-equal serializer for already existing object of type: ", AnonymousClass001.A0k());
            }
        } else {
            mapA123.put(c52854PuZ, serializer);
        }
        atomicReference.set(new C53486QJp(mapA122, mapA12, mapA124, mapA123));
    }
}
