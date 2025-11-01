package p000X;

/* loaded from: classes6.dex */
public enum CMD {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BR_UK("BR_UK"),
    /* JADX INFO: Fake field, exist only in values array */
    EU("EU"),
    /* JADX INFO: Fake field, exist only in values array */
    EU_V2("EU_V2"),
    /* JADX INFO: Fake field, exist only in values array */
    ROW("ROW");

    public final String serverValue;

    CMD(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
