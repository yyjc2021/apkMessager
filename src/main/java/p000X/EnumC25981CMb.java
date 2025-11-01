package p000X;

/* renamed from: X.CMb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25981CMb {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    LANDSCAPE("LANDSCAPE"),
    PORTRAIT("PORTRAIT"),
    /* JADX INFO: Fake field, exist only in values array */
    PORTRAIT_LANDSCAPE("PORTRAIT_LANDSCAPE"),
    /* JADX INFO: Fake field, exist only in values array */
    RESPONSIVE("RESPONSIVE");

    public final String serverValue;

    EnumC25981CMb(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
