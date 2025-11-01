package p000X;

/* renamed from: X.6J2, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C6J2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    LIVE("LIVE"),
    LIVE_STOPPED("LIVE_STOPPED"),
    /* JADX INFO: Fake field, exist only in values array */
    PREVIEW("PREVIEW"),
    /* JADX INFO: Fake field, exist only in values array */
    PRE_LIVE("PRE_LIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    SCHEDULED_CANCELED("SCHEDULED_CANCELED"),
    /* JADX INFO: Fake field, exist only in values array */
    SCHEDULED_EXPIRED("SCHEDULED_EXPIRED"),
    /* JADX INFO: Fake field, exist only in values array */
    SCHEDULED_LIVE("SCHEDULED_LIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    SCHEDULED_PREVIEW("SCHEDULED_PREVIEW"),
    /* JADX INFO: Fake field, exist only in values array */
    SEAL_FAILED("SEAL_FAILED"),
    SEAL_STARTED("SEAL_STARTED"),
    VOD_READY("VOD_READY");

    public final String serverValue;

    C6J2(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
