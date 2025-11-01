package p000X;

/* renamed from: X.PQc */
/* loaded from: classes10.dex */
public final class C51967PQc extends PPK implements InterfaceC55582Rkp {
    public static final C51967PQc DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    public static volatile InterfaceC55583Rkq PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    public int keyMaterialType_;
    public String typeUrl_ = "";
    public RKR value_ = RKR.A00;

    static {
        C51967PQc c51967PQc = new C51967PQc();
        DEFAULT_INSTANCE = c51967PQc;
        PPK.A08(c51967PQc, C51967PQc.class);
    }

    public PjI A0H() {
        int i = this.keyMaterialType_;
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? PjI.UNRECOGNIZED : PjI.REMOTE : PjI.ASYMMETRIC_PUBLIC : PjI.ASYMMETRIC_PRIVATE : PjI.SYMMETRIC : PjI.UNKNOWN_KEYMATERIAL;
    }
}
