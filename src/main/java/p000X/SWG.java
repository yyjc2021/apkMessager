package p000X;

/* loaded from: classes11.dex */
public enum SWG {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADD_TAB("ADD_TAB"),
    /* JADX INFO: Fake field, exist only in values array */
    KEEP_STALE("KEEP_STALE");

    public final String serverValue;

    SWG(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
