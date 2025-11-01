package p000X;

/* loaded from: classes10.dex */
public enum PhF {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    RESTAURANT("RESTAURANT"),
    MOVIE("MOVIE"),
    TV_SHOWS("TV_SHOWS"),
    CELEBRITY("CELEBRITY"),
    SPORTS_TEAM("SPORTS_TEAM"),
    /* JADX INFO: Fake field, exist only in values array */
    INFO_TERM("INFO_TERM");

    public final String serverValue;

    PhF(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
