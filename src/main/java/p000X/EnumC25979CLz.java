package p000X;

/* renamed from: X.CLz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25979CLz {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ADMIN_ONLY("ADMIN_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN("OPEN");

    public final String serverValue;

    EnumC25979CLz(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
