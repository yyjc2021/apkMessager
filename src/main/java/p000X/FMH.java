package p000X;

/* loaded from: classes7.dex */
public enum FMH {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AUTO_RENEW_SUBSCRIPTION("AUTO_RENEW_SUBSCRIPTION"),
    /* JADX INFO: Fake field, exist only in values array */
    CONSUMABLE("CONSUMABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    NON_CONSUMABLE("NON_CONSUMABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    NON_RENEW_SUBSCRIPTION("NON_RENEW_SUBSCRIPTION");

    public final String serverValue;

    FMH(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
