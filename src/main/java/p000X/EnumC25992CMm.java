package p000X;

/* renamed from: X.CMm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25992CMm {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    ANDROID("ANDROID"),
    GOOGLE_DRIVE("GOOGLE_DRIVE"),
    GOOGLE_ONE_AUTO_BACKUP("GOOGLE_ONE_AUTO_BACKUP"),
    /* JADX INFO: Fake field, exist only in values array */
    ICLOUD_KEYCHAIN("ICLOUD_KEYCHAIN"),
    /* JADX INFO: Fake field, exist only in values array */
    IOS("IOS");

    public final String serverValue;

    EnumC25992CMm(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
