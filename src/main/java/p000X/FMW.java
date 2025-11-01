package p000X;

/* loaded from: classes7.dex */
public enum FMW {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    EXACT("EXACT"),
    FUZZY_EMBEDDING("FUZZY_EMBEDDING");

    public final String serverValue;

    FMW(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
