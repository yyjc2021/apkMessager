package com.crossapp.graphql.facebook.enums;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* loaded from: classes10.dex */
public enum GraphQLFeedStoryCategory {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    END_OF_FEED_CONTENT("END_OF_FEED_CONTENT"),
    /* JADX INFO: Fake field, exist only in values array */
    END_OF_FEED_REELS("END_OF_FEED_REELS"),
    /* JADX INFO: Fake field, exist only in values array */
    ENGAGEMENT("ENGAGEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    ENGAGEMENT_QP("ENGAGEMENT_QP"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_SHORTS("FB_SHORTS"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_SHORTS_FALLBACK("FB_SHORTS_FALLBACK"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_STORIES("FB_STORIES"),
    /* JADX INFO: Fake field, exist only in values array */
    FB_STORIES_ENGAGEMENT("FB_STORIES_ENGAGEMENT"),
    /* JADX INFO: Fake field, exist only in values array */
    FIXED_POSITION("FIXED_POSITION"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDLY_FEED_MID_CARD("FRIENDLY_FEED_MID_CARD"),
    /* JADX INFO: Fake field, exist only in values array */
    FRIENDLY_FEED_PROMOTION("FRIENDLY_FEED_PROMOTION"),
    /* JADX INFO: Fake field, exist only in values array */
    HIGH_VALUE_PROMOTION("HIGH_VALUE_PROMOTION"),
    /* JADX INFO: Fake field, exist only in values array */
    INJECTED_STORY("INJECTED_STORY"),
    /* JADX INFO: Fake field, exist only in values array */
    LIMITED_PERSONALIZATION_NOTICE("LIMITED_PERSONALIZATION_NOTICE"),
    /* JADX INFO: Fake field, exist only in values array */
    MULTI_FB_STORIES_TRAY("MULTI_FB_STORIES_TRAY"),
    /* JADX INFO: Fake field, exist only in values array */
    ORGANIC("ORGANIC"),
    PROMOTION("PROMOTION"),
    /* JADX INFO: Fake field, exist only in values array */
    SHOWCASE("SHOWCASE"),
    SPONSORED("SPONSORED"),
    /* JADX INFO: Fake field, exist only in values array */
    TRENDING("TRENDING"),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);

    public final String serverValue;

    GraphQLFeedStoryCategory(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
