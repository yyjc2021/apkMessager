package p000X;

/* loaded from: classes10.dex */
public enum PgZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    COLLAGES("COLLAGES"),
    /* JADX INFO: Fake field, exist only in values array */
    EFFECTS("EFFECTS"),
    /* JADX INFO: Fake field, exist only in values array */
    FILTERS("FILTERS"),
    /* JADX INFO: Fake field, exist only in values array */
    FRAMES("FRAMES"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEOS("VIDEOS");

    public final String serverValue;

    PgZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
