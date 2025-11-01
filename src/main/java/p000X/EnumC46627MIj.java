package p000X;

/* renamed from: X.MIj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46627MIj {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ALPHA_NUMBERIC("ALPHA_NUMBERIC"),
    /* JADX INFO: Fake field, exist only in values array */
    ALPHA_NUMERIC_UPPERCASE("ALPHA_NUMERIC_UPPERCASE"),
    /* JADX INFO: Fake field, exist only in values array */
    NUMERICAL("NUMERICAL"),
    /* JADX INFO: Fake field, exist only in values array */
    STRING("STRING"),
    /* JADX INFO: Fake field, exist only in values array */
    STRING_UPPERCASE("STRING_UPPERCASE");

    public final String serverValue;

    EnumC46627MIj(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
