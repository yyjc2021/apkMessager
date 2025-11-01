package p000X;

/* loaded from: classes10.dex */
public enum Ph1 {
    /* JADX INFO: Fake field, exist only in values array */
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    GRANT("GRANT"),
    RESET_AND_GRANT("RESET_AND_GRANT"),
    /* JADX INFO: Fake field, exist only in values array */
    REVOKE("REVOKE");

    public final String serverValue;

    Ph1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
