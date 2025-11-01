package p000X;

/* loaded from: classes6.dex */
public enum CM3 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CUSTOM_AI("CUSTOM_AI"),
    /* JADX INFO: Fake field, exist only in values array */
    PERSONAL_AI("PERSONAL_AI"),
    /* JADX INFO: Fake field, exist only in values array */
    REMIXED_AI("REMIXED_AI"),
    /* JADX INFO: Fake field, exist only in values array */
    WEB_AI("WEB_AI");

    public final String serverValue;

    CM3(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
