package p000X;

/* renamed from: X.SWx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56815SWx {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    BING("BING"),
    BRAVE("BRAVE"),
    GOOGLE("GOOGLE"),
    HELP_CENTER("HELP_CENTER"),
    IN_HOUSE("IN_HOUSE"),
    KSS("KSS"),
    /* JADX INFO: Fake field, exist only in values array */
    MASE("MASE");

    public final String serverValue;

    EnumC56815SWx(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
