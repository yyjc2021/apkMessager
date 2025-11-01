package p000X;

/* loaded from: classes10.dex */
public enum PgY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CURATED("CURATED"),
    /* JADX INFO: Fake field, exist only in values array */
    RATING("RATING"),
    /* JADX INFO: Fake field, exist only in values array */
    SPOTLIGHT("SPOTLIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    USER("USER");

    public final String serverValue;

    PgY(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
