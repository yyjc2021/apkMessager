package p000X;

/* renamed from: X.MId, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46621MId {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    IAB("IAB"),
    /* JADX INFO: Fake field, exist only in values array */
    IAB_BACKED_BY_ASWEB_CCT("IAB_BACKED_BY_ASWEB_CCT"),
    /* JADX INFO: Fake field, exist only in values array */
    SYSTEM_BROWSER("SYSTEM_BROWSER");

    public final String serverValue;

    EnumC46621MId(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
