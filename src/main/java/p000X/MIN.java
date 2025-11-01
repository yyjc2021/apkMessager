package p000X;

/* loaded from: classes9.dex */
public enum MIN {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDS_OF_TAGGEES("FRIENDS_OF_TAGGEES"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDS_TAGGED("FRIENDS_TAGGED"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    TAGGEES("TAGGEES");

    public final String serverValue;

    MIN(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
