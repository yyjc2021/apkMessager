package com.facebook.graphql.enums;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;
import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.C18O;

/* loaded from: classes10.dex */
public final class GraphQLBusinessContentTypeSet {
    public static final Set A00;

    static {
        String[] strArr = new String[52];
        A00 = AbstractC50865Og0.A16(new String[]{"MULTI_SHARES", "MULTI_VIDEO", "NOTE", PriceTableAnnotation$Companion.OFFER, "PHOTO_SET", "PHOTO_STORY", "PRODUCT_ITEM", "PROFILE_PHOTO", "QUESTION", "REEL", "SATP", "SATP_STORY", "SHOP_NOW", "SINGLE_IMAGE", "SINGLE_SHARE", "SINGLE_VIDEO", "STORY", "TEXT", "THREAD", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "VIDEO_CLIP", "VIDEO_STORY", "WAS_LIVE_STORY", "WATCH_PARTY", "WEBVIEW"}, strArr, C18O.A1X(new String[]{"AB_TEST", "ADS_POST", "ALBUM", "ALBUM_PHOTO", "AUDIO", "BUNDLE", "CANVAS_POST", "COLLECTION", "COVER_PHOTO", "DOC", "EVENT", "FB_SHORTS_VIDEO", "FILE", "GET_MESSAGE", "GET_WHATSAPP_MESSAGE", "JOB_OPENING", "LEARNING_MODULE", "LEARNING_QUIZ", "LEARN_MORE", "LIFE_EVENT", "LINK", "LIVE_STORY", "LIVE_VIDEO", "MESSAGE_MARKETING_CAMPAIGN", "MONTHLY_ACTIVE_CARD", "MULTI_IMAGE", "MULTI_MEDIA"}, strArr) ? 1 : 0, 27, 25);
    }

    public static final Set getSet() {
        return A00;
    }
}
