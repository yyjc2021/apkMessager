package p000X;

/* renamed from: X.CMc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25982CMc {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    BLUE_VERIFIED("BLUE_VERIFIED"),
    GRAY_VERIFIED("GRAY_VERIFIED"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_VERIFIED("NOT_VERIFIED");

    public final String serverValue;

    EnumC25982CMc(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
