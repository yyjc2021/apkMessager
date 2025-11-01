package p000X;

/* renamed from: X.CLx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25977CLx {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    ACTIVE_NOW("ACTIVE_NOW"),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLED("DISABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFLINE("OFFLINE"),
    /* JADX INFO: Fake field, exist only in values array */
    RECENTLY_ACTIVE("RECENTLY_ACTIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    SELF("SELF");

    public final String serverValue;

    EnumC25977CLx(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
