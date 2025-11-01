package p000X;

/* renamed from: X.FLv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32477FLv {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON("BUTTON"),
    /* JADX INFO: Fake field, exist only in values array */
    POSTBACK("POSTBACK");

    public final String serverValue;

    EnumC32477FLv(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
