package p000X;

/* renamed from: X.IyO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39999IyO {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    PLANNED("PLANNED"),
    IN_PROGRESS("IN_PROGRESS"),
    COMPLETED("COMPLETED"),
    /* JADX INFO: Fake field, exist only in values array */
    STOPPED("STOPPED");

    public final String serverValue;

    EnumC39999IyO(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
