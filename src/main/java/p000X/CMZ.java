package p000X;

/* loaded from: classes6.dex */
public enum CMZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("FAILED"),
    SUCCESS("SUCCESS");

    public final String serverValue;

    CMZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
