package p000X;

/* loaded from: classes11.dex */
public enum SW8 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DEFAULT_MESSENGER("DEFAULT_MESSENGER"),
    /* JADX INFO: Fake field, exist only in values array */
    DEFAULT_WHATSAPP("DEFAULT_WHATSAPP"),
    /* JADX INFO: Fake field, exist only in values array */
    EXTENDED_SHEET("EXTENDED_SHEET");

    public final String serverValue;

    SW8(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
