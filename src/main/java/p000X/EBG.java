package p000X;

import android.net.Uri;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;

/* loaded from: classes6.dex */
public interface EBG {
    public static final CommunityMessagingInviteLinkData A00;
    public static final D88 A01 = D88.A00;

    static {
        Integer num = C0RG.A00;
        C2N6.A07(num, "communityJoinRequestStatus");
        C2N6.A07(num, "communityParticipationControlRequestStatus");
        CommunityMessagingFbGroupType communityMessagingFbGroupType = CommunityMessagingFbGroupType.A03;
        A00 = new CommunityMessagingInviteLinkData(Uri.parse("https://www.facebook.com/images/groups/groups-default-cover-photo-2x.png"), AbstractC93734aB.A0H("https://www.facebook.com/images/groups/groups-default-cover-photo-2x.png"), FLX.A03, null, communityMessagingFbGroupType, null, num, num, C0RG.A01, 123L, null, 1234L, null, null, "Discussion, questions, feedback and sharing related to pinnacles biking community.", "LOL", "When you join the chat, you'll be able to send messages and receive notifications. If it becomes full and you're inactive, you may have to join again.", "LOL", "To chat in Desert Rides, join Bay Area Biking", 23456, true, false, false, false, false);
    }
}
