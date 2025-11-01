package p000X;

/* renamed from: X.Ixx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39976Ixx {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSENGER("MESSENGER"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    SMS("SMS");

    public final String serverValue;

    EnumC39976Ixx(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
