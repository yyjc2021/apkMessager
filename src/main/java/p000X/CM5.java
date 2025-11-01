package p000X;

/* loaded from: classes6.dex */
public enum CM5 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    UNVERIFIED("UNVERIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    VERIFIED("VERIFIED");

    public final String serverValue;

    CM5(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
