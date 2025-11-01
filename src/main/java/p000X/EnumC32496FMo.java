package p000X;

/* renamed from: X.FMo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32496FMo {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    INFO("INFO"),
    PHOTO("PHOTO"),
    PRIVACY("PRIVACY"),
    PRODUCT("PRODUCT");

    public final String serverValue;

    EnumC32496FMo(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
