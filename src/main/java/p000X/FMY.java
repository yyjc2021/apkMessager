package p000X;

/* loaded from: classes7.dex */
public enum FMY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    BLOCK("BLOCK"),
    UNBLOCK("UNBLOCK");

    public final String serverValue;

    FMY(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
