package p000X;

/* loaded from: classes7.dex */
public enum FLq {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    MUTE("MUTE"),
    /* JADX INFO: Fake field, exist only in values array */
    UNMUTE("UNMUTE");

    public final String serverValue;

    FLq(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
