package p000X;

/* renamed from: X.IyS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40003IyS {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CANNOT_JOIN_OR_REQUEST("CANNOT_JOIN_OR_REQUEST"),
    CAN_JOIN("CAN_JOIN"),
    CAN_REQUEST("CAN_REQUEST"),
    MEMBER("MEMBER"),
    REQUESTED("REQUESTED");

    public final String serverValue;

    EnumC40003IyS(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
