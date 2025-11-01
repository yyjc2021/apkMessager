package p000X;

/* renamed from: X.IyR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC40002IyR {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    MADE_FOR_THIS_CHAT("MADE_FOR_THIS_CHAT"),
    MORE_ABOUT_THIS_CHAT("MORE_ABOUT_THIS_CHAT"),
    SUGGESTED_ACTIONS("SUGGESTED_ACTIONS"),
    /* JADX INFO: Fake field, exist only in values array */
    WHAT_TO_SAY("WHAT_TO_SAY");

    public final String serverValue;

    EnumC40002IyR(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
