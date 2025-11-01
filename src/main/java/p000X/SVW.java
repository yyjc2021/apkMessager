package p000X;

/* loaded from: classes11.dex */
public enum SVW {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTENT_MODERATION("CONTENT_MODERATION"),
    /* JADX INFO: Fake field, exist only in values array */
    VIOLATION("VIOLATION");

    public final String serverValue;

    SVW(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
