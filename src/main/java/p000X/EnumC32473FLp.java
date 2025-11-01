package p000X;

/* renamed from: X.FLp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32473FLp {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BOTTOM_LEFT_TO_TOP_RIGHT("BOTTOM_LEFT_TO_TOP_RIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    LEFT_TO_RIGHT("LEFT_TO_RIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEFT_TO_BOTTOM_RIGHT("TOP_LEFT_TO_BOTTOM_RIGHT"),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_TO_BOTTOM("TOP_TO_BOTTOM");

    public final String serverValue;

    EnumC32473FLp(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
