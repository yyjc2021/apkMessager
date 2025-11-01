package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOO implements AnonymousClass088 {
    public static final /* synthetic */ FOO[] A00;
    public static final FOO A01;
    public static final FOO A02;
    public static final FOO A03;
    public final String mValue;

    static {
        FOO fooA00 = A00("ACCOUNT_OVERVIEW", "account_overview", 0);
        FOO fooA002 = A00("ALLOW_PAYMENTS", "allow_payments", 1);
        FOO fooA003 = A00("BIRTHDAY_DATA_CORRECTION", "birthday_data_correction", 2);
        FOO fooA004 = A00("BLOCKED_LIST", "blocked_list", 3);
        FOO fooA005 = A00("CANCEL_INVITE_SCREEN", "pairing_request_cancel", 4);
        FOO fooA006 = A00("CONTACTS", "contacts", 5);
        FOO fooA007 = A00("CONTENT_PREFERENCES_SETTINGS", "content_preferences_settings", 6);
        FOO fooA008 = A00("CREATE_INVITE_SCREEN", "guardian_pairing_request_init", 7);
        FOO fooA009 = A00("DAILY_LIMIT", "daily_limit", 8);
        FOO fooA0010 = A00("DATA_CORRECTION", "data_correction", 9);
        FOO fooA0011 = A00("DAY_OF_SUPERVISION_GRADUATION_NOTICE_FOR_GUARDIAN", "day_of_supervision_graduation_notice_for_guardian", 10);
        FOO fooA0012 = A00("DELETE_TEEN_ACCOUNT_CONFIRMATION", "delete_teen_account_confirm", 11);
        FOO fooA0013 = A00("DELETE_TEEN_ACCOUNT_CONTENT", "delete_teen_account_content", 12);
        FOO fooA0014 = A00("DELETE_TEEN_ACCOUNT_SURVEY", "delete_teen_account_survey", 13);
        FOO fooA0015 = A00("DMA_MSPLIT_SUPERVISION_UNAVAILABLE", "dma_msplit_supervision_unavailable", 14);
        FOO fooA0016 = A00("DYTI_MESSAGING_NOTICE", "dyti_messaging_notice", 15);
        FOO fooA0017 = A00("EDIT_DAILY_TIME_LIMIT", "edit_daily_time_limit", 16);
        FOO fooA0018 = A00("EDIT_QUIET_TIME", "edit_quiet_time", 17);
        FOO fooA0019 = A00("FB_BIRTH_DAY_REVIEW_PAGE", "fb_birth_day_review_page", 18);
        FOO fooA0020 = A00("FB_BIRTH_YEAR_REVIEW_PAGE", "fb_birth_year_review_page", 19);
        FOO fooA0021 = A00("FB_DAILY_TIME_LIMIT_REVIEW_PAGE", "fb_daily_time_limit_review_page", 20);
        FOO fooA0022 = A00("FB_EMAIL_REVIEW_PAGE", "fb_email_review_page", 21);
        FOO fooA0023 = A00("FB_FOLLOWED_PROFILES_LIST_VISIBILITY_REVIEW_PAGE", "fb_followed_profiles_list_visibility_review_page", 22);
        FOO fooA0024 = A00("FB_FRIENDS_LIST_VISIBILITY_REVIEW_PAGE", "fb_friends_list_visibility_review_page", 23);
        FOO fooA0025 = A00("FB_FRX_ACTIONS_PAGE", "fb_frx_actions_page", 24);
        FOO fooA0026 = A00("FB_LOW_QUALITY_CONTENT_REVIEW_PAGE", "fb_low_quality_content_review_page", 25);
        FOO fooA0027 = A00("FB_MISINFORMATION_CONTENT_REVIEW_PAGE", "fb_misinformation_content_review_page", 26);
        FOO fooA0028 = A00("FB_PHONE_NUMBER_REVIEW_PAGER", "fb_phone_number_review_page", 27);
        FOO fooA0029 = A00("FB_POLITICAL_CONTENT_REVIEW_PAGE", "fb_political_content_review_page", 28);
        FOO fooA0030 = A00("FB_POSTS_VISIBILITY_REVIEW_PAGE", "fb_posts_visibility_review_page", 29);
        FOO fooA0031 = A00("FB_PUBLIC_POST_COMMENTS_REVIEW_PAGE", "fb_public_post_comments_review_page", 30);
        FOO fooA0032 = A00("FB_REELS_REMIX_REVIEW_PAGE", "fb_reels_remix_review_page", 31);
        FOO fooA0033 = A00("FB_REELS_VISIBILITY_REVIEW_PAGE", "fb_reels_visibility_review_page", 32);
        FOO fooA0034 = A00("FB_REVIEW_TAGS_REVIEW_PAGE", "fb_review_tags_review_page", 33);
        FOO fooA0035 = A00("FB_SENSITIVE_CONTENT_REVIEW_PAGE", "fb_sensitive_content_review_page", 34);
        FOO fooA0036 = A00("FB_SLEEP_MODE_REVIEW_PAGE", "fb_sleep_mode_review_page", 35);
        FOO fooA0037 = A00("FB_STORIES_VISIBILITY_REVIEW_PAGE", "fb_stories_visibility_review_page", 36);
        FOO fooA0038 = A00("FB_TAGGED_POST_VISIBILITY_REVIEW_PAGE", "fb_tagged_post_visibility_review_page", 37);
        FOO fooA0039 = A00("FB_UNORIGINAL_CONTENT_REVIEW_PAGE", "fb_unoriginal_content_review_page", 38);
        FOO fooA0040 = A00("FB_USER_SETTING_CHANGE_REQUEST_REVIEW_PAGE", "fb_user_setting_change_request_review_page", 39);
        FOO fooA0041 = A00("FIRST_TIME_USER_SCREEN", "gurdian_pairing_intro", 40);
        FOO fooA0042 = A00("GEN_AI_NOTICE", "gen_ai_notice", 41);
        FOO fooA0043 = A00("GUARDIAN_ACCOUNT_OVERVIEW", "guardian_account_overview", 42);
        FOO fooA0044 = A00("HOME", "home", 43);
        FOO fooA0045 = A00("INVITATION", "invitation", 44);
        FOO fooA0046 = A00("INVITE_CREATION_ERROR", "invite_creation_error", 45);
        FOO fooA0047 = A00("INVITE_FINAL_CONFIRMATION_SCREEN", "supervision_invite_confirmation", 46);
        FOO fooA0048 = A00("INVITE_PENDING_FINAL_CONFIRMATION_SCREEN", "supervision_invite_pending_info", 47);
        FOO fooA0049 = A00("MESSAGE_DELIVERY", "message_delivery", 48);
        FOO fooA0050 = A00("MESSAGING_REACHABILITY_SETTINGS", "messaging_reachability_settings", 49);
        FOO fooA0051 = A00("MESSENGER_FRX_ACTIONS_PAGE", "messenger_frx_actions_page", 50);
        FOO fooA0052 = A00("MESSENGER_REACHABILITY_FRIENDS_OF_FRIENDS_ON_FB_REVIEW_PAGE", "messenger_reachability_friends_of_friends_on_fb_review_page", 51);
        FOO fooA0053 = A00("MESSENGER_REACHABILITY_OTHERS_ON_FB_REVIEW_PAGE", "messenger_reachability_others_on_fb_review_page", 52);
        FOO fooA0054 = A00("MESSENGER_REACHABILITY_PEOPLE_WITH_PHONE_NUMBER_REVIEW_PAGE", "messenger_reachability_people_with_phone_number_review_page", 53);
        FOO fooA0055 = A00("MESSENGER_STORIES_VISIBILITY_REVIEW_PAGE", "messenger_stories_visibility_review_page", 54);
        FOO fooA0056 = A00("MUTUAL_BLOCK", "mutual_block", 55);
        FOO fooA0057 = A00("NAME_DATA_CORRECTION", "name_data_correction", 56);
        FOO fooA0058 = A00("NOTIFICATION_SURFACE", "notification_surface", 57);
        FOO fooA0059 = A00("PARENT_GETS_GS_REMOVAL", "parent_gets_gs_removal", 58);
        FOO fooA0060 = A00("PASSWORD_ENTRY_SCREEN", "password_entry_screen", 59);
        FOO fooA0061 = A00("PROFILE_AND_AUDIENCE_SETTINGS", "profile_and_audience_settings", 60);
        FOO fooA0062 = A00("PROFILE_SETTING", "profile_setting", 61);
        FOO fooA0063 = A00("QUIET_TIME_SCREEN_TAKEOVER", "quiet_time_screen_takeover", 62);
        A01 = fooA0063;
        FOO fooA0064 = A00("QUIET_TIME_SCREEN_TAKEOVER_REMINDER", "quiet_time_screen_takeover_reminder", 63);
        A02 = fooA0064;
        FOO fooA0065 = A00("RECONSENT", "reconsent", 64);
        FOO fooA0066 = A00("REGULATORY_CONTACT_FORM_REQUEST_SUCCESS_TEEN_NOTIFICATION_PAGE", "regulatory_contact_form_request_success_teen_notification_page", 65);
        FOO fooA0067 = A00("REGULATORY_GUARDIAN_CREATE_INVITE_SCREEN", "regulatory_guardian_pairing_request_init", 66);
        FOO fooA0068 = A00("REGULATORY_GUARDIAN_INVITE_RESPONSE_SCREEN", "regulatory_guardian_pairing_response", 67);
        FOO fooA0069 = A00("REGULATORY_SUPERVISION_CONTACT_FORM", "regulatory_supervision_contact_form", 68);
        FOO fooA0070 = A00("REGULATORY_TEEN_CREATE_INVITE_SCREEN", "regulatory_teen_pairing_request_init", 69);
        FOO fooA0071 = A00("REGULATORY_TEEN_INVITE_RESPONSE_SCREEN", "regulatory_teen_pairing_response", 70);
        FOO fooA0072 = A00("REMOVE_GENERAL_SUPERVISION", "remove_general_supervision", 71);
        FOO fooA0073 = A00("REMOVE_SUPERVISION", "remove_supervision", 72);
        FOO fooA0074 = A00("REMOVE_SUPERVISION_GUARDIAN_CONFIRMATION", "remove_supervision_guardian_confirmation", 73);
        FOO fooA0075 = A00("REMOVE_SUPERVISION_O18_CONFIRMATION", "remove_supervision_o18_confirmation", 74);
        FOO fooA0076 = A00("REMOVE_SUPERVISION_POST_GRADUATION", "remove_supervision_post_graduation", 75);
        FOO fooA0077 = A00("REMOVE_SUPERVISION_TEEN_CONFIRMATION", "remove_supervision_teen_confirmation", 76);
        FOO fooA0078 = A00("REPORT_NOTIFICATION_PAGE", "report_notification_page", 77);
        FOO fooA0079 = A00("SCREEN_TIME_DAILY_LIMIT", "screen_time_daily_limit", 78);
        A03 = fooA0079;
        FOO fooA0080 = A00("SET_UP_SUPERVISION_SCREEN", "setup_supervision", 79);
        FOO fooA0081 = A00("SLEEP_MODE", "sleep_mode", 80);
        FOO fooA0082 = A00("START_AUTONOMY_CONTROL_CONFIRMATION_PAGE", "start_autonomy_control_confirmaiton_page", 81);
        FOO fooA0083 = A00("STOP_AUTONOMY_CONTROL_CONFIRMATION_PAGE", "stop_autonomy_control_confirmaiton_page", 82);
        FOO fooA0084 = A00("STORY_PRIVACY", "story_privacy", 83);
        FOO fooA0085 = A00("SUPERVISION_ALREADY_DECLINED", "consent_onboarding_already_declined", 84);
        FOO fooA0086 = A00("SUPERVISION_ALREADY_SUPERVISED_ERROR", "already_supervised_error", 85);
        FOO fooA0087 = A00("SUPERVISION_COOLDOWN_GUARDIAN_VIEW", "supervision_cooldown_guardian_view", 86);
        FOO fooA0088 = A00("SUPERVISION_COOLDOWN_TEEN_VIEW", "supervision_cooldown_teen_view", 87);
        FOO fooA0089 = A00("SUPERVISION_DECLINED", "consent_onboarding_declined", 88);
        FOO fooA0090 = A00("SUPERVISION_DECLINED_NOTIFICATION_PAGE", "supervision_declined_notification_page", 89);
        FOO fooA0091 = A00("SUPERVISION_DURING_COOLDOWN_ERROR", "consent_onboarding_during_cooldown_error", 90);
        FOO fooA0092 = A00("SUPERVISION_GENERIC_ERROR", "unknown_reason_verification_failure", 91);
        FOO fooA0093 = A00("SUPERVISION_GRADUATION", "supervision_graduation", 92);
        FOO fooA0094 = A00("SUPERVISION_GRADUATION_NOTICE_FOR_TEEN", "supervision_graduation_notice_for_teen", 93);
        FOO fooA0095 = A00("SUPERVISION_INVITATION_EXPIRATION", "expiration", 94);
        FOO fooA0096 = A00("TEEN_ACCOUNT_EXPLAINER_SCREEN", "teen_account_explainer_screen", 95);
        FOO fooA0097 = A00("TEEN_ACCOUNT_SCHEDULED_DELETION", "teen_account_scheduled_deletion", 96);
        FOO fooA0098 = A00("TEEN_AUTONOMY", "teen_autonomy", 97);
        FOO fooA0099 = A00("TEEN_CONFIRMS_REMOVE_GS", "teen_confirms_remove_gs", 98);
        FOO fooA00100 = A00("TEEN_DECIDE_O18_SUPERVISION_STATUS", "teen_decide_o18_supervision_status", 99);
        FOO fooA00101 = A00("TEEN_REMOVES_GS", "teen_removes_gs", 100);
        FOO fooA00102 = A00("TEEN_SETTING_REQUEST", "teen_setting_request", 101);
        FOO fooA00103 = A00("TEEN_SETTING_REQUESTS", "teen_setting_requests", 102);
        FOO fooA00104 = A00("THIRTY_DAY_SUPERVISION_GRADUATION_NOTICE_FOR_GUARDIAN", "thirty_day_supervision_graduation_notice_for_guardian", 103);
        FOO fooA00105 = A00("TIME_CONTROLS", "time_controls", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        FOO fooA00106 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 105);
        FOO fooA00107 = A00("UPDATE_TEEN_BIRTHDAY", "update_teen_birthday", 106);
        FOO fooA00108 = A00("UPDATE_TEEN_INFO", "update_teen_info", 107);
        FOO fooA00109 = A00("UPDATE_TEEN_NAME", "update_teen_name", MinidumpReader.MODULE_FULL_SIZE);
        FOO fooA00110 = A00("USF_SETTINGS", "usf_settings", 109);
        FOO fooA00111 = A00("WAITING_ROOM", "guardian_pairing_request_pending", 110);
        FOO[] fooArr = new FOO[111];
        System.arraycopy(new FOO[]{fooA00, fooA002, fooA003, fooA004, fooA005, fooA006, fooA007, fooA008, fooA009, fooA0010, fooA0011, fooA0012, fooA0013, fooA0014, fooA0015, fooA0016, fooA0017, fooA0018, fooA0019, fooA0020, fooA0021, fooA0022, fooA0023, fooA0024, fooA0025, fooA0026, fooA0027}, 0, fooArr, 0, 27);
        System.arraycopy(new FOO[]{fooA0028, fooA0029, fooA0030, fooA0031, fooA0032, fooA0033, fooA0034, fooA0035, fooA0036, fooA0037, fooA0038, fooA0039, fooA0040, fooA0041, fooA0042, fooA0043, fooA0044, fooA0045, fooA0046, fooA0047, fooA0048, fooA0049, fooA0050, fooA0051, fooA0052, fooA0053, fooA0054}, 0, fooArr, 27, 27);
        System.arraycopy(new FOO[]{fooA0055, fooA0056, fooA0057, fooA0058, fooA0059, fooA0060, fooA0061, fooA0062, fooA0063, fooA0064, fooA0065, fooA0066, fooA0067, fooA0068, fooA0069, fooA0070, fooA0071, fooA0072, fooA0073, fooA0074, fooA0075, fooA0076, fooA0077, fooA0078, fooA0079, fooA0080, fooA0081}, 0, fooArr, 54, 27);
        System.arraycopy(new FOO[]{fooA0082, fooA0083, fooA0084, fooA0085, fooA0086, fooA0087, fooA0088, fooA0089, fooA0090, fooA0091, fooA0092, fooA0093, fooA0094, fooA0095, fooA0096, fooA0097, fooA0098, fooA0099, fooA00100, fooA00101, fooA00102, fooA00103, fooA00104, fooA00105, fooA00106, fooA00107, fooA00108}, 0, fooArr, 81, 27);
        System.arraycopy(new FOO[]{fooA00109, fooA00110, fooA00111}, 0, fooArr, MinidumpReader.MODULE_FULL_SIZE, 3);
        A00 = fooArr;
    }

    public FOO(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static FOO A00(String str, String str2, int i) {
        return new FOO(str, i, str2);
    }

    public static FOO valueOf(String str) {
        return (FOO) Enum.valueOf(FOO.class, str);
    }

    public static FOO[] values() {
        return (FOO[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
