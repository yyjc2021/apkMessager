package p000X;

/* loaded from: classes11.dex */
public enum SV4 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADD_PEOPLE("ADD_PEOPLE"),
    /* JADX INFO: Fake field, exist only in values array */
    JOIN_REQUESTS("JOIN_REQUESTS"),
    /* JADX INFO: Fake field, exist only in values array */
    THREAD_VIEW("THREAD_VIEW");

    public final String serverValue;

    SV4(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
