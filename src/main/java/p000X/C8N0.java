package p000X;

/* renamed from: X.8N0, reason: invalid class name */
/* loaded from: classes5.dex */
public enum C8N0 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CONTACT("CONTACT"),
    NON_CONTACT("NON_CONTACT"),
    SOFT_CONTACT("SOFT_CONTACT");

    public final String serverValue;

    C8N0(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
