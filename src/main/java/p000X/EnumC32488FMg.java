package p000X;

/* renamed from: X.FMg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32488FMg {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    LOCKED_BY_OWNER("LOCKED_BY_OWNER"),
    LOCKED_BY_OWNER_DISCONNECT("LOCKED_BY_OWNER_DISCONNECT"),
    OPEN("OPEN");

    public final String serverValue;

    EnumC32488FMg(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
