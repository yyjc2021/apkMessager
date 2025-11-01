package p000X;

/* renamed from: X.MIv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46639MIv {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTACT_US("CONTACT_US"),
    DISMISS("DISMISS"),
    /* JADX INFO: Fake field, exist only in values array */
    DISMISS_AND_CLOSE("DISMISS_AND_CLOSE"),
    /* JADX INFO: Fake field, exist only in values array */
    LINK("LINK");

    public final String serverValue;

    EnumC46639MIv(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
