package p000X;

/* loaded from: classes10.dex */
public abstract class QVU {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(7), PP5.class);
        A02 = REX.A00(qrpA01, 7);
        A01 = new C53451QHx(new REU(7), PP3.class);
        A00 = RET.A00(qrpA01, 7);
    }

    public static PjK A00(C53533QMy variant) {
        if (C53533QMy.A03.equals(variant)) {
            return PjK.TINK;
        }
        if (C53533QMy.A01.equals(variant)) {
            return PjK.CRUNCHY;
        }
        if (C53533QMy.A02.equals(variant)) {
            return PjK.RAW;
        }
        throw AbstractC50865Og0.A14(variant, "Unable to serialize variant: ", AnonymousClass001.A0k());
    }
}
