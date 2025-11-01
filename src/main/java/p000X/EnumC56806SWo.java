package p000X;

/* renamed from: X.SWo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56806SWo {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    PAYPAL("PAYPAL"),
    /* JADX INFO: Fake field, exist only in values array */
    VENMO("VENMO");

    public final String serverValue;

    EnumC56806SWo(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
