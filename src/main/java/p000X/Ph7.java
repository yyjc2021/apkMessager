package p000X;

/* loaded from: classes10.dex */
public enum Ph7 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    APPROVALS("APPROVALS"),
    OPEN("OPEN");

    public final String serverValue;

    Ph7(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
