package p000X;

/* loaded from: classes10.dex */
public abstract class QVS {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(5), PPB.class);
        A02 = REX.A00(qrpA01, 5);
        A01 = new C53451QHx(new REU(5), C51937POy.class);
        A00 = RET.A00(qrpA01, 5);
    }

    public static PjK A00(C53531QMw variant) {
        if (C53531QMw.A03.equals(variant)) {
            return PjK.TINK;
        }
        if (C53531QMw.A01.equals(variant)) {
            return PjK.CRUNCHY;
        }
        if (C53531QMw.A02.equals(variant)) {
            return PjK.RAW;
        }
        throw AbstractC50865Og0.A14(variant, "Unable to serialize variant: ", AnonymousClass001.A0k());
    }
}
