package p000X;

/* loaded from: classes9.dex */
public enum MIG {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLED("DISABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    ENABLED("ENABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SET("NOT_SET");

    public final String serverValue;

    MIG(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
