package p000X;

/* renamed from: X.Pgf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52216Pgf {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHTS_ONLY("HIGHLIGHTS_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    RECAP("RECAP"),
    /* JADX INFO: Fake field, exist only in values array */
    REGULAR_FOLLOW("REGULAR_FOLLOW"),
    /* JADX INFO: Fake field, exist only in values array */
    SEE_FIRST("SEE_FIRST"),
    /* JADX INFO: Fake field, exist only in values array */
    SEE_MORE("SEE_MORE"),
    /* JADX INFO: Fake field, exist only in values array */
    SNOOZED("SNOOZED"),
    /* JADX INFO: Fake field, exist only in values array */
    SUBSCRIBE_ALL_LIVE_NOTIFICATIONS("SUBSCRIBE_ALL_LIVE_NOTIFICATIONS"),
    /* JADX INFO: Fake field, exist only in values array */
    SUBSCRIBE_NONE_LIVE_NOTIFICATIONS("SUBSCRIBE_NONE_LIVE_NOTIFICATIONS"),
    /* JADX INFO: Fake field, exist only in values array */
    SUBSCRIBE_SUGGESTED_LIVE_NOTIFICATIONS("SUBSCRIBE_SUGGESTED_LIVE_NOTIFICATIONS"),
    /* JADX INFO: Fake field, exist only in values array */
    UNFOLLOW("UNFOLLOW");

    public final String serverValue;

    EnumC52216Pgf(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
