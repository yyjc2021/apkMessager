package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOP implements AnonymousClass088 {
    public static final /* synthetic */ FOP[] A00;
    public static final FOP A01;
    public static final FOP A02;
    public static final FOP A03;
    public static final FOP A04;
    public final String mValue;

    static {
        FOP[] fopArr = new FOP[147];
        System.arraycopy(new FOP[]{A00("AC_EVENTS_CREATE_VIA_AC_EDIT_OPTIONS", "ac_events_create_via_ac_edit_options", 0), A00("AC_EVENTS_CREATE_VIA_DEBUG", "ac_events_create_via_debug", 1), A00("AC_EVENTS_CREATE_VIA_QP", "ac_events_create_via_qp", 2), A00("AC_EVENTS_JOIN_NOTIFICATION", "ac_events_join_notification", 3), A00("CALL_FRIENDS_NOW", "call_friends_now", 4), A00("CALLS_TAB_LINKS_TRAY", "calls_tab_links_tray", 5), A00("CELEBRANT_SIDE_BIRTHDAY_ROOM_NOTIFICATION", "celebrant_side_birthday_room_notification", 6), A00("COMET_CREATE_MENU", "comet_create_menu", 7), A00("COMET_RHC", "comet_rhc", 8), A00("COMET_UNIFIED_CREATION_DROPDOWN", "comet_unified_creation_dropdown", 9), A00("COMMUNITY_MESSAGING_CHANNEL_LIST", "cm_channel_list", 10), A00("COMMUNITY_MESSAGING_CHAT_THREAD", "cm_chat_thread", 11), A00("COMMUNITY_MESSAGING_COMMUNITY_LIST", "cm_community_list", 12), A00("COMMUNITY_MESSAGING_CREATION_PAGE", "cm_creation_page", 13), A00("COMMUNITY_MESSAGING_ROOM_JOIN_NOTIFICATION", "cm_room_join_notification", 14), A00("COMMUNITY_PANEL", "community_panel", 15), A00("COMMUNITY_PRESENCE", "community_presence", 16), A00("CREATE_HUDDLE_DEEPLINK", "create_huddle_deeplink", 17), A00("CREATE_ROOM_CARD", "create_room_card", 18), A00("EMPTY_FRIEND_ROOM_CARD", "empty_friend_room_card", 19), A00("EMPTY_GROUP_ROOM_CARD", "empty_group_room_card", 20), A00("EMPTY_THREAD_ROOM_CARD", "empty_thread_room_card", 21), A00("END_CALL_XMA", "end_call_xma", 22), A00("FAITH_HUB", "faith_hub", 23), A00("FB_BOOKMARK", "fb_bookmark", 24), A00("FB_BOOKMARK_MENU", "fb_bookmark_menu", 25), A00("FB_CHAT_SIDE_BAR", "fb_chat_side_bar", 26)}, 0, fopArr, 0, 27);
        System.arraycopy(new FOP[]{A00("FB_COMPOSER", "fb_composer", 27), A00("FB_COMPOSER_PUBLISHER_BAR", "fb_composer_publisher_bar", 28), A00("FB_FEED_COMPOSER", "fb_feed_composer", 29), A00("FB_FEED_TRAY_QP", "fb_feed_tray_qp", 30), A00("FB_FEED_TRAY_SOCIAL_NORMS_LARGE_QP", "fb_feed_tray_social_norms_large_qp", 31), A00("FB_FEED_TRAY_SOCIAL_NORMS_SMALL_QP", "fb_feed_tray_social_norms_small_qp", 32), A00("FB_GROUP_COMPOSER", "fb_group_composer", 33), A00("FB_IN_FEED", "fb_in_feed", 34), A00("FB_IN_FEED_ROOMS_CARD_LOBBY", "fb_in_feed_rooms_card_lobby", 35), A00("FB_IN_GROUP", "fb_in_group", 36), A00("FB_IN_PAGE", "fb_in_page", 37), A00("FB_IN_PROFILE", "fb_in_profile", 38), A00("FB_IN_THREAD", "fb_in_thread", 39), A00("FB_MESSENGER_JEWEL", "fb_messenger_jewel", 40), A00("FB_PROFILE_ROOMS_CARD_LOBBY", "fb_profile_rooms_card_lobby", 41), A00("FB_ROOMS_BOOKMARK_CARD_CREATOR_LOBBY", "fb_rooms_bookmark_card_creator_lobby", 42), A00("FB_ROOMS_BOOKMARK_CARD_FRIEND_LOBBY", "fb_rooms_bookmark_card_friend_lobby", 43), A00("FB_ROOMS_BOOKMARK_HEADER", "fb_rooms_bookmark_header", 44), A00("FB_ROOMS_BOOKMARK_HEADER_CREATOR_LOBBY", "fb_rooms_bookmark_header_creator_lobby", 45), A00("FB_ROOMS_HOME_HEADER", "fb_rooms_home_header", 46), A00("FB_ROOMS_HOME_JOIN_UNIT", "fb_rooms_home_join_unit", 47), A00("FB_ROOMS_HOME_ROOMS_SECTION", "fb_rooms_home_rooms_section", 48), A00("FB_ROOMS_TRAY_MANAGEMENT", "fb_rooms_tray_management", 49), A00("FB_SEARCH_SHORTCUT", "fb_search_shortcut", 50), A00("FB_TOP_OF_FEED", "fb_top_of_feed", 51), A00("FB_TOP_OF_FEED_ROOMS_CARD_LOBBY", "fb_top_of_feed_rooms_card_lobby", 52), A00("FB_TOP_OF_FEED_TRAY_HEADER", "fb_top_of_feed_tray_header", 53)}, 0, fopArr, 27, 27);
        System.arraycopy(new FOP[]{A00("FOA_DEEPLINK", "foa_deeplink", 54), A00("FRIEND_ROOM_CARD", "friend_room_card", 55), A00("GROUP_AUDIO_CHANNEL_ACTIVITY_NOTIF", "group_audio_channel_activity_notif", 56), A00("GROUP_AUDIO_CHANNEL_CREATION_NOTIF", "group_audio_channel_creation_notif", 57), A00("GROUP_AUDIO_CHANNEL_CREATION_QP", "group_audio_channel_creation_qp", 58), A00("GROUP_AUDIO_CHANNEL_INVITE_NOTIF", "group_audio_channel_invite_notif", 59), A00("GROUP_AUDIO_CHANNEL_NEW_GROUP_UPSELL_NOTIF", "group_audio_channel_new_group_upsell_notif", 60), A00("GROUP_COMPOSER_ROOMS_BOTTOM_SHEET", "group_composer_rooms_bottom_sheet", 61), A00("GROUP_DISCUSSION_TAB_COMPOSER", "group_discussion_tab_composer", 62), A00("GROUP_ENTITY_MENU", "group_entity_menu", 63), A00("GROUP_HASHTAG_RHC", "group_hashtag_rhc", 64), A00("GROUP_MALL_FEATURED_HAPPENING_NOW", "group_mall_featured_happening_now", 65), A00("GROUP_MALL_ROOM_AND_CHAT_CARD_FOR_STREAMER_GROUP", "group_mall_room_and_chat_card_for_streamer_group", 66), A00("GROUP_MEMBER_ONBOARDING", "group_member_onboarding", 67), A00("GROUP_RHC", "group_rhc", 68), A00("GROUP_ROOM_CARD", "group_room_card", 69), A00("GROUP_ROOM_CREATION", "group_room_creation", 70), A00("GROUP_ROOM_CREATION_ROOMS_CARD_LOBBY", "group_room_creation_rooms_card_lobby", 71), A00("GROUP_ROOM_INBOX_ON_NATIVE", "group_room_inbox_on_native", 72), A00("GROUP_ROOM_JOINED_CHATS_AND_ROOMS_INBOX", "group_room_joined_chats_and_rooms_inbox", 73), A00("GROUP_ROOM_JOINED_CHATS_AND_ROOMS_INBOX_SEE_ALL", "group_room_joined_chats_and_rooms_inbox_see_all", 74), A00("GROUP_ROOM_JOINED_CHATS_AND_ROOMS_TRAY", "group_room_joined_chats_and_rooms_tray", 75), A00("GROUP_ROOM_LIST_VIEW", "group_room_list_view", 76), A00("GROUP_ROOM_LIST_VIEW_ROOMS_CARD_LOBBY", "group_room_list_view_rooms_card_lobby", 77), A00("GROUP_ROOM_LIST_VIEW_SEE_ALL", "group_room_list_view_see_all", 78), A00("GROUP_ROOM_LIST_VIEW_SEE_ALL_ROOMS_CARD_LOBBY", "group_room_list_view_see_all_rooms_card_lobby", 79), A00("GROUP_ROOM_NOTIF", "group_room_notif", 80)}, 0, fopArr, 54, 27);
        FOP fopA00 = A00("GROUP_ROOM_PIN_ROOM_SUBSCRIPTION", "group_room_pin_room_subscription", 81);
        FOP fopA002 = A00("GROUP_ROOM_VALUE_PROP_EDU_QP", "group_room_value_prop_edu_qp", 82);
        FOP fopA003 = A00("GROUP_ROOMS_LIVE_AUDIO_DEPRECATION_QP_CARD", "group_rooms_live_audio_deprecation_qp_card", 83);
        FOP fopA004 = A00("GROUP_ROOMS_LIVE_AUDIO_DEPRECATION_QP_NOTIF", "group_rooms_live_audio_deprecation_qp_notif", 84);
        FOP fopA005 = A00("GROUP_ROOMS_LIVE_AUDIO_QP_ADMINS", "group_rooms_live_audio_qp_admins", 85);
        FOP fopA006 = A00("GROUP_ROOMS_LIVE_AUDIO_QP_CREATORS", "group_rooms_live_audio_qp_creators", 86);
        FOP fopA007 = A00("GROUP_ROOMS_LIVE_AUDIO_QP_LISTENERS", "group_rooms_live_audio_qp_listeners", 87);
        FOP fopA008 = A00("GROUP_ROOMS_MEET_AND_GREET_NOTIF", "group_rooms_meet_and_greet_notif", 88);
        FOP fopA009 = A00("GROUP_ROOMS_MEET_AND_GREET_QP", "group_rooms_meet_and_greet_qp", 89);
        FOP fopA0010 = A00("GROUP_ROOMS_TAB", "group_rooms_tab", 90);
        FOP fopA0011 = A00("GROUP_ROOMS_TAB_ROOMS_CARD_LOBBY", "group_rooms_tab_rooms_card_lobby", 91);
        FOP fopA0012 = A00("GROUP_ROOMS_TRAY_HIGHLIGHT_UNIT", "group_rooms_tray_highlight_unit", 92);
        FOP fopA0013 = A00("GROUP_ROOMS_VALUE_PROP_EDU_NOTIF", "group_rooms_value_prop_edu_notif", 93);
        FOP fopA0014 = A00("GROUP_ROOMS_VERTICAL_TARGETING_NOTIF", "group_rooms_vertical_targeting_notif", 94);
        FOP fopA0015 = A00("GROUP_TOPIC_DEEP_DIVE_ROOMS_AND_CHATS_TRAY", "group_topic_deep_dive_rooms_and_chats_tray", 95);
        FOP fopA0016 = A00("GROUPS_JOINABLE_VIDEO_CHAT_FRIEND_JOINED", "groups_joinable_video_chat_friend_joined", 96);
        FOP fopA0017 = A00("GROUPS_JOINABLE_VIDEO_CHAT_REMINDER", "groups_joinable_video_chat_reminder", 97);
        FOP fopA0018 = A00("GROUPS_NAV_SURFACE", "groups_nav_surface", 98);
        FOP fopA0019 = A00("GROUPS_NEW_JOINABLE_VIDEO_CHAT", "groups_new_joinable_video_chat", 99);
        FOP fopA0020 = A00("GVC_END_CALL", "gvc_end_call", 100);
        FOP fopA0021 = A00("HAPPENING_NOW", "happening_now", 101);
        FOP fopA0022 = A00("IG_CREATION_FLOW", "ig_creation_flow", 102);
        FOP fopA0023 = A00("IG_DIRECT_TAB", "ig_direct_tab", 103);
        FOP fopA0024 = A00("IG_DIRECT_TAB_ROOM_LIST", "ig_direct_tab_room_list", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        FOP fopA0025 = A00("IG_INCOMING_CALL", "ig_incoming_call", 105);
        FOP fopA0026 = A00("IG_SCHEDULED_ROOM_REMINDER_NOTIFICATION", "ig_scheduled_room_reminder_notification", 106);
        FOP fopA0027 = A00("IN_LOBBY", "in_lobby", 107);
        System.arraycopy(new FOP[]{fopA00, fopA002, fopA003, fopA004, fopA005, fopA006, fopA007, fopA008, fopA009, fopA0010, fopA0011, fopA0012, fopA0013, fopA0014, fopA0015, fopA0016, fopA0017, fopA0018, fopA0019, fopA0020, fopA0021, fopA0022, fopA0023, fopA0024, fopA0025, fopA0026, fopA0027}, 0, fopArr, 81, 27);
        A02 = fopA0027;
        FOP fopA0028 = A00("IN_THREAD", "in_thread", MinidumpReader.MODULE_FULL_SIZE);
        FOP fopA0029 = A00("IN_THREAD_TOP_BAR", "in_thread_top_bar", 109);
        A03 = fopA0029;
        FOP fopA0030 = A00("INBOX_NEW", "inbox_new", 110);
        FOP fopA0031 = A00("INBOX_OLD", "inbox_old", 111);
        FOP fopA0032 = A00("INBOX_TRAY", "inbox_tray", 112);
        A01 = fopA0032;
        System.arraycopy(new FOP[]{fopA0028, fopA0029, fopA0030, fopA0031, fopA0032, A00("INLINE_COMPOSER", "inline_composer", 113), A00("JVC_CHAT_REMINDER", "jvc_chat_reminder", 114), A00("JVC_CREATOR_JOINED", "jvc_creator_joined", 115), A00("JVC_EMPTY_ROOM", "jvc_empty_room", 116), A00("JVC_FRIEND_JOINED", "jvc_friend_joined", 117), A00("JVC_INVITED", "jvc_invited", 118), A00("JVC_NOW_ROOM_CREATOR_REMINDER", "jvc_now_room_creator_reminder", 119), A00("JVC_RSVP", "jvc_rsvp", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), A00("LIVE_PUBLISHER_BAR", "live_publisher_bar", 121), A00("LOUNGE", "lounge", 122), A00("MANAGEMENT", "management", 123), A00("MARKETING", "promo", 124), A00("MESSAGE_COMPOSER", "message_composer", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), A00("MORE_AUDIO_ORION_TAB", "more_audio_orion_tab", 126), A00("NEW_AUDIO_CALL", "new_audio_call", StringTreeSet.OFFSET_BASE_ENCODING), A00("NEW_VIDEO_CALL", "new_video_call", 128), A00("PEOPLE_TAB", "people_tab", 129), A00("PREVIOUS_CALLS", "previous_calls", 130), A00("PROFILE_SETTING", "profile_setting", 131), A00("PROFILE_TIMELINE", "profile_timeline", 132), A00("ROOM_END_CALL", "room_end_call", 133), A00("ROOM_PROMOTION_UNIT", "room_promotion_unit", 134)}, 0, fopArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        FOP fopA0033 = A00("ROOM_PUBLISHER_BAR", "room_publisher_bar", 135);
        FOP fopA0034 = A00("ROOM_TO_TALK", "room_to_talk", 136);
        FOP fopA0035 = A00("SELF_ROOM_CARD", "self_room_card", 137);
        FOP fopA0036 = A00("TEST", "test", 138);
        FOP fopA0037 = A00("THREAD_TITLE", "thread_title", 139);
        FOP fopA0038 = A00("TOP_FRIENDS_BIRTHDAY_NOTIFICATION", "top_friends_birthday_notification", 140);
        FOP fopA0039 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 141);
        FOP fopA0040 = A00("UNKNOWN_NOTIF", "unknown_notif", 142);
        FOP fopA0041 = A00("WATCH_TOGETHER", "watch_together", 143);
        FOP fopA0042 = A00("WEB_CHROME_EXTENSION", "web_chrome_extension", 144);
        FOP fopA0043 = A00("WHATSAPP", "whatsapp", 145);
        A04 = fopA0043;
        System.arraycopy(new FOP[]{fopA0033, fopA0034, fopA0035, fopA0036, fopA0037, fopA0038, fopA0039, fopA0040, fopA0041, fopA0042, fopA0043, new FOP("XMA", 146, "XMA")}, 0, fopArr, 135, 12);
        A00 = fopArr;
    }

    public FOP(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static FOP A00(String str, String str2, int i) {
        return new FOP(str, i, str2);
    }

    public static FOP valueOf(String str) {
        return (FOP) Enum.valueOf(FOP.class, str);
    }

    public static FOP[] values() {
        return (FOP[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
