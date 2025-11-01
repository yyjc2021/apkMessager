package p000X;

@Deprecated
/* renamed from: X.PQa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51965PQa extends PPK implements InterfaceC55582Rkp {
    public static final int CATALOGUE_NAME_FIELD_NUMBER = 5;
    public static final C51965PQa DEFAULT_INSTANCE;
    public static final int KEY_MANAGER_VERSION_FIELD_NUMBER = 3;
    public static final int NEW_KEY_ALLOWED_FIELD_NUMBER = 4;
    public static volatile InterfaceC55583Rkq PARSER = null;
    public static final int PRIMITIVE_NAME_FIELD_NUMBER = 1;
    public static final int TYPE_URL_FIELD_NUMBER = 2;
    public int keyManagerVersion_;
    public boolean newKeyAllowed_;
    public String primitiveName_ = "";
    public String typeUrl_ = "";
    public String catalogueName_ = "";

    static {
        C51965PQa c51965PQa = new C51965PQa();
        DEFAULT_INSTANCE = c51965PQa;
        PPK.A08(c51965PQa, C51965PQa.class);
    }
}
