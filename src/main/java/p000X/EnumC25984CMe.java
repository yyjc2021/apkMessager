package p000X;

/* renamed from: X.CMe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25984CMe {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    BACKUP_CREATED("BACKUP_CREATED"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILURE("FAILURE"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_DECISION_MADE("NO_DECISION_MADE"),
    STORE_ON_DEVICE_ONLY("STORE_ON_DEVICE_ONLY");

    public final String serverValue;

    EnumC25984CMe(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
