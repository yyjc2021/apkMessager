package p000X;

/* loaded from: classes11.dex */
public enum SWS {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFICIAL("OFFICIAL"),
    /* JADX INFO: Fake field, exist only in values array */
    UNOFFICIAL("UNOFFICIAL");

    public final String serverValue;

    SWS(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
