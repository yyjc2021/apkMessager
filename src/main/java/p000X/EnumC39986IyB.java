package p000X;

/* renamed from: X.IyB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39986IyB {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    RECENT_CONVERSATIONS("RECENT_CONVERSATIONS"),
    /* JADX INFO: Fake field, exist only in values array */
    SUGGESTED("SUGGESTED");

    public final String serverValue;

    EnumC39986IyB(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
