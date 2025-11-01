package p000X;

/* loaded from: classes6.dex */
public enum CMK {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BIRTHDAY("BIRTHDAY"),
    /* JADX INFO: Fake field, exist only in values array */
    GROUPED_FRIENDS_SUMMARY("GROUPED_FRIENDS_SUMMARY"),
    /* JADX INFO: Fake field, exist only in values array */
    POST("POST"),
    /* JADX INFO: Fake field, exist only in values array */
    SUMMARY("SUMMARY"),
    /* JADX INFO: Fake field, exist only in values array */
    TRENDING("TRENDING");

    public final String serverValue;

    CMK(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
