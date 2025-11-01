package p000X;

/* loaded from: classes9.dex */
public enum MJ1 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    GENERIC("GENERIC"),
    /* JADX INFO: Fake field, exist only in values array */
    GROUP("GROUP"),
    /* JADX INFO: Fake field, exist only in values array */
    LINK("LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    MATCH("MATCH"),
    SOLO("SOLO"),
    /* JADX INFO: Fake field, exist only in values array */
    STORY("STORY"),
    THREAD("THREAD");

    public final String serverValue;

    MJ1(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
