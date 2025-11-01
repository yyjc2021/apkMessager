package p000X;

/* renamed from: X.5UZ, reason: invalid class name */
/* loaded from: classes4.dex */
public enum C5UZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CONTACT_AUTOFILL("CONTACT_AUTOFILL"),
    PAYMENT_AUTOFILL("PAYMENT_AUTOFILL");

    public final String serverValue;

    C5UZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
