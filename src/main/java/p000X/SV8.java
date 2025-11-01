package p000X;

/* loaded from: classes11.dex */
public enum SV8 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    COMMUNITY_REPUTATION("COMMUNITY_REPUTATION"),
    /* JADX INFO: Fake field, exist only in values array */
    COMMUNITY_REPUTATION_INLINE_VOTING("COMMUNITY_REPUTATION_INLINE_VOTING"),
    /* JADX INFO: Fake field, exist only in values array */
    INSIDE_BLING_BAR("INSIDE_BLING_BAR"),
    /* JADX INFO: Fake field, exist only in values array */
    INSIDE_QA_BLING_BAR("INSIDE_QA_BLING_BAR"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    VERTICAL_ON_THE_SIDE("VERTICAL_ON_THE_SIDE");

    public final String serverValue;

    SV8(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
