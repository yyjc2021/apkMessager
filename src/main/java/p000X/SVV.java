package p000X;

/* loaded from: classes11.dex */
public enum SVV {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    POSTS_APPROVED("POSTS_APPROVED"),
    /* JADX INFO: Fake field, exist only in values array */
    POSTS_DECLINED("POSTS_DECLINED"),
    /* JADX INFO: Fake field, exist only in values array */
    RULE_VIOLATIONS("RULE_VIOLATIONS");

    public final String serverValue;

    SVV(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
