package p000X;

/* loaded from: classes11.dex */
public enum SWW {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BUTTON("BUTTON"),
    /* JADX INFO: Fake field, exist only in values array */
    CARD("CARD"),
    /* JADX INFO: Fake field, exist only in values array */
    LIST("LIST");

    public final String serverValue;

    SWW(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
