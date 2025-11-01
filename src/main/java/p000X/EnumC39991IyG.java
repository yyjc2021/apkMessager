package p000X;

/* renamed from: X.IyG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39991IyG {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    FETCHING("FETCHING"),
    FETCHED("FETCHED"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("FAILED");

    public final String serverValue;

    EnumC39991IyG(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
