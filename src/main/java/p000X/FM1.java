package p000X;

/* loaded from: classes7.dex */
public enum FM1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_AND_MODERATORS("ADMIN_AND_MODERATORS"),
    /* JADX INFO: Fake field, exist only in values array */
    ALL_MEMBERS("ALL_MEMBERS");

    public final String serverValue;

    FM1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
