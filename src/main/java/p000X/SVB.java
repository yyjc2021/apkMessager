package p000X;

/* loaded from: classes11.dex */
public enum SVB {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HIDDEN("HIDDEN"),
    /* JADX INFO: Fake field, exist only in values array */
    NECK_PAGER("NECK_PAGER"),
    /* JADX INFO: Fake field, exist only in values array */
    TAIL_FACEPILE("TAIL_FACEPILE"),
    /* JADX INFO: Fake field, exist only in values array */
    TAIL_PAGER("TAIL_PAGER");

    public final String serverValue;

    SVB(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
