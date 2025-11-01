package p000X;

/* renamed from: X.QhE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53847QhE {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.AesGcmKey");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(4), PP8.class);
        A02 = REX.A00(qrpA01, 4);
        A01 = new C53451QHx(new REU(4), C51936POx.class);
        A00 = RET.A00(qrpA01, 4);
    }

    public static PjK A00(C53530QMv variant) {
        if (C53530QMv.A03.equals(variant)) {
            return PjK.TINK;
        }
        if (C53530QMv.A01.equals(variant)) {
            return PjK.CRUNCHY;
        }
        if (C53530QMv.A02.equals(variant)) {
            return PjK.RAW;
        }
        throw AbstractC50865Og0.A14(variant, "Unable to serialize variant: ", AnonymousClass001.A0k());
    }

    public static void A01(PP8 parameters) {
        int i = parameters.A02;
        if (i != 16) {
            throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", AnonymousClass001.A1Z(i));
        }
        int i2 = parameters.A00;
        if (i2 != 12) {
            throw AbstractC50864Ofz.A1A("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", AnonymousClass001.A1Z(i2));
        }
    }
}
