package p000X;

/* renamed from: X.SUz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56765SUz {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    HTML_ONLY("HTML_ONLY"),
    /* JADX INFO: Fake field, exist only in values array */
    MEDIA("MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    PRERENDER("PRERENDER"),
    /* JADX INFO: Fake field, exist only in values array */
    RENDER_BLOCKING("RENDER_BLOCKING");

    public final String serverValue;

    EnumC56765SUz(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
