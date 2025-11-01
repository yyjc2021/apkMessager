package p000X;

import android.net.Uri;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;

/* loaded from: classes6.dex */
public final class D88 {
    public static final /* synthetic */ D88 A00 = new D88();

    public static final CommunityMessagingInviteLinkData A00(CommunityMessagingInviteLinkData communityMessagingInviteLinkData, Long l, Long l2) {
        if (l == null || l.longValue() <= 0) {
            return communityMessagingInviteLinkData;
        }
        C2N6.A06(communityMessagingInviteLinkData);
        boolean z = communityMessagingInviteLinkData.A0K;
        boolean z2 = communityMessagingInviteLinkData.A0L;
        Long l3 = communityMessagingInviteLinkData.A0A;
        Uri uri = communityMessagingInviteLinkData.A01;
        Long l4 = communityMessagingInviteLinkData.A0C;
        Uri uri2 = communityMessagingInviteLinkData.A02;
        Integer num = communityMessagingInviteLinkData.A07;
        Integer num2 = communityMessagingInviteLinkData.A08;
        Integer num3 = communityMessagingInviteLinkData.A09;
        String str = communityMessagingInviteLinkData.A0F;
        String str2 = communityMessagingInviteLinkData.A0G;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
        Long l5 = communityMessagingInviteLinkData.A0E;
        EnumC182918jA enumC182918jA = communityMessagingInviteLinkData.A04;
        boolean z3 = communityMessagingInviteLinkData.A0M;
        boolean z4 = communityMessagingInviteLinkData.A0N;
        String str3 = communityMessagingInviteLinkData.A0H;
        String str4 = communityMessagingInviteLinkData.A0I;
        FLX flx = communityMessagingInviteLinkData.A03;
        boolean z5 = communityMessagingInviteLinkData.A0O;
        return new CommunityMessagingInviteLinkData(uri, uri2, flx, enumC182918jA, communityMessagingFbGroupType, communityMessagingInviteLinkData.A06, num, num2, num3, l3, l, l4, l2, l5, str, str2, str3, str4, communityMessagingInviteLinkData.A0J, communityMessagingInviteLinkData.A00, z, z2, z3, z4, z5);
    }
}
