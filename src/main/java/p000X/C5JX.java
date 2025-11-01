package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.Map;

/* renamed from: X.5JX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5JX {
    public static long A00(CommunityMessagingNotification communityMessagingNotification) {
        ThreadKey threadKeyA04 = communityMessagingNotification.A04();
        if (threadKeyA04 != null) {
            return threadKeyA04.A0w();
        }
        return 0L;
    }

    public static final CommunityMessagingNotificationsLoggerModel A01(CNX cnx, CommunityMessagingNotification communityMessagingNotification, String str, String str2, Map map) throws NumberFormatException {
        long j = Long.parseLong(communityMessagingNotification.A06());
        long j2 = Long.parseLong(communityMessagingNotification.A08());
        long jA00 = A00(communityMessagingNotification);
        String strA02 = A02(((MessagingNotification) communityMessagingNotification).A02, communityMessagingNotification.A0B());
        String strA0D = communityMessagingNotification.A0D();
        Long lA0c = strA0D != null ? C18O.A0c(strA0D) : null;
        String str3 = communityMessagingNotification.A04;
        String strA07 = communityMessagingNotification.A07();
        PushProperty pushProperty = ((MessagingNotification) communityMessagingNotification).A03;
        return new CommunityMessagingNotificationsLoggerModel(CNC.TAP, cnx, null, Long.valueOf(j), Long.valueOf(jA00), Long.valueOf(j2), lA0c, str, str2, strA02, strA07, pushProperty == null ? null : pushProperty.A0C, str3, map);
    }

    public static final String A02(EnumC83273tb enumC83273tb, String str) {
        C24750yX.A0G(str, 1);
        switch (enumC83273tb.ordinal()) {
            case 51:
                return "messenger_community_chat";
            case 52:
                return "messenger_community_chat:mentions_and_replies";
            case 53:
                return "messenger_community_direct_invite_participation_control_approval";
            case 57:
                return "messenger_community_reaction";
            case 58:
                return "messenger_community_direct_invite_chat";
            case 60:
                return "messenger_community_channel_creation";
            case 62:
                return str;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 64:
                return "messenger_community_direct_invite_to_member_community";
            case 66:
                return "messenger_community_direct_invite_to_nonmember_community";
            case 67:
                return "messenger_community_direct_invite_membership_request_approval";
            case 98:
                return "msgr_cm_and_channel_invite_link_join";
            default:
                return C24750yX.A04(enumC83273tb.stringValue);
        }
    }

    public final CommunityMessagingNotificationsLoggerModel A03(FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, Map map) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        long j = Long.parseLong(communityMessagingNotification.A06());
        long j2 = Long.parseLong(communityMessagingNotification.A08());
        long jA00 = A00(communityMessagingNotification);
        String strA02 = A02(((MessagingNotification) communityMessagingNotification).A02, communityMessagingNotification.A0B());
        String strA0D = communityMessagingNotification.A0D();
        Long lA0c = strA0D != null ? C18O.A0c(strA0D) : null;
        String str = communityMessagingNotification.A04;
        String strA07 = communityMessagingNotification.A07();
        PushProperty pushProperty = ((MessagingNotification) communityMessagingNotification).A03;
        String str2 = pushProperty == null ? null : pushProperty.A0C;
        return new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, communityMessagingNotification.A05(), Long.valueOf(j), Long.valueOf(jA00), Long.valueOf(j2), lA0c, "notification_click", "notification", strA02, strA07, str2, str, map);
    }

    public final CommunityMessagingNotificationsLoggerModel A04(CommunityMessagingNotification communityMessagingNotification, Map map) throws NumberFormatException {
        long j = Long.parseLong(communityMessagingNotification.A06());
        long j2 = Long.parseLong(communityMessagingNotification.A08());
        long jA00 = A00(communityMessagingNotification);
        String strA02 = A02(((MessagingNotification) communityMessagingNotification).A02, communityMessagingNotification.A0B());
        String strA0D = communityMessagingNotification.A0D();
        Long lA0c = strA0D != null ? C18O.A0c(strA0D) : null;
        String str = communityMessagingNotification.A04;
        String strA07 = communityMessagingNotification.A07();
        PushProperty pushProperty = ((MessagingNotification) communityMessagingNotification).A03;
        String str2 = pushProperty == null ? null : pushProperty.A0C;
        return new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, null, Long.valueOf(j), Long.valueOf(jA00), Long.valueOf(j2), lA0c, "community_open", "notification", strA02, strA07, str2, str, map);
    }

    public final CommunityMessagingNotificationsLoggerModel A05(CommunityMessagingNotification communityMessagingNotification, Map map) throws NumberFormatException {
        long j = Long.parseLong(communityMessagingNotification.A06());
        long j2 = Long.parseLong(communityMessagingNotification.A08());
        long jA00 = A00(communityMessagingNotification);
        String strA02 = A02(((MessagingNotification) communityMessagingNotification).A02, communityMessagingNotification.A0B());
        String strA0D = communityMessagingNotification.A0D();
        Long lA0c = strA0D != null ? C18O.A0c(strA0D) : null;
        String str = communityMessagingNotification.A04;
        String strA07 = communityMessagingNotification.A07();
        PushProperty pushProperty = ((MessagingNotification) communityMessagingNotification).A03;
        String str2 = pushProperty == null ? null : pushProperty.A0C;
        return new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, null, Long.valueOf(j), Long.valueOf(jA00), Long.valueOf(j2), lA0c, C18M.A00(248), "notification", strA02, strA07, str2, str, map);
    }
}
