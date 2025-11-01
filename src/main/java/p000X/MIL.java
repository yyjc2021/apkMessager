package p000X;

/* loaded from: classes9.dex */
public enum MIL {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    OTHER_PEOPLE("OTHER_PEOPLE"),
    /* JADX INFO: Fake field, exist only in values array */
    POTENTIAL_CONNECTIONS("POTENTIAL_CONNECTIONS");

    public final String serverValue;

    MIL(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
