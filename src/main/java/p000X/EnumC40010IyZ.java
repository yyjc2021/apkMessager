package p000X;

/* renamed from: X.IyZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40010IyZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    DAILY("DAILY"),
    HOURLY("HOURLY"),
    MONTHLY("MONTHLY"),
    ONE_TIME("ONE_TIME"),
    OTHER("OTHER"),
    /* JADX INFO: Fake field, exist only in values array */
    WEEKLY("WEEKLY");

    public final String serverValue;

    EnumC40010IyZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
