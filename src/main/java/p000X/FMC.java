package p000X;

/* loaded from: classes7.dex */
public enum FMC {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DEPRECATED("DEPRECATED"),
    /* JADX INFO: Fake field, exist only in values array */
    EXCLAMATION_MARK_WARNING("EXCLAMATION_MARK_WARNING");

    public final String serverValue;

    FMC(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
