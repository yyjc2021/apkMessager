package p000X;

/* loaded from: classes10.dex */
public enum PgL {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ASSISTANT_TYPEAHEAD("ASSISTANT_TYPEAHEAD"),
    /* JADX INFO: Fake field, exist only in values array */
    DELIGHT("DELIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    EMBED("EMBED"),
    /* JADX INFO: Fake field, exist only in values array */
    EMOJI("EMOJI"),
    /* JADX INFO: Fake field, exist only in values array */
    EMOTICON("EMOTICON"),
    /* JADX INFO: Fake field, exist only in values array */
    HASHTAG("HASHTAG"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHT("HIGHLIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGE("IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    IMPLICIT_LINK("IMPLICIT_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    LINK("LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    MATH("MATH"),
    MENTION("MENTION"),
    /* JADX INFO: Fake field, exist only in values array */
    TEMPLATE_VARIABLE("TEMPLATE_VARIABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    TOKEN("TOKEN"),
    /* JADX INFO: Fake field, exist only in values array */
    UNIDASH("UNIDASH"),
    /* JADX INFO: Fake field, exist only in values array */
    VIDEO("VIDEO"),
    /* JADX INFO: Fake field, exist only in values array */
    WORK_CUSTOM_EMOJI("WORK_CUSTOM_EMOJI");

    public final String serverValue;

    PgL(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
