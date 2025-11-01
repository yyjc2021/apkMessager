package p000X;

/* renamed from: X.FMp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32497FMp {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    COMPLETE("COMPLETE"),
    FETCHING("FETCHING"),
    /* JADX INFO: Fake field, exist only in values array */
    INELIGIBLE("INELIGIBLE"),
    SNIPPET_ERROR("SNIPPET_ERROR"),
    SUGGESTED_PROMPT_ERROR("SUGGESTED_PROMPT_ERROR");

    public final String serverValue;

    EnumC32497FMp(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
