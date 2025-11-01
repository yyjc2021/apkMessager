package p000X;

/* renamed from: X.Pgw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public enum EnumC52233Pgw {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CATALOG("CATALOG"),
    /* JADX INFO: Fake field, exist only in values array */
    JOBS_MANAGER("JOBS_MANAGER"),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER("OTHER"),
    /* JADX INFO: Fake field, exist only in values array */
    PAGE_COMPOSER("PAGE_COMPOSER"),
    /* JADX INFO: Fake field, exist only in values array */
    PAGE_POST("PAGE_POST"),
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM("PLATFORM"),
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM_PROVISIONED_API("PLATFORM_PROVISIONED_API"),
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM_PROVISIONED_FEED("PLATFORM_PROVISIONED_FEED"),
    /* JADX INFO: Fake field, exist only in values array */
    SCRAPE("SCRAPE"),
    /* JADX INFO: Fake field, exist only in values array */
    TEST("TEST"),
    USER("USER"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_DEPRECATED_DO_NOT_USE("USER_DEPRECATED_DO_NOT_USE");

    public final String serverValue;

    EnumC52233Pgw(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
