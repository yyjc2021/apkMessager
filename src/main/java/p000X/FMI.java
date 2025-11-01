package p000X;

/* loaded from: classes7.dex */
public enum FMI {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN_FULL_VIEW("OPEN_FULL_VIEW");

    public final String serverValue;

    FMI(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
