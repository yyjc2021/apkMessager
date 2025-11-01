package p000X;

/* loaded from: classes10.dex */
public enum PhD {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    RESTAURANT("RESTAURANT"),
    MOVIE("MOVIE"),
    TV_SHOWS("TV_SHOWS"),
    CELEBRITY("CELEBRITY"),
    /* JADX INFO: Fake field, exist only in values array */
    SPORTS_TEAM("SPORTS_TEAM");

    public final String serverValue;

    PhD(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
