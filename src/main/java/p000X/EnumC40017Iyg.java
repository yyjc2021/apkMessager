package p000X;

/* renamed from: X.Iyg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40017Iyg {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    AWAITING_ENQUEUE("AWAITING_ENQUEUE"),
    CANCELED("CANCELED"),
    COMPLETE("COMPLETE"),
    FAILED("FAILED"),
    INTEGRITY_FAILED("INTEGRITY_FAILED"),
    PENDING("PENDING"),
    PENDING_1P_INGEST("PENDING_1P_INGEST"),
    RATE_LIMIT_FAILED("RATE_LIMIT_FAILED"),
    /* JADX INFO: Fake field, exist only in values array */
    RUNNING("RUNNING");

    public final String serverValue;

    EnumC40017Iyg(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
