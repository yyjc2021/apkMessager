package p000X;

/* renamed from: X.MIi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46626MIi {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ELIGIBLE_VALUES("ELIGIBLE_VALUES"),
    /* JADX INFO: Fake field, exist only in values array */
    EXACT_LENGTH("EXACT_LENGTH"),
    /* JADX INFO: Fake field, exist only in values array */
    MAX_LENGTH("MAX_LENGTH"),
    /* JADX INFO: Fake field, exist only in values array */
    MIN_LENGTH("MIN_LENGTH"),
    /* JADX INFO: Fake field, exist only in values array */
    REGEX("REGEX");

    public final String serverValue;

    EnumC46626MIi(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
