package p000X;

/* renamed from: X.FMd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32485FMd {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    FAILED("FAILED"),
    PENDING("PENDING"),
    PUBLISHED("PUBLISHED");

    public final String serverValue;

    EnumC32485FMd(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
