package p000X;

/* loaded from: classes6.dex */
public enum CMO {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    NORMALIZED("NORMALIZED"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_NORMALIZED("NOT_NORMALIZED");

    public final String serverValue;

    CMO(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
