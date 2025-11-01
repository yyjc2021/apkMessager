package p000X;

/* loaded from: classes10.dex */
public enum Ph2 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    VIDEO("VIDEO"),
    /* JADX INFO: Fake field, exist only in values array */
    AUDIO("AUDIO");

    public final String serverValue;

    Ph2(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
