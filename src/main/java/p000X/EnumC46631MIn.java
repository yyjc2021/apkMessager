package p000X;

/* renamed from: X.MIn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46631MIn {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    DONT_SHOW("DONT_SHOW"),
    SHOW_NO_OVERLAY("SHOW_NO_OVERLAY"),
    /* JADX INFO: Fake field, exist only in values array */
    SHOW_OVERLAY("SHOW_OVERLAY");

    public final String serverValue;

    EnumC46631MIn(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
