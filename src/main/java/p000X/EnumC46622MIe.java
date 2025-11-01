package p000X;

/* renamed from: X.MIe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46622MIe {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DIALOG("DIALOG"),
    /* JADX INFO: Fake field, exist only in values array */
    PIN_KEYPAD("PIN_KEYPAD"),
    /* JADX INFO: Fake field, exist only in values array */
    RECOVER_PIN_WITH_PASSWORD("RECOVER_PIN_WITH_PASSWORD"),
    /* JADX INFO: Fake field, exist only in values array */
    VERIFICATION("VERIFICATION");

    public final String serverValue;

    EnumC46622MIe(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
