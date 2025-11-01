package p000X;

/* loaded from: classes9.dex */
public enum MJ9 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    NONE("NONE"),
    FB("FB"),
    FB_ALWAYS_WHITE("FB_ALWAYS_WHITE"),
    DOTS_THREE_HORIZONTAL("DOTS_THREE_HORIZONTAL"),
    CHEVRON_DOWN("CHEVRON_DOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_INFO_SMALL("FB_INFO_SMALL");

    public final String serverValue;

    MJ9(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
