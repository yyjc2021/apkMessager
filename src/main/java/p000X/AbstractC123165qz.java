package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.5qz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC123165qz {
    public static final Set A04;
    public static final Set A05;
    public static final Set A06;
    public static final Set A01 = AbstractC061004r.A0G(new String[]{"messenger_new_friend_bump", "friend_accepted", "msgr_e2ee_message_reminder", "friend_removed", "messenger_community_member_chat_suggested", "messenger_community_member_request_admin", "messenger_community_chat_join_request_added_single_requester", "messenger_community_chat_join_request_added_batched", "messenger_community_level_direct_invite_v2", "messenger_community_admin_direct_invite_generic", "friend", "messenger_community_digest", "messenger_community_channel_creation", "marketplace_buyer_message_received_reminder", "public_channels_new_channel_notif", "messenger_jewel_security_alert"});
    public static final Set A02 = AbstractC061004r.A0G(new String[]{"messenger_montage_reaction", "messenger_note_update", "birthday_reminder", "messenger_e2ee_missed_call", "messenger_om_missed_call"});
    public static final Set A03 = AbstractC061004r.A0G(new String[]{"messenger_mention", "aggregate_message_request"});
    public static final Set A00 = C18170lm.A00;

    static {
        Set setSingleton = Collections.singleton("messenger_ig_story_engagement");
        C24750yX.A0C(setSingleton);
        A04 = setSingleton;
        Set setSingleton2 = Collections.singleton("msgr_privacy_checkup_reminder");
        C24750yX.A0C(setSingleton2);
        A06 = setSingleton2;
        A05 = AbstractC061004r.A0G(new String[]{"messenger_note_mention", "messenger_note_lightweight_reaction"});
    }
}
