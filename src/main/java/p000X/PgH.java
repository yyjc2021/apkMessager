package p000X;

/* loaded from: classes10.dex */
public enum PgH {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DONT_PREFETCH("DONT_PREFETCH"),
    /* JADX INFO: Fake field, exist only in values array */
    MUST_PREFETCH("MUST_PREFETCH"),
    /* JADX INFO: Fake field, exist only in values array */
    SHOULD_PREFETCH("SHOULD_PREFETCH");

    public final String serverValue;

    PgH(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
