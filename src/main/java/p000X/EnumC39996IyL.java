package p000X;

/* renamed from: X.IyL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39996IyL {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    CONTEXTUAL("CONTEXTUAL"),
    SUGGESTED("SUGGESTED"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_GENERATED("USER_GENERATED");

    public final String serverValue;

    EnumC39996IyL(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
