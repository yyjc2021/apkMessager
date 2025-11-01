package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SXt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56831SXt implements AnonymousClass088 {
    public static final /* synthetic */ EnumC56831SXt[] A00;
    public final String mValue;

    static {
        EnumC56831SXt enumC56831SXtA00 = A00("CP_OPT_IN_SETTINGS", "cp_opt_in_settings", 0);
        EnumC56831SXt enumC56831SXtA002 = A00("CP_UPSELL_NAME_MATCH", "cp_upsell_name_match", 1);
        EnumC56831SXt enumC56831SXtA003 = A00("CP_UPSELL_ACCOUNTS_CENTER_CHAINING", "cp_upsell_accounts_center_chaining", 2);
        EnumC56831SXt enumC56831SXtA004 = A00("CP_UPSELL_IG_PROFILE", "cp_upsell_ig_profile", 3);
        EnumC56831SXt enumC56831SXtA005 = A00("CP_UPSELL_IG_STORY_CROSS_POSTING", "cp_upsell_ig_story_cross_posting", 4);
        EnumC56831SXt enumC56831SXtA006 = A00("CP_UPSELL_IS_COMPLETENESS_PROFILE_PICTURE_CHANGE", "cp_upsell_is_completeness_profile_picture_change", 5);
        EnumC56831SXt enumC56831SXtA007 = A00("IG_INTEROP", "ig_interop", 6);
        EnumC56831SXt enumC56831SXtA008 = A00("MESSENGER_INTEROP", "messenger_interop", 7);
        EnumC56831SXt enumC56831SXtA009 = A00("MESSENGER_SETTINGS", "messenger_settings", 8);
        EnumC56831SXt enumC56831SXtA0010 = A00("HARDLINK_MEGAPHONE", "hardlink_megaphone", 9);
        EnumC56831SXt enumC56831SXtA0011 = A00("FACEBOOK_ACCOUNT_RECOVERY", "facebook_account_recovery", 10);
        EnumC56831SXt enumC56831SXtA0012 = A00("FB_AVATAR_POST_EDITOR_CHAINED_UPSELL", "fb_avatar_post_editor_chained_upsell", 11);
        EnumC56831SXt enumC56831SXtA0013 = A00("FB_FRAME_UPSELL", "fb_frame_upsell", 12);
        EnumC56831SXt enumC56831SXtA0014 = A00("FB_FRIENDING_HOME_UPSELL", "fb_friending_home_upsell", 13);
        EnumC56831SXt enumC56831SXtA0015 = A00("FB_FRIENDS_HOME_AC_CROSS_APP_FRIENDING_UPSELL", "fb_friends_home_ac_cross_app_friending_upsell", 14);
        EnumC56831SXt enumC56831SXtA0016 = A00("FB_IG_FEED_CROSS_POSTING_AFTER_POST_CHAINING_UPSELL", "fb_ig_feed_cross_posting_after_post_chaining_upsell", 15);
        EnumC56831SXt enumC56831SXtA0017 = A00("FB_PROFILE_BOTTOM_SHEET_CHAINED", "fb_profile_bottom_sheet_chained", 16);
        EnumC56831SXt enumC56831SXtA0018 = A00("FB_PROFILE_BOTTOM_SHEET_DIRECT", "fb_profile_bottom_sheet_direct", 17);
        EnumC56831SXt enumC56831SXtA0019 = A00("FB_PROFILE_PHOTO_CHANGE_UPSELL", "fb_profile_photo_change_upsell", 18);
        EnumC56831SXt enumC56831SXtA0020 = A00("FB_PROFILE_PHOTO_CHANGE_CHAINED_UPSELL", "fb_profile_photo_change_chained_upsell", 19);
        EnumC56831SXt enumC56831SXtA0021 = A00("FB_PROFILE_PHOTO_CHANGE_IS_COMPLETENESS_UPSELL", "fb_profile_photo_change_is_completeness_upsell", 20);
        EnumC56831SXt enumC56831SXtA0022 = A00("FB_LOG_IN_WITH_PASSWORD", "fb_log_in_with_password", 21);
        EnumC56831SXt enumC56831SXtA0023 = A00("FB_LOG_OUT_UPSELL", "fb_log_out_upsell", 22);
        EnumC56831SXt enumC56831SXtA0024 = A00("FB_NUX_EMPTY_STATE", "fb_nux_empty_state", 23);
        EnumC56831SXt enumC56831SXtA0025 = A00("FB_NUX_QUICK_FRIENDING_SKIP_DIALOG", "fb_nux_quick_friending_skip_dialog", 24);
        EnumC56831SXt enumC56831SXtA0026 = A00("FB_NUX_QUICK_FRIENDING_BANNER", "fb_nux_quick_friending_banner", 25);
        EnumC56831SXt enumC56831SXtA0027 = A00("FB_NUX_SIGN_UP", "fb_nux_sign_up", 26);
        EnumC56831SXt enumC56831SXtA0028 = A00("FB_NUX_SIGN_UP_CHAINED", "fb_nux_sign_up_chained", 27);
        EnumC56831SXt enumC56831SXtA0029 = A00("FB_NUX_SIGN_UP_DIRECT", "fb_nux_sign_up_direct", 28);
        EnumC56831SXt enumC56831SXtA0030 = A00("FB_SELF_PROFILE_QP", "fb_self_profile_qp", 29);
        EnumC56831SXt enumC56831SXtA0031 = A00("FB_AVATAR_EDITOR_UPSELL", "fb_avatar_editor_upsell", 30);
        EnumC56831SXt enumC56831SXtA0032 = A00("FB_AVATAR_POST_EDITOR_UPSELL", "fb_avatar_post_editor_upsell", 31);
        EnumC56831SXt enumC56831SXtA0033 = A00("FB_IG_FEED_SHARE_LATER_THREE_DOTS_MENU", "fb_ig_feed_share_later_three_dots_menu", 32);
        EnumC56831SXt enumC56831SXtA0034 = A00("IG_AVATAR_EDITOR_UPSELL", "ig_avatar_editor_upesll", 33);
        EnumC56831SXt enumC56831SXtA0035 = A00("IG_AVATAR_PRE_EDITOR_CHAINED_UPSELL", "ig_avatar_pre_editor_chained_upsell", 34);
        EnumC56831SXt enumC56831SXtA0036 = A00("IG_AVATAR_POST_EDITOR_CHAINED_UPSELL", "ig_avatar_post_editor_chained_upsell", 35);
        EnumC56831SXt enumC56831SXtA0037 = A00("IG_AVATAR_POST_EDITOR_UPSELL", "ig_avatar_post_editor_upsell", 36);
        EnumC56831SXt enumC56831SXtA0038 = A00("IG_FB_SIGN_UP", "ig_fb_sign_up", 37);
        EnumC56831SXt enumC56831SXtA0039 = A00("IG_SAC_SIGN_UP", "ig_sac_sign_up", 38);
        EnumC56831SXt enumC56831SXtA0040 = A00("IG_DIRECT_MESSAGES_UPSELL", "ig_direct_messages_upsell", 39);
        EnumC56831SXt enumC56831SXtA0041 = A00("IG_IMPORT_FROM_FB_CHAINED_IS_UPSELL", "ig_import_from_fb_chained_is_upsell", 40);
        EnumC56831SXt enumC56831SXtA0042 = A00("IG_IMPORT_FROM_FB_DIRECT_IS_UPSELL", "ig_import_from_fb_direct_is_upsell", 41);
        EnumC56831SXt enumC56831SXtA0043 = A00("IG_IMPORT_FROM_FB_IS_UPSELL", "ig_import_from_fb_is_upsell", 42);
        EnumC56831SXt enumC56831SXtA0044 = A00("IG_PROFILE_PHOTO_CHANGE_UPSELL", "ig_profile_photo_change_upsell", 43);
        EnumC56831SXt enumC56831SXtA0045 = A00("IG_PROFILE_PHOTO_CHANGE_CHAINED_UPSELL", "ig_profile_photo_change_chained_upsell", 44);
        EnumC56831SXt enumC56831SXtA0046 = A00("IG_PROFILE_NAME_CHANGE_UPSELL", "ig_profile_name_change_upsell", 45);
        EnumC56831SXt enumC56831SXtA0047 = A00("IG_PROFILE_PHOTO_CHANGE_IS_COMPLETENESS_UPSELL", "ig_profile_photo_change_is_completeness_upsell", 46);
        EnumC56831SXt enumC56831SXtA0048 = A00("IG_STORY_CROSS_POSTING_UPSELL", "ig_story_cross_posting_upsell", 47);
        EnumC56831SXt enumC56831SXtA0049 = A00("IG_FEED_CROSS_POSTING_UPSELL", "ig_feed_cross_posting_upsell", 48);
        EnumC56831SXt enumC56831SXtA0050 = A00("IG_STORY_LINKED", "ig_story_linked", 49);
        EnumC56831SXt enumC56831SXtA0051 = A00("IG_FB_STORY_CROSS_POSTING_AFTER_SHARE_UPSELL", "ig_fb_story_cross_posting_after_share_upsell", 50);
        EnumC56831SXt enumC56831SXtA0052 = A00("IG_STORY_UNLINKED_SHARE_BUTTON", "ig_story_unlinked_share_button", 51);
        EnumC56831SXt enumC56831SXtA0053 = A00("IG_STORY_UNLINKED_SETUP_BUTTON", "ig_story_unlinked_setup_button", 52);
        EnumC56831SXt enumC56831SXtA0054 = A00("IG_STORY_AUTO_SHARING", "ig_story_auto_sharing", 53);
        EnumC56831SXt enumC56831SXtA0055 = A00("IG_STORY_SELF_VIEW_FACEBOOK_BUTTON", "ig_story_self_view_facebook_button", 54);
        EnumC56831SXt enumC56831SXtA0056 = A00("IG_STORY_CREATION_SHARE_TO_FLOW", "ig_story_creation_share_to_flow", 55);
        EnumC56831SXt enumC56831SXtA0057 = A00("IG_FEED_POST_CREATION_FACEBOOK_TOGGLE", "ig_feed_post_creation_facebook_toggle", 56);
        EnumC56831SXt enumC56831SXtA0058 = A00("IG_EDIT_PROFILE_IMPORT_FROM_FACEBOOK_BUTTON", "ig_edit_profile_import_from_facebook_button", 57);
        EnumC56831SXt enumC56831SXtA0059 = A00("IG_NUX_FIND_FACEBOOK_FRIENDS", "ig_nux_find_facebook_friends", 58);
        EnumC56831SXt enumC56831SXtA0060 = A00("IG_NUX_PEOPLE_SUGGESTIONS", "ig_nux_people_suggestions", 59);
        EnumC56831SXt enumC56831SXtA0061 = A00("IG_DISCOVER_PEOPLE_CONNECT_TO_FACEBOOK_BUTTON", "ig_discover_people_connect_to_facebook_button", 60);
        EnumC56831SXt enumC56831SXtA0062 = A00("IG_FB_RIGHT_BEFORE_LOGOUT_SSO_UPSELL", "ig_fb_right_before_logout_sso_upsell", 61);
        EnumC56831SXt enumC56831SXtA0063 = A00("IG_LOGOUT_UPSELL", "ig_logout_upsell", 62);
        EnumC56831SXt enumC56831SXtA0064 = A00("IG_DISCOVER_PEOPLE_HOME_UPSELL", "ig_discover_people_home_upsell", 63);
        EnumC56831SXt enumC56831SXtA0065 = A00("IG_DISCOVER_PEOPLE_HOME_CHAINED_UPSELL", "ig_discover_people_home_upsell_chained", 64);
        EnumC56831SXt enumC56831SXtA0066 = A00("IM_SETTINGS", "im_settings", 65);
        EnumC56831SXt enumC56831SXtA0067 = A00("IG_CREATOR_ACCOUNT_CONVERSION_UPSELL", "ig_creator_account_conversion_upsell", 66);
        EnumC56831SXt enumC56831SXtA0068 = A00("IG_BUSINESS_CONNECT_FB_PAGE_UPSELL", "ig_business_connect_fb_page_upsell", 67);
        EnumC56831SXt enumC56831SXtA0069 = A00("IG_FB_FEED_CROSS_POSTING_AFTER_SHARE_CHAINING_UPSELL", "ig_fb_feed_cross_posting_after_share_chaining_upsell", 68);
        EnumC56831SXt enumC56831SXtA0070 = A00("IG_IG_FEED_CROSS_POSTING", "ig_ig_feed_cross_posting", 69);
        EnumC56831SXt enumC56831SXtA0071 = A00("IG_NOTIFICATION", "ig_notification", 70);
        EnumC56831SXt enumC56831SXtA0072 = A00("IG_FB_PROFILE_PIC_REG", "ig_fb_profile_pic_reg", 71);
        EnumC56831SXt enumC56831SXtA0073 = A00("IG_FB_SHARE_LATER_FEED", "ig_fb_share_later_feed", 72);
        EnumC56831SXt enumC56831SXtA0074 = A00("IG_FB_FEED_LIKE_SHEET", "ig_fb_feed_like_sheet", 73);
        EnumC56831SXt enumC56831SXtA0075 = A00("IG_FB_UPSELL_AFTER_FEED_POSTING", "ig_fb_upsell_after_feed_posting", 74);
        EnumC56831SXt enumC56831SXtA0076 = A00("IG_FB_FEED_VIDEO", "ig_fb_feed_video", 75);
        EnumC56831SXt enumC56831SXtA0077 = A00("IG_FB_SHARE_FEED", "ig_fb_share_feed", 76);
        EnumC56831SXt enumC56831SXtA0078 = A00("IG_FB_PROFILE_LINK_INTEGRATION", "ig_fb_profile_link_integration", 77);
        EnumC56831SXt enumC56831SXtA0079 = A00("IG_FB_REEL_STORY_VIEWERS_DASHBOARD_BOTTOM", "ig_fb_reel_story_viewers_dashboard_bottom", 78);
        EnumC56831SXt enumC56831SXtA0080 = A00("IG_MAIN_FEED_NULL_STATE_UPSELL", "ig_main_feed_null_state_upsell", 79);
        EnumC56831SXt enumC56831SXtA0081 = A00("FB_NEW_TO_APP_SIGN_UP", "fb_new_to_app_sign_up", 80);
        EnumC56831SXt enumC56831SXtA0082 = A00("IG_NEW_TO_APP_SIGN_UP", "ig_new_to_app_sign_up", 81);
        EnumC56831SXt enumC56831SXtA0083 = A00("FB_IG_STORY_CROSS_POSTING_AFTER_SHARE_CHAINING_UPSELL", "fb_ig_story_cross_posting_after_share_chaining_upsell", 82);
        EnumC56831SXt enumC56831SXtA0084 = A00("FB_PROFILE_PHOTO_CHANGE", "fb_profile_photo_change", 83);
        EnumC56831SXt enumC56831SXtA0085 = A00("FB_PROFILE_BOTTOM_SHEET_SYNC_WITH_IG", "fb_profile_bottom_sheet_sync_with_ig", 84);
        EnumC56831SXt enumC56831SXtA0086 = A00("FB_PROFILE_BOTTOM_SHEET_IMPORT_FROM_IG", "fb_profile_bottom_sheet_import_from_ig", 85);
        EnumC56831SXt enumC56831SXtA0087 = A00("IG_CENTRALIZED_SETTINGS_ADD_ACCOUNTS_BUTTON", "ig_centralized_settings_add_accounts_button", 86);
        EnumC56831SXt enumC56831SXtA0088 = A00("FB_CENTRALIZED_SETTINGS_ADD_ACCOUNTS_BUTTON", "fb_centralized_settings_add_accounts_button", 87);
        EnumC56831SXt enumC56831SXtA0089 = A00("MESSENGER_CENTRALIZED_SETTINGS_ADD_ACCOUNTS_BUTTON", "messenger_centralized_settings_add_accounts_button", 88);
        EnumC56831SXt enumC56831SXtA0090 = A00("IG_ACCOUNTS_PAGE_ADD_ACCOUNTS_BUTTON", "ig_accounts_page_add_accounts_button", 89);
        EnumC56831SXt enumC56831SXtA0091 = A00("FB_ACCOUNTS_PAGE_ADD_ACCOUNTS_BUTTON", "fb_accounts_page_add_accounts_button", 90);
        EnumC56831SXt enumC56831SXtA0092 = A00("MESSENGER_ACCOUNTS_PAGE_ADD_ACCOUNTS_BUTTON", "messenger_accounts_page_add_accounts_button", 91);
        EnumC56831SXt enumC56831SXtA0093 = A00("IG_CAA_IMPORT_PROFILE_PHOTO_FROM_FB", "ig_caa_import_profile_photo_from_fb", 92);
        EnumC56831SXt enumC56831SXtA0094 = A00("FB_CAA_IMPORT_PROFILE_PHOTO_FROM_IG", "fb_caa_import_profile_photo_from_ig", 93);
        EnumC56831SXt enumC56831SXtA0095 = A00("MSGR_CAA_IMPORT_PROFILE_PHOTO_FROM_IG", "msgr_caa_import_profile_photo_from_ig", 94);
        EnumC56831SXt enumC56831SXtA0096 = A00("FB_NUX_CAA_IMPORT_PROFILE_PHOTO_FROM_IG", "fb_nux_caa_import_profile_photo_from_ig", 95);
        EnumC56831SXt enumC56831SXtA0097 = A00("FB_AC_HOME_EDUCATION_BLOCKING_INTERSTITIAL", "fb_ac_home_education_blocking_interstitial", 96);
        EnumC56831SXt enumC56831SXtA0098 = A00("IG_AC_HOME_EDUCATION_BLOCKING_INTERSTITIAL", "ig_ac_home_education_blocking_interstitial", 97);
        EnumC56831SXt enumC56831SXtA0099 = A00("MSGR_AC_HOME_EDUCATION_BLOCKING_INTERSTITIAL", "msgr_ac_home_education_blocking_interstitial", 98);
        EnumC56831SXt enumC56831SXtA00100 = A00("AC_HOME_EDUCATION_UNLINKED_USER_BOTTOMSHEET", "ac_home_education_unlinked_user_bottomsheet", 99);
        EnumC56831SXt enumC56831SXtA00101 = A00("THREADS_LOGOUT_UPSELL", "threads_logout_upsell", 100);
        EnumC56831SXt enumC56831SXtA00102 = A00("THREADS_IMPORT_PROFILE_PICTURE_UPSELL", "threads_import_profile_picture_upsell", 101);
        EnumC56831SXt enumC56831SXtA00103 = A00("FBLITE_PROFILE_PHOTO_CHANGE_UPSELL", "fblite_profile_photo_change_upsell", 102);
        EnumC56831SXt enumC56831SXtA00104 = A00("XAV_EXAMPLE", "xav_example", 103);
        EnumC56831SXt enumC56831SXtA00105 = A00("LINKING_UPSELL_AC_HOME", "linking_upsell_ac_home", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        EnumC56831SXt enumC56831SXtA00106 = A00("PROFILE_LINKS_UPSELL_AC_HOME", "profile_links_upsell_ac_home", 105);
        EnumC56831SXt enumC56831SXtA00107 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 106);
        EnumC56831SXt enumC56831SXtA00108 = A00("MESSENGER_INBOX_PYMK_VERTICAL_SCROLL", "messenger_inbox_pymk_vertical_scroll", 107);
        EnumC56831SXt enumC56831SXtA00109 = A00("NATIVE_AUTH_APP_START_LOGGING", "native_auth_app_start_logging", MinidumpReader.MODULE_FULL_SIZE);
        EnumC56831SXt[] enumC56831SXtArr = new EnumC56831SXt[109];
        System.arraycopy(new EnumC56831SXt[]{enumC56831SXtA00, enumC56831SXtA002, enumC56831SXtA003, enumC56831SXtA004, enumC56831SXtA005, enumC56831SXtA006, enumC56831SXtA007, enumC56831SXtA008, enumC56831SXtA009, enumC56831SXtA0010, enumC56831SXtA0011, enumC56831SXtA0012, enumC56831SXtA0013, enumC56831SXtA0014, enumC56831SXtA0015, enumC56831SXtA0016, enumC56831SXtA0017, enumC56831SXtA0018, enumC56831SXtA0019, enumC56831SXtA0020, enumC56831SXtA0021, enumC56831SXtA0022, enumC56831SXtA0023, enumC56831SXtA0024, enumC56831SXtA0025, enumC56831SXtA0026, enumC56831SXtA0027}, 0, enumC56831SXtArr, 0, 27);
        System.arraycopy(new EnumC56831SXt[]{enumC56831SXtA0028, enumC56831SXtA0029, enumC56831SXtA0030, enumC56831SXtA0031, enumC56831SXtA0032, enumC56831SXtA0033, enumC56831SXtA0034, enumC56831SXtA0035, enumC56831SXtA0036, enumC56831SXtA0037, enumC56831SXtA0038, enumC56831SXtA0039, enumC56831SXtA0040, enumC56831SXtA0041, enumC56831SXtA0042, enumC56831SXtA0043, enumC56831SXtA0044, enumC56831SXtA0045, enumC56831SXtA0046, enumC56831SXtA0047, enumC56831SXtA0048, enumC56831SXtA0049, enumC56831SXtA0050, enumC56831SXtA0051, enumC56831SXtA0052, enumC56831SXtA0053, enumC56831SXtA0054}, 0, enumC56831SXtArr, 27, 27);
        System.arraycopy(new EnumC56831SXt[]{enumC56831SXtA0055, enumC56831SXtA0056, enumC56831SXtA0057, enumC56831SXtA0058, enumC56831SXtA0059, enumC56831SXtA0060, enumC56831SXtA0061, enumC56831SXtA0062, enumC56831SXtA0063, enumC56831SXtA0064, enumC56831SXtA0065, enumC56831SXtA0066, enumC56831SXtA0067, enumC56831SXtA0068, enumC56831SXtA0069, enumC56831SXtA0070, enumC56831SXtA0071, enumC56831SXtA0072, enumC56831SXtA0073, enumC56831SXtA0074, enumC56831SXtA0075, enumC56831SXtA0076, enumC56831SXtA0077, enumC56831SXtA0078, enumC56831SXtA0079, enumC56831SXtA0080, enumC56831SXtA0081}, 0, enumC56831SXtArr, 54, 27);
        System.arraycopy(new EnumC56831SXt[]{enumC56831SXtA0082, enumC56831SXtA0083, enumC56831SXtA0084, enumC56831SXtA0085, enumC56831SXtA0086, enumC56831SXtA0087, enumC56831SXtA0088, enumC56831SXtA0089, enumC56831SXtA0090, enumC56831SXtA0091, enumC56831SXtA0092, enumC56831SXtA0093, enumC56831SXtA0094, enumC56831SXtA0095, enumC56831SXtA0096, enumC56831SXtA0097, enumC56831SXtA0098, enumC56831SXtA0099, enumC56831SXtA00100, enumC56831SXtA00101, enumC56831SXtA00102, enumC56831SXtA00103, enumC56831SXtA00104, enumC56831SXtA00105, enumC56831SXtA00106, enumC56831SXtA00107, enumC56831SXtA00108}, 0, enumC56831SXtArr, 81, 27);
        System.arraycopy(new EnumC56831SXt[]{enumC56831SXtA00109}, 0, enumC56831SXtArr, MinidumpReader.MODULE_FULL_SIZE, 1);
        A00 = enumC56831SXtArr;
    }

    public EnumC56831SXt(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static EnumC56831SXt A00(String str, String str2, int i) {
        return new EnumC56831SXt(str, i, str2);
    }

    public static EnumC56831SXt valueOf(String str) {
        return (EnumC56831SXt) Enum.valueOf(EnumC56831SXt.class, str);
    }

    public static EnumC56831SXt[] values() {
        return (EnumC56831SXt[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
