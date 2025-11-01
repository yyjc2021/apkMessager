package p000X;

/* loaded from: classes11.dex */
public enum SVI {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTAINED_LINK("CONTAINED_LINK"),
    /* JADX INFO: Fake field, exist only in values array */
    CONTAINED_MEDIA("CONTAINED_MEDIA"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_COLLECTIBLE("FB_COLLECTIBLE"),
    /* JADX INFO: Fake field, exist only in values array */
    FEED_TOPICS("FEED_TOPICS"),
    /* JADX INFO: Fake field, exist only in values array */
    FUNDRAISER_FOR_STORY("FUNDRAISER_FOR_STORY"),
    /* JADX INFO: Fake field, exist only in values array */
    LIFE_EVENT("LIFE_EVENT"),
    /* JADX INFO: Fake field, exist only in values array */
    LOCATION("LOCATION"),
    /* JADX INFO: Fake field, exist only in values array */
    MINUTIAE("MINUTIAE"),
    /* JADX INFO: Fake field, exist only in values array */
    POLL("POLL"),
    /* JADX INFO: Fake field, exist only in values array */
    POST_CONTAINER("POST_CONTAINER"),
    /* JADX INFO: Fake field, exist only in values array */
    PRODUCT_ITEM("PRODUCT_ITEM"),
    /* JADX INFO: Fake field, exist only in values array */
    STICKER("STICKER"),
    /* JADX INFO: Fake field, exist only in values array */
    TEXT_OVERLAY("TEXT_OVERLAY"),
    /* JADX INFO: Fake field, exist only in values array */
    VIEWER_ALBUM_FOLLOW_STATUS("VIEWER_ALBUM_FOLLOW_STATUS"),
    /* JADX INFO: Fake field, exist only in values array */
    WITH_TAG("WITH_TAG");

    public final String serverValue;

    SVI(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
