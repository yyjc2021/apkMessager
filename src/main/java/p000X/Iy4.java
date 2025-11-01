package p000X;

/* loaded from: classes8.dex */
public enum Iy4 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    WEEKLY("WEEKLY"),
    /* JADX INFO: Fake field, exist only in values array */
    DAILY("DAILY");

    public final String serverValue;

    Iy4(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
