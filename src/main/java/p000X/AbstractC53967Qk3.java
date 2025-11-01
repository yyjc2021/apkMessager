package p000X;

/* renamed from: X.Qk3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53967Qk3 {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(2), PPA.class);
        A02 = REX.A00(qrpA01, 2);
        A01 = new C53451QHx(new REU(2), C51938POz.class);
        A00 = RET.A00(qrpA01, 2);
    }

    public static QN2 A00(PjJ hashType) {
        int iOrdinal = hashType.ordinal();
        if (iOrdinal == 1) {
            return QN2.A01;
        }
        if (iOrdinal == 5) {
            return QN2.A02;
        }
        if (iOrdinal == 3) {
            return QN2.A03;
        }
        if (iOrdinal == 2) {
            return QN2.A04;
        }
        if (iOrdinal == 4) {
            return QN2.A05;
        }
        if (hashType != PjJ.UNRECOGNIZED) {
            throw AbstractC50864Ofz.A19("Unable to parse HashType: ", hashType.value);
        }
        throw AbstractC50863Ofy.A0e();
    }

    public static C51966PQb A01(PPA parameters) {
        PjJ pjJ;
        PPJ ppjA0C = AbstractC54628REk.A0C(C51966PQb.DEFAULT_INSTANCE);
        ((C51966PQb) PPJ.A00(ppjA0C)).tagSize_ = parameters.A03;
        QN2 qn2 = parameters.A04;
        if (QN2.A01.equals(qn2)) {
            pjJ = PjJ.SHA1;
        } else if (QN2.A02.equals(qn2)) {
            pjJ = PjJ.SHA224;
        } else if (QN2.A03.equals(qn2)) {
            pjJ = PjJ.SHA256;
        } else if (QN2.A04.equals(qn2)) {
            pjJ = PjJ.SHA384;
        } else {
            if (!QN2.A05.equals(qn2)) {
                throw AbstractC50865Og0.A14(qn2, "Unable to serialize HashType ", AnonymousClass001.A0k());
            }
            pjJ = PjJ.SHA512;
        }
        ((C51966PQb) PPJ.A00(ppjA0C)).hash_ = pjJ.value;
        return (C51966PQb) ppjA0C.A04();
    }

    public static PjK A02(C53528QMt variant) {
        if (C53528QMt.A03.equals(variant)) {
            return PjK.TINK;
        }
        if (C53528QMt.A01.equals(variant)) {
            return PjK.CRUNCHY;
        }
        if (C53528QMt.A02.equals(variant)) {
            return PjK.RAW;
        }
        throw AbstractC50865Og0.A14(variant, "Unable to serialize variant: ", AnonymousClass001.A0k());
    }
}
