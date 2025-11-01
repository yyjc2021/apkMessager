package p000X;

/* loaded from: classes11.dex */
public enum SWQ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTEST("CONTEST"),
    /* JADX INFO: Fake field, exist only in values array */
    DYNAMIC("DYNAMIC"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    POLL("POLL"),
    /* JADX INFO: Fake field, exist only in values array */
    TRIVIA("TRIVIA"),
    /* JADX INFO: Fake field, exist only in values array */
    TRIVIA_LIGHTWEIGHT("TRIVIA_LIGHTWEIGHT");

    public final String serverValue;

    SWQ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
