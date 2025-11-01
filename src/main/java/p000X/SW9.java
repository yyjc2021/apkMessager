package p000X;

/* loaded from: classes11.dex */
public enum SW9 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FOOTER_TITLE("FOOTER_TITLE"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADER_ICON("HEADER_ICON"),
    /* JADX INFO: Fake field, exist only in values array */
    HEADER_TITLE("HEADER_TITLE");

    public final String serverValue;

    SW9(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
