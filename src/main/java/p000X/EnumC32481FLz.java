package p000X;

/* renamed from: X.FLz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32481FLz {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    COLLEGE("COLLEGE"),
    /* JADX INFO: Fake field, exist only in values array */
    ELEMENTARY_SCHOOL("ELEMENTARY_SCHOOL"),
    /* JADX INFO: Fake field, exist only in values array */
    GRADUATE_SCHOOL("GRADUATE_SCHOOL"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGH_SCHOOL("HIGH_SCHOOL"),
    /* JADX INFO: Fake field, exist only in values array */
    JUNIOR_HIGH_SCHOOL("JUNIOR_HIGH_SCHOOL"),
    /* JADX INFO: Fake field, exist only in values array */
    MIDDLE_SCHOOL("MIDDLE_SCHOOL");

    public final String serverValue;

    EnumC32481FLz(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
