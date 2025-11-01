package p000X;

/* loaded from: classes10.dex */
public enum PgD {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHT("HIGHLIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    PLAIN("PLAIN");

    public final String serverValue;

    PgD(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
