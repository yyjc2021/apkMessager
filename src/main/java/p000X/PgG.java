package p000X;

/* loaded from: classes10.dex */
public enum PgG {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HORIZONTAL("HORIZONTAL"),
    /* JADX INFO: Fake field, exist only in values array */
    VERTICAL("VERTICAL");

    public final String serverValue;

    PgG(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
