package p000X;

/* renamed from: X.SWs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public enum EnumC56810SWs {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    FEED("FEED"),
    /* JADX INFO: Fake field, exist only in values array */
    MEMORIES("MEMORIES"),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGING("MESSAGING"),
    /* JADX INFO: Fake field, exist only in values array */
    META_GALLERY("META_GALLERY"),
    /* JADX INFO: Fake field, exist only in values array */
    OCULUS_FILES("OCULUS_FILES"),
    REELS("REELS"),
    /* JADX INFO: Fake field, exist only in values array */
    REELS_DRAFT("REELS_DRAFT"),
    STORY("STORY");

    public final String serverValue;

    EnumC56810SWs(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
