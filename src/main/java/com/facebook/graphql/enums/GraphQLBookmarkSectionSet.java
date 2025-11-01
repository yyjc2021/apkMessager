package com.facebook.graphql.enums;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Set;
import p000X.AbstractC23750vr;
import p000X.AbstractC56226RyZ;
import p000X.C18O;
import p000X.ECH;

/* loaded from: classes11.dex */
public final class GraphQLBookmarkSectionSet {
    public static final Set A00;

    static {
        String[] strArr = new String[52];
        ECH.A1Y(new String[]{"NEO_USER", "NEWS_FEED", "NEWS_FEED_TOOL", "NON_COMPANY_GROUP", "NON_COMPANY_GROUP_TOOL", "PAGE", "PAGE_TOOL", "PAYMENT", "PAYMENT_TOOL", "PINNABLE_PAGE_TOOL", "PLATFORM_APP", "SCRAPBOOK", "SHORTCUT_ACTIONS", "SUBSCRIPTIONS", "TOPIC_FEEDS", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "USER", "USER_TOOL", "WORK_GROUPS_ANNOUNCEMENT", "WORK_GROUPS_CROSS_COMPANY", "WORK_GROUPS_FEEDBACK", "WORK_GROUPS_MULTI_COMPANY", "WORK_GROUPS_SOCIAL", "WORK_GROUPS_TEAM", "WORK_PINNED_GROUPS"}, C18O.A1X(AbstractC56226RyZ.A1X(), strArr) ? 1 : 0, strArr);
        A00 = AbstractC23750vr.A05(strArr);
    }

    public static final Set getSet() {
        return A00;
    }
}
