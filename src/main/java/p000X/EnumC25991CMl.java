package p000X;

/* renamed from: X.CMl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25991CMl {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    AI_ASSISTANT("AI_ASSISTANT"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    SAFE_MEETUPS("SAFE_MEETUPS"),
    SMART_REPLY("SMART_REPLY");

    public final String serverValue;

    EnumC25991CMl(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
