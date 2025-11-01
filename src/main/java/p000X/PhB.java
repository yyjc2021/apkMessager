package p000X;

/* loaded from: classes10.dex */
public enum PhB {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    DEFAULT("DEFAULT"),
    DISABLED("DISABLED"),
    ENABLED("ENABLED");

    public final String serverValue;

    PhB(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
