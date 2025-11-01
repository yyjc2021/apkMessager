package p000X;

/* loaded from: classes9.dex */
public enum MJ2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    NOT_MONETIZABLE("NOT_MONETIZABLE"),
    REVSHARE("REVSHARE"),
    ROYALTY_FREE("ROYALTY_FREE");

    public final String serverValue;

    MJ2(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
