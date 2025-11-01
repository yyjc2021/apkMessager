package p000X;

/* renamed from: X.PQe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51969PQe extends PPK implements InterfaceC55582Rkp {
    public static final C51969PQe DEFAULT_INSTANCE;
    public static final int KEY_DATA_FIELD_NUMBER = 1;
    public static final int KEY_ID_FIELD_NUMBER = 3;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
    public static volatile InterfaceC55583Rkq PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 2;
    public int bitField0_;
    public C51967PQc keyData_;
    public int keyId_;
    public int outputPrefixType_;
    public int status_;

    static {
        C51969PQe c51969PQe = new C51969PQe();
        DEFAULT_INSTANCE = c51969PQe;
        PPK.A08(c51969PQe, C51969PQe.class);
    }

    public PjH A0H() {
        int i = this.status_;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? PjH.UNRECOGNIZED : PjH.DESTROYED : PjH.DISABLED : PjH.ENABLED : PjH.UNKNOWN_STATUS;
    }
}
