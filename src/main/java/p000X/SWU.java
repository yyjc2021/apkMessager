package p000X;

/* loaded from: classes11.dex */
public enum SWU {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ANNIVERSARY("ANNIVERSARY"),
    /* JADX INFO: Fake field, exist only in values array */
    BROWSER("BROWSER"),
    /* JADX INFO: Fake field, exist only in values array */
    CALENDAR("CALENDAR"),
    /* JADX INFO: Fake field, exist only in values array */
    FIREWORKS("FIREWORKS"),
    /* JADX INFO: Fake field, exist only in values array */
    JUMP("JUMP"),
    /* JADX INFO: Fake field, exist only in values array */
    MEDAL("MEDAL"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFICE_PARTY("OFFICE_PARTY"),
    /* JADX INFO: Fake field, exist only in values array */
    TARGET("TARGET"),
    /* JADX INFO: Fake field, exist only in values array */
    WORK_ANNIVERSARY("WORK_ANNIVERSARY");

    public final String serverValue;

    SWU(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
