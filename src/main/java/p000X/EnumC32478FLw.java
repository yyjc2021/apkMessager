package p000X;

/* renamed from: X.FLw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC32478FLw {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ACCEPTED("ACCEPTED"),
    /* JADX INFO: Fake field, exist only in values array */
    DECLINED("DECLINED"),
    /* JADX INFO: Fake field, exist only in values array */
    DELETED("DELETED"),
    /* JADX INFO: Fake field, exist only in values array */
    IGNORED("IGNORED"),
    /* JADX INFO: Fake field, exist only in values array */
    PENDING("PENDING");

    public final String serverValue;

    EnumC32478FLw(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
