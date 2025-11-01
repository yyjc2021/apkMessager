package p000X;

/* renamed from: X.IyV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40006IyV {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CONSENTED("CONSENTED"),
    DEFAULT_NOT_SEEN("DEFAULT_NOT_SEEN"),
    NOT_APPLICABLE("NOT_APPLICABLE"),
    SEEN("SEEN"),
    WITHDRAWN("WITHDRAWN");

    public final String serverValue;

    EnumC40006IyV(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
