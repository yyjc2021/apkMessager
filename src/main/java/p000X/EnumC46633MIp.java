package p000X;

/* renamed from: X.MIp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46633MIp {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CANNOT_SUBSCRIBE("CANNOT_SUBSCRIBE"),
    /* JADX INFO: Fake field, exist only in values array */
    CAN_SUBSCRIBE("CAN_SUBSCRIBE"),
    IS_SUBSCRIBED("IS_SUBSCRIBED");

    public final String serverValue;

    EnumC46633MIp(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
