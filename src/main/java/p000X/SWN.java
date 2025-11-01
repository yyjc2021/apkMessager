package p000X;

/* loaded from: classes11.dex */
public enum SWN {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ALL("ALL"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGHLIGHT("HIGHLIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    OFF("OFF");

    public final String serverValue;

    SWN(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
