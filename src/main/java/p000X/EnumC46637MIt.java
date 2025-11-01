package p000X;

/* renamed from: X.MIt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46637MIt {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    NO_BACKUP_FOUND("NO_BACKUP_FOUND"),
    NO_VIRTUAL_DEVICE_FOUND("NO_VIRTUAL_DEVICE_FOUND"),
    /* JADX INFO: Fake field, exist only in values array */
    OPERATION_NOT_ALLOWED("OPERATION_NOT_ALLOWED"),
    /* JADX INFO: Fake field, exist only in values array */
    SERVER_ERROR("SERVER_ERROR");

    public final String serverValue;

    EnumC46637MIt(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
