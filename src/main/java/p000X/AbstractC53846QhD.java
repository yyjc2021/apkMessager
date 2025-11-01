package p000X;

/* renamed from: X.QhD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53846QhD {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final QRP A04;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.AesEaxKey");
        A04 = qrpA01;
        A03 = new C53453QHz(new REY(3), PP7.class);
        A02 = REX.A00(qrpA01, 3);
        A01 = new C53451QHx(new REU(3), C51935POw.class);
        A00 = RET.A00(qrpA01, 3);
    }

    public static PQ7 A00(PP7 parameters) {
        int i = parameters.A02;
        if (i != 16) {
            throw AbstractC50864Ofz.A1A("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", AnonymousClass001.A1Z(i));
        }
        PPJ ppjA0C = AbstractC54628REk.A0C(PQ7.DEFAULT_INSTANCE);
        ((PQ7) PPJ.A00(ppjA0C)).ivSize_ = parameters.A00;
        return (PQ7) ppjA0C.A04();
    }

    public static PjK A01(C53529QMu variant) {
        if (C53529QMu.A03.equals(variant)) {
            return PjK.TINK;
        }
        if (C53529QMu.A01.equals(variant)) {
            return PjK.CRUNCHY;
        }
        if (C53529QMu.A02.equals(variant)) {
            return PjK.RAW;
        }
        throw AbstractC50865Og0.A14(variant, "Unable to serialize variant: ", AnonymousClass001.A0k());
    }
}
