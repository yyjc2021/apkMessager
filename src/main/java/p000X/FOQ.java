package p000X;

import com.facebook.privacy.e2ee.EncryptedBlob;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOQ implements AnonymousClass088 {
    public static final /* synthetic */ FOQ[] A00;
    public static final FOQ A01;
    public static final FOQ A02;
    public static final FOQ A03;
    public static final FOQ A04;
    public static final FOQ A05;
    public final String mValue;

    static {
        FOQ foqA00 = A00("AC_EVENTS_AC_EDIT_OPTIONS_SHEET", "ac_events_ac_edit_options_sheet", 0);
        FOQ foqA002 = A00("AC_EVENTS_CREATE_UPDATE_DETAILS_SHEET", "ac_events_create_update_details_sheet", 1);
        FOQ foqA003 = A00("AUDIO_CHANNEL_BLOCKEE_WARNING", "audio_channel_blockee_warning", 2);
        FOQ foqA004 = A00("AUDIO_CHANNEL_BLOCKER_WARNING", "audio_channel_blocker_warning", 3);
        FOQ foqA005 = A00("AUDIO_CHANNEL_CREATION_EDUCATION_SHEET", "audio_channel_creation_education_sheet", 4);
        FOQ foqA006 = A00("AUDIO_CHANNEL_CREATION_MAIN_SHEET", "audio_channel_creation_main_sheet", 5);
        FOQ foqA007 = A00("AUDIO_CHANNEL_INVITE_DIALOG", "audio_channel_invite_dialog", 6);
        FOQ foqA008 = A00("AUDIO_CHANNEL_LOBBY", "audio_channel_lobby", 7);
        FOQ foqA009 = A00("AUDIO_CHANNEL_LOBBY_SHARING", "audio_channel_lobby_sharing", 8);
        FOQ foqA0010 = A00("AUDIO_CHANNEL_LOBBY_SHARING_COMPOSER", "audio_channel_lobby_sharing_composer", 9);
        FOQ foqA0011 = A00("CALLS_TAB_LINKS_MANAGEMENT_SHEET", "calls_tab_links_management_sheet", 10);
        FOQ foqA0012 = A00("COMMUNITY_MESSAGING_CREATE_ROOM_SHEET", "cm_create_room_sheet", 11);
        FOQ foqA0013 = A00("COMMUNITY_MESSAGING_JOIN_OR_DECLINE_SHEET", "cm_join_or_decline_sheet", 12);
        FOQ foqA0014 = A00("COMMUNITY_MESSAGING_ROOM_CREATION_MAIN_SHEET", "cm_creation_main_sheet", 13);
        FOQ foqA0015 = A00("COMMUNITY_MESSAGING_ROOM_JOINER_SHEET", "cm_room_joiner_sheet", 14);
        FOQ foqA0016 = A00("COMMUNITY_MESSAGING_ROOM_JOINER_SHEET_NULL_STATE", "cm_room_joiner_sheet_null_state", 15);
        FOQ foqA0017 = A00("COMMUNITY_MESSAGING_ROOM_LOBBY_SHEET", "cm_room_lobby_sheet", 16);
        FOQ foqA0018 = A00("COMMUNITY_MESSAGING_ROOM_SHARE_SHEET", "cm_room_share_sheet", 17);
        FOQ foqA0019 = A00("COMMUNITY_MESSAGING_SELECT_CHAT_OR_ROOM_TO_CREATE_SHEET", "cm_select_chat_or_room_to_create_sheet", 18);
        FOQ foqA0020 = A00("CREATE_CHANNEL_TYPE_MENU", "create_channel_type_menu", 19);
        FOQ foqA0021 = A00("END_CALL_PROMO_SCHEDULE", "end_call_promo_schedule", 20);
        FOQ foqA0022 = A00("END_CALL_PROMO_SEND_LINK", "end_call_promo_send_link", 21);
        FOQ foqA0023 = A00("END_CALL_XMA_SCHEDULE", "end_call_xma_schedule", 22);
        FOQ foqA0024 = A00("END_CALL_XMA_SEND_LINK", "end_call_xma_send_link", 23);
        FOQ foqA0025 = A00("END_ROOM_DIALOG", "end_room_dialog", 24);
        FOQ foqA0026 = A00("GROUP_ENTITY_MENU", "group_entity_menu", 25);
        FOQ foqA0027 = A00("IN_THREAD_CHAT_SHEET", "in_thread_chat_sheet", 26);
        FOQ foqA0028 = A00("LOBBY_CALL_SHEET", "lobby_call_sheet", 27);
        A01 = foqA0028;
        FOQ foqA0029 = A00("LOBBY_CALL_SHEET_SHARE_EXTENSION", "lobby_call_sheet_share_extension", 28);
        FOQ foqA0030 = A00("MESSENGER_PROFILE_SETTING_SHEET", "messenger_profile_setting_sheet", 29);
        FOQ foqA0031 = A00("OS_SHARE_SHEET", "os_share_sheet", 30);
        A02 = foqA0031;
        FOQ foqA0032 = A00("ROOM_ACCOUNT_CLIENT_LINK_LOGIN_SHEET", "room_account_client_link_login_sheet", 31);
        FOQ foqA0033 = A00("ROOM_ACCOUNT_CLIENT_LINK_MAIN_SHEET", "room_account_client_link_main_sheet", 32);
        FOQ foqA0034 = A00("ROOM_ACCOUNT_CLIENT_LINK_REDIRECT_SHEET", "room_account_client_link_redirect_sheet", 33);
        FOQ foqA0035 = A00("ROOM_ACCOUNT_LINK_LOGIN_SHEET", "room_account_link_login_sheet", 34);
        FOQ foqA0036 = A00("ROOM_ACCOUNT_LINK_MAIN_SHEET", "room_account_link_main_sheet", 35);
        FOQ foqA0037 = A00("ROOM_ACCOUNT_LINK_REDIRECT_SHEET", "room_account_link_redirect_sheet", 36);
        FOQ foqA0038 = A00("ROOM_ARCHIVE_OVERVIEW_SHEET", "room_archive_overview_sheet", 37);
        FOQ foqA0039 = A00("ROOM_ARCHIVE_SPECIFIC_ROOM_SHEET", "room_archive_specific_room_sheet", 38);
        FOQ foqA0040 = A00("ROOM_BROADCAST_FLOW_SHEET", "room_bcf_sheet", 39);
        A03 = foqA0040;
        FOQ foqA0041 = A00("ROOM_CALL_SHEET", "room_call_sheet", 40);
        FOQ foqA0042 = A00("ROOM_CAMERA_PREVIEW_SHEET", "room_camera_preview_sheet", 41);
        FOQ foqA0043 = A00("ROOM_CHOOSE_STYLE_SHEET", "room_choose_style_sheet", 42);
        FOQ foqA0044 = A00("ROOM_CREATE_IN_THREAD_SHEET", "room_create_in_thread_sheet", 43);
        FOQ foqA0045 = A00("ROOM_CREATION_MAIN_SHEET", "room_creation_main_sheet", 44);
        FOQ foqA0046 = A00("ROOM_EDIT_SHEET", "room_edit_sheet", 45);
        FOQ foqA0047 = A00("ROOM_EMOJI_ADDING_SHEET", "room_emoji_adding_sheet", 46);
        FOQ foqA0048 = A00("ROOM_EMPTY_FRIEND_ROOM_CARD_SHEET", "room_empty_friend_room_card_sheet", 47);
        FOQ foqA0049 = A00("ROOM_EMPTY_GROUP_ROOM_CARD_SHEET", "room_empty_group_room_card_sheet", 48);
        FOQ foqA0050 = A00("ROOM_EMPTY_THREAD_ROOM_CARD_SHEET", "room_empty_thread_room_card_sheet", 49);
        FOQ foqA0051 = A00("ROOM_ENCRYPTION_INELIGIBLE_MENU_SHEET", "room_encryption_ineligible_menu_sheet", 50);
        FOQ foqA0052 = A00("ROOM_ENCRYPTION_MENU_SHEET", "room_encryption_menu_sheet", 51);
        FOQ foqA0053 = A00("ROOM_EXPIRATION_SETTING_SHEET", "room_expiration_setting_sheet", 52);
        FOQ foqA0054 = A00("ROOM_GROUP_HASHTAG_SETTING_SHEET", "room_group_hashtag_setting_sheet", 53);
        FOQ foqA0055 = A00("ROOM_HAPPY_HOUR_EDU_SHEET", "room_happy_hour_edu_sheet", 54);
        FOQ foqA0056 = A00("ROOM_HOME_SECONDARY_ACTIONS_SHEET", "room_home_secondary_actions_sheet", 55);
        FOQ foqA0057 = A00("ROOM_HOME_SHEET", "room_home_sheet", 56);
        FOQ foqA0058 = A00("ROOM_HUDDLE_AUDIENCE_SHEET", "room_huddle_audience_sheet", 57);
        FOQ foqA0059 = A00("ROOM_HUDDLE_TILE_LIVE_SHEET", "room_huddle_tile_live_sheet", 58);
        FOQ foqA0060 = A00("ROOM_HUDDLE_TILE_RECORDED_SHEET", "room_huddle_tile_recorded_sheet", 59);
        FOQ foqA0061 = A00("ROOM_HUDDLE_TILE_SCHEDULED_SHEET", "room_huddle_tile_scheduled_sheet", 60);
        FOQ foqA0062 = A00("ROOM_IN_CALL_DRAWER_FEEDBACK_SHEET", "room_in_call_drawer_feedback_sheet", 61);
        FOQ foqA0063 = A00("ROOM_IN_CALL_DRAWER_INVITE_PEOPLE_SHEET", "room_in_call_drawer_invite_people_sheet", 62);
        FOQ foqA0064 = A00("ROOM_IN_CALL_DRAWER_MAIN_SHEET", "room_in_call_drawer_main_sheet", 63);
        FOQ foqA0065 = A00("ROOM_IN_CALL_DRAWER_PEOPLE_SHEET", "room_in_call_drawer_people_sheet", 64);
        FOQ foqA0066 = A00("ROOM_IN_CALL_DRAWER_WAITING_TO_JOIN_SHEET", "room_in_call_drawer_waiting_to_join_sheet", 65);
        FOQ foqA0067 = A00("ROOM_IN_CALL_PEOPLE_MANAGEMENT_SHEET", "room_in_call_people_management_sheet", 66);
        FOQ foqA0068 = A00("ROOM_IN_CALL_SETTING_SHEET", "room_in_call_setting_sheet", 67);
        FOQ foqA0069 = A00("ROOM_IN_THREAD_QP_SHEET", "room_in_thread_qp_sheet", 68);
        FOQ foqA0070 = A00("ROOM_INVITE_CONFORMATION_SHEET", "room_invite_conformation_sheet", 69);
        FOQ foqA0071 = A00("ROOM_INVITE_FRIENDS_SHEET", "room_invite_friends_sheet", 70);
        FOQ foqA0072 = A00("ROOM_JOIN_PERMISSIONS_SHEET", "room_join_permissions_sheet", 71);
        FOQ foqA0073 = A00("ROOM_JOIN_SHEET", "room_join_sheet", 72);
        FOQ foqA0074 = A00("ROOM_JOINER_SHEET", "room_joiner_sheet", 73);
        FOQ foqA0075 = A00("ROOM_LEARN_HOW_SHEET", "room_learn_how_sheet", 74);
        FOQ foqA0076 = A00("ROOM_LINK_COPY_SHEET", "room_link_copy_sheet", 75);
        FOQ foqA0077 = A00("ROOM_LINK_SHARE_SETTINGS_SHEET", "room_link_share_settings_sheet", 76);
        FOQ foqA0078 = A00("ROOM_LIST_MENU_SHEET", "room_list_menu_sheet", 77);
        FOQ foqA0079 = A00("ROOM_LIST_SHEET", "room_list_sheet", 78);
        FOQ foqA0080 = A00("ROOM_LIVE_AUDIO_CREATION_SHEET", "live_audio_creation_sheet", 79);
        FOQ foqA0081 = A00("ROOM_LIVE_AUDIO_DEPRECATION_SHEET", "room_live_audio_deprecation_sheet", 80);
        FOQ foqA0082 = A00("ROOM_LOBBY_SHEET", "room_lobby_sheet", 81);
        FOQ foqA0083 = A00("ROOM_MANAGEMENT_SHEET", "room_management_sheet", 82);
        FOQ foqA0084 = A00("ROOM_MENU_ACTIONS_SHEET", "room_menu_actions_sheet", 83);
        FOQ foqA0085 = A00("ROOM_MESSAGE_TO_INVITE_FRIENDS_SHEET", "room_message_to_invite_friends_sheet", 84);
        FOQ foqA0086 = A00("ROOM_NAME_ADDING_SHEET", "room_name_adding_sheet", 85);
        FOQ foqA0087 = A00("ROOM_NAME_CHOOSING_SHEET", "room_name_choosing_sheet", 86);
        FOQ foqA0088 = A00("ROOM_NAME_EDITING_SHEET", "room_name_editing_sheet", 87);
        FOQ foqA0089 = A00("ROOM_PIP_SHEET", "room_pip_sheet", 88);
        A04 = foqA0089;
        FOQ foqA0090 = A00("ROOM_PRIVACY_SETTING_SHEET", "room_privacy_setting_sheet", 89);
        FOQ foqA0091 = A00("ROOM_PRIVATE_AUDIO_CREATION_SHEET", "room_private_audio_creation_sheet", 90);
        FOQ foqA0092 = A00("ROOM_PROMOTION_UNIT_NUX_SHEET", "room_promotion_unit_nux_sheet", 91);
        FOQ foqA0093 = A00("ROOM_REPEAT_SETTING_SHEET", "room_repeat_setting_sheet", 92);
        FOQ foqA0094 = A00("ROOM_SAY_HI_SHEET", "room_say_hi_sheet", 93);
        FOQ foqA0095 = A00("ROOM_SCHEDULE_TIME_PICKER_SHEET", "room_schedule_time_picker_sheet", 94);
        FOQ foqA0096 = A00("ROOM_SCREEN_SHARING_SHEET", "room_screen_sharing_sheet", 95);
        FOQ foqA0097 = A00("ROOM_SETTING_SHEET", "room_setting_sheet", 96);
        FOQ foqA0098 = A00("ROOM_SIMPLIFIED_CREATION_EDIT_SHEET", "room_simplified_creation_edit_sheet", 97);
        FOQ foqA0099 = A00("ROOM_STATUS_BAR_BANNER_SHEET", "room_status_bar_banner_sheet", 98);
        A05 = foqA0099;
        FOQ foqA00100 = A00("ROOM_THREAD_LIST_QP_SHEET", "room_thread_list_qp_sheet", 99);
        FOQ foqA00101 = A00("ROOM_TIME_SETTING_SHEET", "room_time_setting_sheet", 100);
        FOQ foqA00102 = A00("ROOM_TOPIC_SELECTION_SHEET", "room_topic_selection_sheet", 101);
        FOQ foqA00103 = A00("ROOM_TYPE_CREATION_SHEET", "room_type_creation_sheet", 102);
        FOQ foqA00104 = A00("ROOM_TYPE_CREATION_SHEET_WITH_LIVE_TOGGLE", "room_type_creation_sheet_with_live_toggle", 103);
        FOQ foqA00105 = A00("ROOM_UPDATE_APP_FOR_E2EE_SHEET", "room_update_app_for_e2ee_sheet", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        FOQ foqA00106 = A00("ROOM_UPDATE_SCREEN_SHARING_SHEET", "room_update_screen_sharing_sheet", 105);
        FOQ foqA00107 = A00("ROOM_UPDATING_MAIN_SHEET", "room_updating_main_sheet", 106);
        FOQ[] foqArr = new FOQ[107];
        System.arraycopy(new FOQ[]{foqA00, foqA002, foqA003, foqA004, foqA005, foqA006, foqA007, foqA008, foqA009, foqA0010, foqA0011, foqA0012, foqA0013, foqA0014, foqA0015, foqA0016, foqA0017, foqA0018, foqA0019, foqA0020, foqA0021, foqA0022, foqA0023, foqA0024, foqA0025, foqA0026, foqA0027}, 0, foqArr, 0, 27);
        System.arraycopy(new FOQ[]{foqA0028, foqA0029, foqA0030, foqA0031, foqA0032, foqA0033, foqA0034, foqA0035, foqA0036, foqA0037, foqA0038, foqA0039, foqA0040, foqA0041, foqA0042, foqA0043, foqA0044, foqA0045, foqA0046, foqA0047, foqA0048, foqA0049, foqA0050, foqA0051, foqA0052, foqA0053, foqA0054}, 0, foqArr, 27, 27);
        System.arraycopy(new FOQ[]{foqA0055, foqA0056, foqA0057, foqA0058, foqA0059, foqA0060, foqA0061, foqA0062, foqA0063, foqA0064, foqA0065, foqA0066, foqA0067, foqA0068, foqA0069, foqA0070, foqA0071, foqA0072, foqA0073, foqA0074, foqA0075, foqA0076, foqA0077, foqA0078, foqA0079, foqA0080, foqA0081}, 0, foqArr, 54, 27);
        System.arraycopy(new FOQ[]{foqA0082, foqA0083, foqA0084, foqA0085, foqA0086, foqA0087, foqA0088, foqA0089, foqA0090, foqA0091, foqA0092, foqA0093, foqA0094, foqA0095, foqA0096, foqA0097, foqA0098, foqA0099, foqA00100, foqA00101, foqA00102, foqA00103, foqA00104, foqA00105, foqA00106, foqA00107}, 0, foqArr, 81, 26);
        A00 = foqArr;
    }

    public FOQ(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static FOQ A00(String str, String str2, int i) {
        return new FOQ(str, i, str2);
    }

    public static FOQ valueOf(String str) {
        return (FOQ) Enum.valueOf(FOQ.class, str);
    }

    public static FOQ[] values() {
        return (FOQ[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
