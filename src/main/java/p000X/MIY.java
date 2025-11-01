package p000X;

/* loaded from: classes9.dex */
public enum MIY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_INPUT("INVALID_INPUT"),
    /* JADX INFO: Fake field, exist only in values array */
    OPERATION_NOT_SUPPORTED("OPERATION_NOT_SUPPORTED"),
    /* JADX INFO: Fake field, exist only in values array */
    SERVER_ERROR("SERVER_ERROR");

    public final String serverValue;

    MIY(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
