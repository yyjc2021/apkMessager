package p000X;

/* renamed from: X.6HJ, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C6HJ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    MAGIC_MOD_BACKDROP("MAGIC_MOD_BACKDROP"),
    MAGIC_MOD_RESTYLE("MAGIC_MOD_RESTYLE"),
    IMAGINE("IMAGINE"),
    MEMU("MEMU"),
    HIDDEN_METADATA("HIDDEN_METADATA");

    public final String serverValue;

    C6HJ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
