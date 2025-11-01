package p000X;

/* renamed from: X.Iy0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39979Iy0 {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    LOCKED("LOCKED"),
    /* JADX INFO: Fake field, exist only in values array */
    UNLOCKED("UNLOCKED");

    public final String serverValue;

    EnumC39979Iy0(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
