package p000X;

/* loaded from: classes7.dex */
public enum FM9 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    BLOKS("BLOKS"),
    /* JADX INFO: Fake field, exist only in values array */
    EXTERNAL_PAGE("EXTERNAL_PAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL("INTERNAL");

    public final String serverValue;

    FM9(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
