package p000X;

/* loaded from: classes11.dex */
public enum SWI {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    GIF_COMMENT("GIF_COMMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    LIKE_CELEBRATION("LIKE_CELEBRATION"),
    /* JADX INFO: Fake field, exist only in values array */
    REACTION("REACTION"),
    /* JADX INFO: Fake field, exist only in values array */
    SAM("SAM"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_COMMENT("TEXT_COMMENT");

    public final String serverValue;

    SWI(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
