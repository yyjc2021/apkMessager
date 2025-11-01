package p000X;

/* loaded from: classes10.dex */
public enum Ph6 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CANNOT_POST("CANNOT_POST"),
    CAN_POST_AFTER_APPROVAL("CAN_POST_AFTER_APPROVAL"),
    CAN_POST_WITHOUT_APPROVAL("CAN_POST_WITHOUT_APPROVAL");

    public final String serverValue;

    Ph6(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
