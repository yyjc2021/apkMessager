package p000X;

/* loaded from: classes11.dex */
public enum SW3 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIDE_COUNTS("HIDE_COUNTS"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    USE_REACTION_SHEET_STRING_ONLY("USE_REACTION_SHEET_STRING_ONLY");

    public final String serverValue;

    SW3(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
