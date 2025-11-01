package p000X;

/* renamed from: X.FMh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32489FMh {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    FULLY_BLOCKED("FULLY_BLOCKED"),
    MESSAGE_BLOCKED("MESSAGE_BLOCKED"),
    UNBLOCKED("UNBLOCKED");

    public final String serverValue;

    EnumC32489FMh(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
