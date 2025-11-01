package p000X;

/* loaded from: classes9.dex */
public enum MIF {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BUSINESS("BUSINESS"),
    /* JADX INFO: Fake field, exist only in values array */
    BUSINESS_ASSET_GROUP("BUSINESS_ASSET_GROUP"),
    /* JADX INFO: Fake field, exist only in values array */
    PERSONAL("PERSONAL");

    public final String serverValue;

    MIF(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
