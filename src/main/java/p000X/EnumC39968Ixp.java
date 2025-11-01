package p000X;

/* renamed from: X.Ixp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39968Ixp {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CONSENTED("CONSENTED"),
    /* JADX INFO: Fake field, exist only in values array */
    DEFAULT_NOT_SEEN("DEFAULT_NOT_SEEN"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_APPLICABLE("NOT_APPLICABLE"),
    /* JADX INFO: Fake field, exist only in values array */
    SEEN("SEEN"),
    /* JADX INFO: Fake field, exist only in values array */
    WITHDRAWN("WITHDRAWN");

    public final String serverValue;

    EnumC39968Ixp(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
