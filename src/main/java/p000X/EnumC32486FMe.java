package p000X;

/* renamed from: X.FMe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32486FMe {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CLOSED("CLOSED"),
    OPEN("OPEN"),
    SECRET("SECRET");

    public final String serverValue;

    EnumC32486FMe(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
