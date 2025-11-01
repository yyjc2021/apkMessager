package p000X;

/* loaded from: classes11.dex */
public enum SWA {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    MASKING_TOP_AND_BOTTOM("MASKING_TOP_AND_BOTTOM"),
    /* JADX INFO: Fake field, exist only in values array */
    PADDING_LEFT_AND_RIGHT_WITH_BLUR("PADDING_LEFT_AND_RIGHT_WITH_BLUR");

    public final String serverValue;

    SWA(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
