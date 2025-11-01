package p000X;

/* renamed from: X.CMq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public enum EnumC25996CMq {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    DEFAULT("DEFAULT"),
    ROUNDED("ROUNDED"),
    BLURRED_CIRCLE("BLURRED_CIRCLE"),
    TEMPLATE_ASSET("TEMPLATE_ASSET"),
    /* JADX INFO: Fake field, exist only in values array */
    DEFAULT_WITH_GRADIENT("DEFAULT_WITH_GRADIENT");

    public final String serverValue;

    EnumC25996CMq(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
