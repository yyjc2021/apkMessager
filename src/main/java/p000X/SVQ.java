package p000X;

/* loaded from: classes11.dex */
public enum SVQ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN("ADMIN"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_BOT_ACTOR("ADMIN_BOT_ACTOR"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPERT("EXPERT"),
    /* JADX INFO: Fake field, exist only in values array */
    MODERATOR("MODERATOR"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE");

    public final String serverValue;

    SVQ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
