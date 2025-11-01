package p000X;

/* loaded from: classes11.dex */
public enum SVL {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ABOUT("ABOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    DISCUSSION("DISCUSSION");

    public final String serverValue;

    SVL(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
