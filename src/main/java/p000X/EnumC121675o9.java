package p000X;

/* renamed from: X.5o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC121675o9 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    ARE_FRIENDS("ARE_FRIENDS"),
    CANNOT_REQUEST("CANNOT_REQUEST"),
    CAN_REQUEST("CAN_REQUEST"),
    INCOMING_REQUEST("INCOMING_REQUEST"),
    OUTGOING_REQUEST("OUTGOING_REQUEST");

    public final String serverValue;

    EnumC121675o9(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
