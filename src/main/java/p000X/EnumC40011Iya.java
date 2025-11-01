package p000X;

/* renamed from: X.Iya, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40011Iya {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CANCELLED("CANCELLED"),
    CONFIRMED("CONFIRMED"),
    /* JADX INFO: Fake field, exist only in values array */
    DECLINED("DECLINED"),
    /* JADX INFO: Fake field, exist only in values array */
    EXTERNAL_PROVIDER("EXTERNAL_PROVIDER"),
    FULFILLED("FULFILLED"),
    /* JADX INFO: Fake field, exist only in values array */
    INSTANT_BOOKING_PENDING("INSTANT_BOOKING_PENDING"),
    NO_SHOW("NO_SHOW"),
    PENDING("PENDING"),
    REQUESTED("REQUESTED");

    public final String serverValue;

    EnumC40011Iya(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
