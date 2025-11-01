package p000X;

/* renamed from: X.PQd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51968PQd extends PPK implements InterfaceC55582Rkp {
    public static final C51968PQd DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    public static volatile InterfaceC55583Rkq PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    public int outputPrefixType_;
    public String typeUrl_ = "";
    public RKR value_ = RKR.A00;

    static {
        C51968PQd c51968PQd = new C51968PQd();
        DEFAULT_INSTANCE = c51968PQd;
        PPK.A08(c51968PQd, C51968PQd.class);
    }

    public PjK A0H() {
        PjK pjKA00 = PjK.A00(this.outputPrefixType_);
        return pjKA00 == null ? PjK.UNRECOGNIZED : pjKA00;
    }
}
