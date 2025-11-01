package p000X;

/* loaded from: classes7.dex */
public enum FMZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    EVERYONE("EVERYONE"),
    FRIENDS("FRIENDS"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDS_OF_FRIENDS("FRIENDS_OF_FRIENDS"),
    /* JADX INFO: Fake field, exist only in values array */
    SELF("SELF");

    public final String serverValue;

    FMZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
