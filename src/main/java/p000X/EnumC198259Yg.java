package p000X;

/* renamed from: X.9Yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC198259Yg {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    INCLUDE_PATH_COMPONENTS("INCLUDE_PATH_COMPONENTS"),
    /* JADX INFO: Fake field, exist only in values array */
    INCLUDE_QUERY_PARAMS("INCLUDE_QUERY_PARAMS"),
    /* JADX INFO: Fake field, exist only in values array */
    INCLUDE_SUBDOMAINS("INCLUDE_SUBDOMAINS"),
    /* JADX INFO: Fake field, exist only in values array */
    USE_FULL_URL("USE_FULL_URL");

    public final String serverValue;

    EnumC198259Yg(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
