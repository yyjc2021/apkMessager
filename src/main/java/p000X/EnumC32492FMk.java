package p000X;

/* renamed from: X.FMk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32492FMk {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    STARTED("STARTED"),
    ENDED("ENDED"),
    ACTIVE("ACTIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED("EXPIRED");

    public final String serverValue;

    EnumC32492FMk(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
