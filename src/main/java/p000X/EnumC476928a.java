package p000X;

/* renamed from: X.28a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC476928a {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FIXED_NUMBER("FIXED_NUMBER"),
    /* JADX INFO: Fake field, exist only in values array */
    READ_UNREAD_STALENESS_BASED("READ_UNREAD_STALENESS_BASED"),
    STALENESS_BASED("STALENESS_BASED"),
    /* JADX INFO: Fake field, exist only in values array */
    UNREAD_BASED("UNREAD_BASED");

    public final String serverValue;

    EnumC476928a(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
