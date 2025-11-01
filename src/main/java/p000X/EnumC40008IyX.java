package p000X;

/* renamed from: X.IyX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40008IyX {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    KEYWORD("KEYWORD"),
    METHOD("METHOD"),
    STR("STR"),
    NUMBER("NUMBER"),
    COMMENT("COMMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    DEFAULT("DEFAULT");

    public final String serverValue;

    EnumC40008IyX(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
