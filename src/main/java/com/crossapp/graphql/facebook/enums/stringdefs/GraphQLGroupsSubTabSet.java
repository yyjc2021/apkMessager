package com.crossapp.graphql.facebook.enums.stringdefs;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Set;
import p000X.AbstractC50865Og0;
import p000X.C18O;

/* loaded from: classes10.dex */
public final class GraphQLGroupsSubTabSet {
    public static final Set A00;

    static {
        String[] strArr = new String[30];
        A00 = AbstractC50865Og0.A16(new String[]{"YOUR_CHATS", "YOUR_GROUPS", "YOUR_GROUP_JOINS"}, strArr, C18O.A1X(new String[]{"ACTIVITY_LOG", "CATEGORIES", "COMPOSER", "CREATE", "CROSS_GROUP_INBOX", "CROSS_GROUP_INBOX_CHATS_ONLY", "CROSS_GROUP_INBOX_JVC_ONLY", "DISCOVER_MAIN", "DYNAMIC", "ENGAGE_MAIN", "EVENTS", "FOR_YOU", "GROUP_DIGEST", "GROUP_SET", "INVITES", "JOINED", "LOCAL", "MANAGE_GROUPS", "ME", "POSTS", "QUESTIONS", "RELATED_CONTENT", "RISING", "SETTINGS", "THANKS", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "VIDEOS"}, strArr) ? 1 : 0, 27, 3);
    }

    public static final Set getSet() {
        return A00;
    }
}
