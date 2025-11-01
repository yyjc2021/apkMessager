package p000X;

/* loaded from: classes10.dex */
public enum PgS {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    SCRUBBER("SCRUBBER"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO("VIDEO");

    public final String serverValue;

    PgS(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
