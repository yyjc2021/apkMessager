package p000X;

import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* renamed from: X.QhC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53845QhC {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(1), PP9.class);
        A02 = REX.A00(qrpA01, 1);
        A01 = new C53451QHx(new REU(1), PP1.class);
        A00 = RET.A00(qrpA01, 1);
    }

    public static PP9 A00(PQS format, PjK outputPrefixType) throws GeneralSecurityException {
        QN4 qn4;
        C53526QMr c53526QMr;
        C51968PQd c51968PQd = C51968PQd.DEFAULT_INSTANCE;
        PQ3 pq3 = (PQ3) AbstractC54628REk.A0C(c51968PQd);
        C51968PQd c51968PQd2 = format.dekTemplate_;
        if (c51968PQd2 == null) {
            c51968PQd2 = c51968PQd;
        }
        pq3.A09(c51968PQd2.typeUrl_);
        C51968PQd c51968PQd3 = format.dekTemplate_;
        if (c51968PQd3 == null) {
            c51968PQd3 = c51968PQd;
        }
        pq3.A08(c51968PQd3.value_);
        pq3.A07(PjK.RAW);
        AbstractC52736PsU abstractC52736PsUA00 = QA1.A00(pq3.A04().A0F());
        if (abstractC52736PsUA00 instanceof PP8) {
            qn4 = QN4.A03;
        } else if (abstractC52736PsUA00 instanceof PP4) {
            qn4 = QN4.A05;
        } else if (abstractC52736PsUA00 instanceof PP5) {
            qn4 = QN4.A06;
        } else if (abstractC52736PsUA00 instanceof PPA) {
            qn4 = QN4.A01;
        } else if (abstractC52736PsUA00 instanceof PP7) {
            qn4 = QN4.A02;
        } else {
            if (!(abstractC52736PsUA00 instanceof PPB)) {
                throw AbstractC50865Og0.A14(abstractC52736PsUA00, "Unsupported DEK parameters when parsing ", AnonymousClass001.A0k());
            }
            qn4 = QN4.A04;
        }
        int iOrdinal = outputPrefixType.ordinal();
        if (iOrdinal == 1) {
            c53526QMr = C53526QMr.A02;
        } else {
            if (iOrdinal != 3) {
                throw AbstractC50865Og0.A12(outputPrefixType);
            }
            c53526QMr = C53526QMr.A01;
        }
        String str = format.kekUri_;
        PPC ppc = (PPC) abstractC52736PsUA00;
        if (str == null) {
            throw AbstractC44810L6p.A0w("kekUri must be set");
        }
        if (ppc == null) {
            throw AbstractC44810L6p.A0w("dekParametersForNewKeys must be set");
        }
        if (ppc.A01()) {
            throw AbstractC44810L6p.A0w("dekParametersForNewKeys must not have ID Requirements");
        }
        if ((!qn4.equals(QN4.A03) || !(ppc instanceof PP8)) && ((!qn4.equals(QN4.A05) || !(ppc instanceof PP4)) && ((!qn4.equals(QN4.A06) || !(ppc instanceof PP5)) && ((!qn4.equals(QN4.A01) || !(ppc instanceof PPA)) && ((!qn4.equals(QN4.A02) || !(ppc instanceof PP7)) && (!qn4.equals(QN4.A04) || !(ppc instanceof PPB))))))) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Cannot use parsing strategy ");
            AnonymousClass001.A1H(sbA0k, qn4);
            throw AbstractC44810L6p.A0w(AbstractC50865Og0.A0u(ppc, " when new keys are picked according to ", sbA0k));
        }
        PP9 pp9 = new PP9();
        pp9.A02 = c53526QMr;
        pp9.A03 = str;
        pp9.A01 = qn4;
        pp9.A00 = ppc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pp9;
    }

    public static PQS A01(PP9 parameters) {
        try {
            C51968PQd c51968PQd = (C51968PQd) PPK.A04(C53853QhN.A00(), C51968PQd.DEFAULT_INSTANCE, ((C54618REa) C54042Qmq.A01.A07(parameters.A00)).A00.A0F());
            PPJ ppjA0C = AbstractC54628REk.A0C(PQS.DEFAULT_INSTANCE);
            String str = parameters.A03;
            PQS pqs = (PQS) PPJ.A00(ppjA0C);
            str.getClass();
            pqs.kekUri_ = str;
            PQS pqs2 = (PQS) PPJ.A00(ppjA0C);
            c51968PQd.getClass();
            pqs2.dekTemplate_ = c51968PQd;
            pqs2.bitField0_ |= 1;
            return (PQS) ppjA0C.A04();
        } catch (Pd2 e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }
}
