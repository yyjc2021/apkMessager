package p000X;

/* loaded from: classes7.dex */
public enum FMQ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    GEO_BLOCKED("GEO_BLOCKED"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSENGER_KID_PARENT_UNSENT("MESSENGER_KID_PARENT_UNSENT"),
    /* JADX INFO: Fake field, exist only in values array */
    RESTORED("RESTORED"),
    TAKEN_DOWN("TAKEN_DOWN");

    public final String serverValue;

    FMQ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
