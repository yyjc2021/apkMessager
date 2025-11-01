package p000X;

/* renamed from: X.CMr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25997CMr {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    TEXT("text"),
    IMAGE("image"),
    VOICE("voice"),
    LINK_1P("link_1p"),
    LINK_3P("link_3p");

    public final String serverValue;

    EnumC25997CMr(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
