package p000X;

/* renamed from: X.IyF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39990IyF {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    FETCHING("FETCHING"),
    FETCHED("FETCHED"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("FAILED");

    public final String serverValue;

    EnumC39990IyF(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
