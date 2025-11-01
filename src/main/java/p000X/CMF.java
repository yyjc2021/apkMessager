package p000X;

/* loaded from: classes6.dex */
public enum CMF {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BRIEF("BRIEF"),
    /* JADX INFO: Fake field, exist only in values array */
    FULL("FULL"),
    /* JADX INFO: Fake field, exist only in values array */
    OFF("OFF");

    public final String serverValue;

    CMF(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
