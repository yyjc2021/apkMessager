package p000X;

/* loaded from: classes11.dex */
public enum SVK {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ABOUT("ABOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    COMPOSER("COMPOSER"),
    /* JADX INFO: Fake field, exist only in values array */
    DISCUSSION("DISCUSSION"),
    /* JADX INFO: Fake field, exist only in values array */
    FEED_LIST("FEED_LIST"),
    /* JADX INFO: Fake field, exist only in values array */
    NT_CARD_LIST("NT_CARD_LIST");

    public final String serverValue;

    SVK(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
