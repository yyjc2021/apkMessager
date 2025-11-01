package p000X;

/* renamed from: X.9Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public enum EnumC198299Yk {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    PAYMENT("PAYMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    REQUEST("REQUEST");

    public final String serverValue;

    EnumC198299Yk(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
