package p000X;

/* loaded from: classes7.dex */
public enum FMK {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    MENTION("MENTION"),
    /* JADX INFO: Fake field, exist only in values array */
    RTC_CAPTURE("RTC_CAPTURE"),
    /* JADX INFO: Fake field, exist only in values array */
    SHARE("SHARE"),
    TAG("TAG");

    public final String serverValue;

    FMK(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
