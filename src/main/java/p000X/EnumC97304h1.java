package p000X;

/* renamed from: X.4h1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC97304h1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTEXTUAL_FLOW_LAUNCH("CONTEXTUAL_FLOW_LAUNCH"),
    DEFAULT_LAUNCH("DEFAULT_LAUNCH"),
    /* JADX INFO: Fake field, exist only in values array */
    HTTP_HEADER_LAUNCH("HTTP_HEADER_LAUNCH"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_LAUNCH_HOLD_ON_CLIENT("NO_LAUNCH_HOLD_ON_CLIENT");

    public final String serverValue;

    EnumC97304h1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
