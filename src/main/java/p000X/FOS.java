package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOS implements AnonymousClass088 {
    public static final /* synthetic */ FOS[] A00;
    public static final FOS A01;
    public static final FOS A02;
    public static final FOS A03;
    public static final FOS A04;
    public static final FOS A05;
    public static final FOS A06;
    public static final FOS A07;
    public static final FOS A08;
    public static final FOS A09;
    public static final FOS A0A;
    public static final FOS A0B;
    public static final FOS A0C;
    public static final FOS A0D;
    public static final FOS A0E;
    public static final FOS A0F;
    public static final FOS A0G;
    public static final FOS A0H;
    public final String mValue;

    static {
        FOS fosA00 = A00("ALL", "all", 0);
        FOS fosA002 = A00("ARCHIVE_SETTING", "archive_setting", 1);
        FOS fosA003 = A00("AUDIO_CALL", "audio_call", 2);
        FOS fosA004 = A00("AUDIO_CALL_ICON", "audio_call_icon", 3);
        FOS fosA005 = A00("BACK", "back", 4);
        A01 = fosA005;
        FOS fosA006 = A00("BIRTHDAY_STORY_CALL_CANCEL", "birthday_story_call_cancel", 5);
        FOS fosA007 = A00("BIRTHDAY_STORY_CALL_CONFIRM", "birthday_story_call_confirm", 6);
        FOS fosA008 = A00("BIRTHDAY_STORY_COMPOSER", "birthday_story_composer", 7);
        FOS fosA009 = A00("BIRTHDAY_STORY_VIDEO_CALL", "birthday_story_video_call", 8);
        FOS fosA0010 = A00("CAMERA_PREVIEW", "camera_preview", 9);
        FOS fosA0011 = A00("CANCEL", "cancel", 10);
        A02 = fosA0011;
        FOS fosA0012 = A00("CANCEL_END_ROOM", "cancel_end_room", 11);
        FOS fosA0013 = A00("CANCEL_GUESTS_REMOVED", "cancel_guests_removed", 12);
        FOS fosA0014 = A00("CANCEL_UNLOCK", "cancel_unlock", 13);
        FOS fosA0015 = A00("CLIENT_LINK_START", "client_link_start", 14);
        FOS fosA0016 = A00("CLOSE_ENCRYPT_DIALOG", "close_encrypt_dialog", 15);
        FOS fosA0017 = A00("COPY_LINK", "copy_link", 16);
        A03 = fosA0017;
        FOS fosA0018 = A00("CREATE", "create", 17);
        FOS fosA0019 = A00("CREATE_AND_JOIN", "create_and_join", 18);
        FOS fosA0020 = A00("CREATOR_LOBBY_INVITED_CELL_MESSAGE", "creator_lobby_invited_cell_message", 19);
        FOS fosA0021 = A00("CUSTOM_MESSAGE", "custom_message", 20);
        A04 = fosA0021;
        FOS fosA0022 = A00("CUSTOMIZE", "customize", 21);
        FOS fosA0023 = A00("CUSTOMIZE_ROOM_NAME_EMOJI", "customize_room_name_emoji", 22);
        FOS fosA0024 = A00("DO_NOT_SHOW_AGAIN", "do_not_show_again", 23);
        FOS fosA0025 = A00("DONE", "done", 24);
        A05 = fosA0025;
        FOS fosA0026 = A00("EDIT_JOIN_PERMISSIONS", "edit_join_permissions", 25);
        FOS fosA0027 = A00("EDIT_ROOM_ACTIVITY", "edit_room_activity", 26);
        FOS fosA0028 = A00("END_RECURRING_SERIES", "end_recurring_series", 27);
        FOS fosA0029 = A00("END_ROOM", "end_room", 28);
        FOS fosA0030 = A00("END_ROOM_INTENT", "end_room_intent", 29);
        FOS fosA0031 = A00("EXIT", "exit", 30);
        A06 = fosA0031;
        FOS fosA0032 = A00("EXPAND", "expand", 31);
        FOS fosA0033 = A00("FRIEND_SELECTOR_INVITE", "friend_selector_invite", 32);
        FOS fosA0034 = A00("GROUP", "group", 33);
        FOS fosA0035 = A00("GVC", "gvc", 34);
        FOS fosA0036 = A00("HANG_UP", "hang_up", 35);
        A07 = fosA0036;
        FOS fosA0037 = A00("INDIVIDUAL", "individual", 36);
        A08 = fosA0037;
        FOS fosA0038 = A00("INTEREST", "interest", 37);
        FOS fosA0039 = A00("INVITE", "invite", 38);
        FOS fosA0040 = A00("INVITE_FRIENDS", "invite_friends", 39);
        FOS fosA0041 = A00("JOIN", "join", 40);
        FOS fosA0042 = A00("JOIN_PERMISSIONS_ALL_FRIENDS", "join_permissions_all_friends", 41);
        FOS fosA0043 = A00("JOIN_PERMISSIONS_ANYONE", "join_permissions_anyone", 42);
        FOS fosA0044 = A00("JOIN_PERMISSIONS_NONE", "join_permissions_none", 43);
        FOS fosA0045 = A00("JOIN_PERMISSIONS_ONLY_INVITED_FRIENDS", "join_permissions_only_invited_friends", 44);
        FOS fosA0046 = A00("JOIN_UNSUPPORTED_E2EE", "join_unsupported_e2ee", 45);
        FOS fosA0047 = A00("JOIN_ZR", "join_zr", 46);
        FOS fosA0048 = A00("JOINER_LOBBY_MESSAGE", "joiner_lobby_message", 47);
        FOS fosA0049 = A00("LEARN_MORE_CREATE_ROOM", "learn_more_create_room", 48);
        FOS fosA0050 = A00("LEARN_MORE_MENU", "learn_more_menu", 49);
        FOS fosA0051 = A00("LINK", "link", 50);
        FOS fosA0052 = A00("MANAGE", "manage", 51);
        FOS fosA0053 = A00("MANAGE_ARCHIVE", "manage_archive", 52);
        FOS fosA0054 = A00("MESSENGER_IN_THREAD_QP", "messenger_in_thread_qp", 53);
        FOS fosA0055 = A00("MESSENGER_THREAD_LIST_QP", "messenger_thread_list_qp", 54);
        FOS fosA0056 = A00("MORE", "more", 55);
        FOS fosA0057 = A00("MUTE", "mute", 56);
        FOS fosA0058 = A00("MUTE_ALL", "mute_all", 57);
        FOS fosA0059 = A00("NEXT", "next", 58);
        FOS fosA0060 = A00("OFF", "off", 59);
        FOS fosA0061 = A00("OK", "ok", 60);
        FOS fosA0062 = A00("ON", "on", 61);
        FOS fosA0063 = A00("OPEN_ENCRYPT_DIALOG", "open_encrypt_dialog", 62);
        FOS fosA0064 = A00("OPEN_ENCRYPTION_INELIGIBLE_DIALOG", "open_encryption_ineligible_dialog", 63);
        FOS fosA0065 = A00("OPEN_MESSAGING_THREAD", "open_messaging_thread", 64);
        FOS fosA0066 = A00("OPEN_SETTING_PAGE", "open_setting_page", 65);
        FOS fosA0067 = A00("PROMOTION_UNIT", "promotion_unit", 66);
        FOS fosA0068 = A00("PROMOTION_UNIT_CREATE_ROOM", "create_room", 67);
        FOS fosA0069 = A00("PROMOTION_UNIT_DISMISS", "dismiss", 68);
        FOS fosA0070 = A00("PROMOTION_UNIT_GROUP_SETTINGS", "group_settings", 69);
        FOS fosA0071 = A00("PROMOTION_UNIT_INTERESTED", "qp_interested", 70);
        FOS fosA0072 = A00("PROMOTION_UNIT_LEARN_MORE", "learn_more", 71);
        FOS fosA0073 = A00("PROMOTION_UNIT_SEE_ROOMS", "see_rooms", 72);
        FOS fosA0074 = A00("RECREATE", "recreate", 73);
        FOS fosA0075 = A00("RECURRING_ROOM_REPEAT_DAILY", "recurring_room_repeat_daily", 74);
        FOS fosA0076 = A00("RECURRING_ROOM_REPEAT_MONTHLY", "recurring_room_repeat_monthly", 75);
        FOS fosA0077 = A00("RECURRING_ROOM_REPEAT_NEVER", "recurring_room_repeat_never", 76);
        FOS fosA0078 = A00("RECURRING_ROOM_REPEAT_WEEKLY", "recurring_room_repeat_weekly", 77);
        FOS fosA0079 = A00("REPORT_BUG", "report_bug", 78);
        FOS fosA0080 = A00("REPORT_ROOM", "report_room", 79);
        FOS fosA0081 = A00("ROOMS", "rooms", 80);
        FOS fosA0082 = A00("ROOMS_CALL_ICON", "rooms_call_icon", 81);
        FOS fosA0083 = A00("ROOMS_SCHEDULED", "rooms_scheduled", 82);
        A09 = fosA0083;
        FOS fosA0084 = A00("SCHEDULE_FOR_LATER", "schedule_for_later", 83);
        FOS fosA0085 = A00("SCHEDULE_ROOM", "schedule_room", 84);
        FOS fosA0086 = A00("SEARCH_BAR", "search_bar", 85);
        A0A = fosA0086;
        FOS fosA0087 = A00("SEARCH_BAR_CANCEL", "search_bar_cancel", 86);
        A0B = fosA0087;
        FOS fosA0088 = A00("SELECT_PARTICIPANT", "select_participant", 87);
        FOS fosA0089 = A00("SEND_LINK", "send_link", 88);
        FOS fosA0090 = A00("SEND_MESSAGE", "send_message", 89);
        FOS fosA0091 = A00("SETTING", "setting", 90);
        FOS fosA0092 = A00("SHARE_EXTERNAL", "share_external", 91);
        A0C = fosA0092;
        FOS fosA0093 = A00("SHARE_FB_FRIENDS", "share_fb_friends", 92);
        A0D = fosA0093;
        FOS fosA0094 = A00("SHARE_SEND_AS_MESSAGE", "share_send_as_message", 93);
        A0E = fosA0094;
        FOS fosA0095 = A00("SHARE_TO_NEWSFEED", "share_to_newsfeed", 94);
        FOS fosA0096 = A00("SHARE_VIA_OS_SHEET", "share_via_os_sheet", 95);
        FOS fosA0097 = A00("TEMPLATE_ALL_FRIENDS", "template_all_friends", 96);
        FOS fosA0098 = A00("TEMPLATE_QUICK_LINK", "template_quick_link", 97);
        FOS fosA0099 = A00("TEMPLATE_SCHEDULE_AHEAD", "template_schedule_ahead", 98);
        FOS fosA00100 = A00("TEMPLATE_SPECIFIC_FRIENDS", "template_specific_friends", 99);
        FOS fosA00101 = A00("TIME_PICKER", "time_picker", 100);
        FOS fosA00102 = A00("TRY_IT", "try_it", 101);
        FOS fosA00103 = A00("UNDO", "undo", 102);
        A0F = fosA00103;
        FOS fosA00104 = A00("UNINTEREST", "uninterest", 103);
        FOS fosA00105 = A00("UPDATE", "update", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        FOS fosA00106 = A00("VIDEO_CALL", "video_call", 105);
        FOS fosA00107 = A00("VIDEO_OFF", "video_off", 106);
        A0G = fosA00107;
        FOS fosA00108 = A00("VIDEO_ON", "video_on", 107);
        A0H = fosA00108;
        FOS fosA00109 = A00("VIEW", "view", MinidumpReader.MODULE_FULL_SIZE);
        FOS fosA00110 = A00("VISIBILITY_TOGGLE_TO_ALL_FRIENDS", "visibility_toggle_to_all_friends", 109);
        FOS fosA00111 = A00("VISIBILITY_TOGGLE_TO_INVITED_FRIENDS", "visibility_toggle_to_invited_friends", 110);
        FOS[] fosArr = new FOS[111];
        System.arraycopy(new FOS[]{fosA00, fosA002, fosA003, fosA004, fosA005, fosA006, fosA007, fosA008, fosA009, fosA0010, fosA0011, fosA0012, fosA0013, fosA0014, fosA0015, fosA0016, fosA0017, fosA0018, fosA0019, fosA0020, fosA0021, fosA0022, fosA0023, fosA0024, fosA0025, fosA0026, fosA0027}, 0, fosArr, 0, 27);
        System.arraycopy(new FOS[]{fosA0028, fosA0029, fosA0030, fosA0031, fosA0032, fosA0033, fosA0034, fosA0035, fosA0036, fosA0037, fosA0038, fosA0039, fosA0040, fosA0041, fosA0042, fosA0043, fosA0044, fosA0045, fosA0046, fosA0047, fosA0048, fosA0049, fosA0050, fosA0051, fosA0052, fosA0053, fosA0054}, 0, fosArr, 27, 27);
        System.arraycopy(new FOS[]{fosA0055, fosA0056, fosA0057, fosA0058, fosA0059, fosA0060, fosA0061, fosA0062, fosA0063, fosA0064, fosA0065, fosA0066, fosA0067, fosA0068, fosA0069, fosA0070, fosA0071, fosA0072, fosA0073, fosA0074, fosA0075, fosA0076, fosA0077, fosA0078, fosA0079, fosA0080, fosA0081}, 0, fosArr, 54, 27);
        System.arraycopy(new FOS[]{fosA0082, fosA0083, fosA0084, fosA0085, fosA0086, fosA0087, fosA0088, fosA0089, fosA0090, fosA0091, fosA0092, fosA0093, fosA0094, fosA0095, fosA0096, fosA0097, fosA0098, fosA0099, fosA00100, fosA00101, fosA00102, fosA00103, fosA00104, fosA00105, fosA00106, fosA00107, fosA00108}, 0, fosArr, 81, 27);
        System.arraycopy(new FOS[]{fosA00109, fosA00110, fosA00111}, 0, fosArr, MinidumpReader.MODULE_FULL_SIZE, 3);
        A00 = fosArr;
    }

    public FOS(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static FOS A00(String str, String str2, int i) {
        return new FOS(str, i, str2);
    }

    public static FOS valueOf(String str) {
        return (FOS) Enum.valueOf(FOS.class, str);
    }

    public static FOS[] values() {
        return (FOS[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
