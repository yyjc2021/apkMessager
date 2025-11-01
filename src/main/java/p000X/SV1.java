package p000X;

/* loaded from: classes11.dex */
public enum SV1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DEVICE_BASED("DEVICE_BASED"),
    /* JADX INFO: Fake field, exist only in values array */
    TIME_BASED("TIME_BASED");

    public final String serverValue;

    SV1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
