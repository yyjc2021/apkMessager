package p000X;

/* renamed from: X.4l6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC99674l6 {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    DISABLE("DISABLE"),
    INCREASE("INCREASE"),
    RESET("RESET"),
    /* JADX INFO: Fake field, exist only in values array */
    RESET_AND_GRANT("RESET_AND_GRANT"),
    SYNC("SYNC");

    public final String serverValue;

    EnumC99674l6(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
