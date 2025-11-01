package p000X;

/* loaded from: classes6.dex */
public enum CMY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    OPTED_IN("OPTED_IN"),
    /* JADX INFO: Fake field, exist only in values array */
    OPTED_OUT("OPTED_OUT");

    public final String serverValue;

    CMY(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
