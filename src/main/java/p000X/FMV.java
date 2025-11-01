package p000X;

/* loaded from: classes7.dex */
public enum FMV {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DEPRECATED("DEPRECATED"),
    DISMISS("DISMISS");

    public final String serverValue;

    FMV(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
