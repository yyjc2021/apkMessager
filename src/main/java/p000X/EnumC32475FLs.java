package p000X;

/* renamed from: X.FLs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32475FLs {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    SUGGESTION("SUGGESTION"),
    /* JADX INFO: Fake field, exist only in values array */
    THEMED_MAGIC_WORD("THEMED_MAGIC_WORD"),
    /* JADX INFO: Fake field, exist only in values array */
    UNIVERSAL_MAGIC_WORD("UNIVERSAL_MAGIC_WORD"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_GENERATED("USER_GENERATED");

    public final String serverValue;

    EnumC32475FLs(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
