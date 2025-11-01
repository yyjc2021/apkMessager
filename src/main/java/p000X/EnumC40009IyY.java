package p000X;

/* renamed from: X.IyY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40009IyY {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CULTURAL_TRENDS_AND_NEWS("CULTURAL_TRENDS_AND_NEWS"),
    LEARN_GENERAL_KNOWLEDGE("LEARN_GENERAL_KNOWLEDGE"),
    STATIC_IMAGINE("STATIC_IMAGINE"),
    STATIC_TEXT("STATIC_TEXT"),
    STATIC_VOICE("STATIC_VOICE"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORT_AND_ADVICE("SUPPORT_AND_ADVICE");

    public final String serverValue;

    EnumC40009IyY(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
