package p000X;

/* loaded from: classes6.dex */
public enum CMS {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AIRBENDER("AIRBENDER"),
    /* JADX INFO: Fake field, exist only in values array */
    AVATAR("AVATAR"),
    FACEBOOK_AVATAR_STICKER("FACEBOOK_AVATAR_STICKER"),
    /* JADX INFO: Fake field, exist only in values array */
    NONE("NONE"),
    /* JADX INFO: Fake field, exist only in values array */
    SILHOUETTE("SILHOUETTE");

    public final String serverValue;

    CMS(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
