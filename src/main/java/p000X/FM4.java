package p000X;

/* loaded from: classes7.dex */
public enum FM4 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    IS_ERROR("IS_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    IS_REFUSAL("IS_REFUSAL"),
    /* JADX INFO: Fake field, exist only in values array */
    IS_SENSITIVE("IS_SENSITIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    NEEDS_MORE_INFO("NEEDS_MORE_INFO");

    public final String serverValue;

    FM4(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
