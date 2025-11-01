package p000X;

/* renamed from: X.FMf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32487FMf {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    DAILY("DAILY"),
    MONTHLY("MONTHLY"),
    WEEKLY("WEEKLY");

    public final String serverValue;

    EnumC32487FMf(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
