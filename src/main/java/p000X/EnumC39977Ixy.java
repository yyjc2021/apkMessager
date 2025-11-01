package p000X;

/* renamed from: X.Ixy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39977Ixy {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_ACCEPT_DECLINE("ADMIN_ACCEPT_DECLINE"),
    ADMIN_SCHEDULE_DECLINE("ADMIN_SCHEDULE_DECLINE");

    public final String serverValue;

    EnumC39977Ixy(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
