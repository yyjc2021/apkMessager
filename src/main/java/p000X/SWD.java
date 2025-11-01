package p000X;

/* loaded from: classes11.dex */
public enum SWD {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    SEEN_AND_READ("SEEN_AND_READ"),
    /* JADX INFO: Fake field, exist only in values array */
    SEEN_BUT_UNREAD("SEEN_BUT_UNREAD"),
    /* JADX INFO: Fake field, exist only in values array */
    UNSEEN_AND_UNREAD("UNSEEN_AND_UNREAD");

    public final String serverValue;

    SWD(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
