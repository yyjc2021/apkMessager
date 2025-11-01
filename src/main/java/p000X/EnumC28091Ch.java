package p000X;

/* renamed from: X.1Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC28091Ch {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    FOREIGN("FOREIGN"),
    LIMITED("LIMITED"),
    NOT_FOREIGN("NOT_FOREIGN");

    public final String serverValue;

    EnumC28091Ch(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
