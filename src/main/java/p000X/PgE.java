package p000X;

/* loaded from: classes10.dex */
public enum PgE {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLED("DISABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    ENABLED("ENABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_APPLICABLE("NOT_APPLICABLE");

    public final String serverValue;

    PgE(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
