package p000X;

/* loaded from: classes7.dex */
public enum FM6 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_BUT_HIDE_RESULTS("ALLOW_BUT_HIDE_RESULTS"),
    /* JADX INFO: Fake field, exist only in values array */
    BLOCK_RESULTS("BLOCK_RESULTS"),
    /* JADX INFO: Fake field, exist only in values array */
    BLOCK_TYPEAHEAD_ONLY("BLOCK_TYPEAHEAD_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    BODYLESS_FOOTER_MESSAGE("BODYLESS_FOOTER_MESSAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    SHOW_RESULTS("SHOW_RESULTS"),
    /* JADX INFO: Fake field, exist only in values array */
    UNDO_LATEST_SEARCH("UNDO_LATEST_SEARCH");

    public final String serverValue;

    FM6(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
