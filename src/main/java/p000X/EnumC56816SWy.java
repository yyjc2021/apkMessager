package p000X;

/* renamed from: X.SWy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56816SWy {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    BING("BING"),
    BRAVE("BRAVE"),
    GOOGLE("GOOGLE"),
    GOOGLE_VERTEX("GOOGLE_VERTEX"),
    HELP_CENTER("HELP_CENTER"),
    IN_HOUSE("IN_HOUSE"),
    KSS("KSS"),
    MASE("MASE"),
    NEFIRA("NEFIRA"),
    ONYXIA("ONYXIA"),
    /* JADX INFO: Fake field, exist only in values array */
    PERPLEXITY("PERPLEXITY");

    public final String serverValue;

    EnumC56816SWy(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
