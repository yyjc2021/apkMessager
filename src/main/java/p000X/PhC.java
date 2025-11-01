package p000X;

/* loaded from: classes10.dex */
public enum PhC {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    ADMIN_AND_MODERATORS_ONLY("ADMIN_AND_MODERATORS_ONLY"),
    ALL_MEMBERS("ALL_MEMBERS"),
    UNSET("UNSET");

    public final String serverValue;

    PhC(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
