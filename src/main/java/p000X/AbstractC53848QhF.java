package p000X;

import java.security.GeneralSecurityException;

/* renamed from: X.QhF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53848QhF {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.AesCmacKey");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(9), PPH.class);
        A02 = REX.A00(qrpA01, 9);
        A01 = new C53451QHx(new REU(10), PPF.class);
        A00 = RET.A00(qrpA01, 9);
    }

    public static QN0 A00(PjK outputPrefixType) throws GeneralSecurityException {
        int iOrdinal = outputPrefixType.ordinal();
        if (iOrdinal == 1) {
            return QN0.A04;
        }
        if (iOrdinal == 4) {
            return QN0.A01;
        }
        if (iOrdinal == 2) {
            return QN0.A02;
        }
        if (iOrdinal == 3) {
            return QN0.A03;
        }
        throw AbstractC50865Og0.A12(outputPrefixType);
    }

    public static PjK A01(QN0 variant) {
        if (QN0.A04.equals(variant)) {
            return PjK.TINK;
        }
        if (QN0.A01.equals(variant)) {
            return PjK.CRUNCHY;
        }
        if (QN0.A03.equals(variant)) {
            return PjK.RAW;
        }
        if (QN0.A02.equals(variant)) {
            return PjK.LEGACY;
        }
        throw AbstractC50865Og0.A14(variant, "Unable to serialize variant: ", AnonymousClass001.A0k());
    }
}
