package p000X;

/* loaded from: classes7.dex */
public enum FMO {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    QUICKSILVER("QUICKSILVER"),
    /* JADX INFO: Fake field, exist only in values array */
    TWILIGHT("TWILIGHT");

    public final String serverValue;

    FMO(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
