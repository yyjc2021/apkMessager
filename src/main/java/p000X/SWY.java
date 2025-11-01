package p000X;

/* loaded from: classes11.dex */
public enum SWY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ACROSS_SESSIONS_IF_UNSEEN("ACROSS_SESSIONS_IF_UNSEEN"),
    /* JADX INFO: Fake field, exist only in values array */
    CURRENT_SESSION_ONLY("CURRENT_SESSION_ONLY");

    public final String serverValue;

    SWY(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
