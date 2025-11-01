package p000X;

/* loaded from: classes11.dex */
public enum SVU {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADD_ANNOUNCEMENT_EXPIRATION("ADD_ANNOUNCEMENT_EXPIRATION"),
    /* JADX INFO: Fake field, exist only in values array */
    CHANGE_ANNOUNCEMENT_EXPIRATION("CHANGE_ANNOUNCEMENT_EXPIRATION"),
    /* JADX INFO: Fake field, exist only in values array */
    MARK_AS_ANNOUNCEMENT("MARK_AS_ANNOUNCEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    PIN_ANNOUNCEMENT("PIN_ANNOUNCEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    UNMARK_AS_ANNOUNCEMENT("UNMARK_AS_ANNOUNCEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    UNPIN_ANNOUNCEMENT("UNPIN_ANNOUNCEMENT");

    public final String serverValue;

    SVU(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
