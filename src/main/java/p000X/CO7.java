package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CO7 implements AnonymousClass088 {
    public static final /* synthetic */ CO7[] A00;
    public static final CO7 A01;
    public static final CO7 A02;
    public static final CO7 A03;
    public static final CO7 A04;
    public static final CO7 A05;
    public static final CO7 A06;
    public static final CO7 A07;
    public static final CO7 A08;
    public static final CO7 A09;
    public static final CO7 A0A;
    public static final CO7 A0B;
    public static final CO7 A0C;
    public static final CO7 A0D;
    public static final CO7 A0E;
    public static final CO7 A0F;
    public static final CO7 A0G;
    public static final CO7 A0H;
    public static final CO7 A0I;
    public static final CO7 A0J;
    public static final CO7 A0K;
    public static final CO7 A0L;
    public static final CO7 A0M;
    public static final CO7 A0N;
    public static final CO7 A0O;
    public static final CO7 A0P;
    public static final CO7 A0Q;
    public static final CO7 A0R;
    public static final CO7 A0S;
    public static final CO7 A0T;
    public static final CO7 A0U;
    public static final CO7 A0V;
    public static final CO7 A0W;
    public static final CO7 A0X;
    public static final CO7 A0Y;
    public static final CO7 A0Z;
    public static final CO7 A0a;
    public final long mValue;

    static {
        CO7[] co7Arr = new CO7[117];
        CO7 co7A00 = A00("CHAT_JOIN_SHEET", 0, 1L);
        A08 = co7A00;
        CO7 co7A002 = A00("MESSENGER_INBOX", 1, 2L);
        A0M = co7A002;
        CO7 co7A003 = A00("MESSENGER", 2, 3L);
        CO7 co7A004 = A00("DM_CREATION_OMNIPICKER", 3, 4L);
        A0G = co7A004;
        CO7 co7A005 = A00("PUBLIC_BROADCAST_CHAT_CREATION_SHEET", 4, 5L);
        A0Q = co7A005;
        CO7 co7A006 = A00("SHARE_SHEET", 5, 6L);
        A0T = co7A006;
        CO7 co7A007 = A00("THREAD_VIEW", 6, 7L);
        A0Y = co7A007;
        CO7 co7A008 = A00("THREAD_DETAIL", 7, 8L);
        A0U = co7A008;
        CO7 co7A009 = A00("SEARCH_PAGE", 8, 9L);
        CO7 co7A0010 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 9, 10L);
        A0a = co7A0010;
        CO7 co7A0011 = A00("MIB_INBOX", 10, 11L);
        CO7 co7A0012 = A00("MEMBER_VIEW", 11, 12L);
        CO7 co7A0013 = A00("EDIT_CHAT", 12, 13L);
        CO7 co7A0014 = A00("BANNED_MEMBER_VIEW", 13, 14L);
        CO7 co7A0015 = A00("NOTIFICATION_CONTROL_VIEW", 14, 15L);
        CO7 co7A0016 = A00("THREAD_DETAILS", 15, 16L);
        A0V = co7A0016;
        CO7 co7A0017 = A00("JOIN_GROUP_CHAT_SHEET", 16, 17L);
        A0K = co7A0017;
        CO7 co7A0018 = A00("SHOW_ON_PROFILE_SCREEN", 17, 18L);
        CO7 co7A0019 = A00("INVITE_SCREEN", 18, 19L);
        CO7 co7A0020 = A00("PUSH_NOTIFICATION", 19, 20L);
        A0R = co7A0020;
        CO7 co7A0021 = A00("CREATE_CHANNEL_SCREEN", 20, 21L);
        A09 = co7A0021;
        System.arraycopy(new CO7[]{co7A00, co7A002, co7A003, co7A004, co7A005, co7A006, co7A007, co7A008, co7A009, co7A0010, co7A0011, co7A0012, co7A0013, co7A0014, co7A0015, co7A0016, co7A0017, co7A0018, co7A0019, co7A0020, co7A0021, A00("SHARE_TO_FEED_SCREEN", 21, 22L), A00("MEMBER_JOIN_REQUESTS", 22, 23L), A00("SHARE_TO_FACEBOOK_BOTTOMSHEET", 23, 24L), A00("MESSENGER_INSTALL_INTERSTITIAL", 24, 25L), A00("BLOCKED_MEMBER_WARNING", 25, 26L), A00("JEWEL_NOTIFICATION", 26, 27L)}, 0, co7Arr, 0, 27);
        CO7 co7A0022 = A00("PUBLIC_CHATS_LINK_ATTACHMENT", 27, 28L);
        CO7 co7A0023 = A00("PRIMARY_PROFILE_QP", 28, 29L);
        CO7 co7A0024 = A00("PROFILE_ABOUT_CHANNEL_SECTION", 29, 30L);
        CO7 co7A0025 = A00("PINNED_CHANNEL_SCREEN", 30, 31L);
        CO7 co7A0026 = A00("CHAT_INVITE_SHEET", 31, 32L);
        A07 = co7A0026;
        CO7 co7A0027 = A00("DIRECT_INVITE_SHEET", 32, 33L);
        A0F = co7A0027;
        CO7 co7A0028 = A00("NOTIFICATION_LEFT_SWIPE", 33, 34L);
        CO7 co7A0029 = A00("NOTIFICATION_LONG_PRESS", 34, 35L);
        CO7 co7A0030 = A00("CHANNEL_LIST", 35, 36L);
        A06 = co7A0030;
        CO7 co7A0031 = A00("NOTIFICATION", 36, 37L);
        A0N = co7A0031;
        CO7 co7A0032 = A00("FEATURED_UNIT_PROFILE_QP", 37, 38L);
        CO7 co7A0033 = A00("CHANNELS_FEATURED_UNIT", 38, 39L);
        CO7 co7A0034 = A00("THREAD_TAKEDOWN_SHEET", 39, 40L);
        CO7 co7A0035 = A00("CHAT_SETUP", 40, 41L);
        CO7 co7A0036 = A00("INVITE_PRESET_LIST", 41, 42L);
        A0I = co7A0036;
        CO7 co7A0037 = A00("LONG_PRESS_MENU", 42, 43L);
        CO7 co7A0038 = A00("SWIPE_LEFT_MENU", 43, 44L);
        CO7 co7A0039 = A00("CHANNEL_DELETE_SHEET", 44, 45L);
        CO7 co7A0040 = A00("CHANNEL_PAUSE_CONFIRMATION_DIALOG", 45, 46L);
        CO7 co7A0041 = A00("CHANNEL_RESUME_CONFIRMATION_DIALOG", 46, 47L);
        CO7 co7A0042 = A00("DEEPLINK_LANDING_PAGE", 47, 48L);
        CO7 co7A0043 = A00("CYSC_NEWSFEED_QP", 48, 49L);
        CO7 co7A0044 = A00("REACTIONS_TRAY", 49, 50L);
        A0S = co7A0044;
        CO7 co7A0045 = A00("CREATE_BROADCAST_CHAT_DIALOG", 50, 51L);
        CO7 co7A0046 = A00("CHAT_SHARE_LINK", 51, 52L);
        CO7 co7A0047 = A00("CHAT_SHARE_LINK_TO_FB", 52, 53L);
        CO7 co7A0048 = A00("BIIM_INBOX_NAVIGATION_BAR", 53, 54L);
        System.arraycopy(new CO7[]{co7A0022, co7A0023, co7A0024, co7A0025, co7A0026, co7A0027, co7A0028, co7A0029, co7A0030, co7A0031, co7A0032, co7A0033, co7A0034, co7A0035, co7A0036, co7A0037, co7A0038, co7A0039, co7A0040, co7A0041, co7A0042, co7A0043, co7A0044, co7A0045, co7A0046, co7A0047, co7A0048}, 0, co7Arr, 27, 27);
        A03 = co7A0048;
        CO7 co7A0049 = A00("PUBLIC_BROADCAST_CHAT_NUX_QP", 54, 55L);
        CO7 co7A0050 = A00("APPLUS_HOME_TREP", 55, 56L);
        CO7 co7A0051 = A00("CHANNELS_TAB_BOTTOMSHEET", 56, 57L);
        CO7 co7A0052 = A00("PROFILE_CHANNELS_TAB", 57, 58L);
        CO7 co7A0053 = A00("CHANNELS_TAB_ITEM", 58, 59L);
        CO7 co7A0054 = A00("CHANNELS_FOLDER", 59, 60L);
        A05 = co7A0054;
        CO7 co7A0055 = A00("ALL_FOLDER", 60, 61L);
        A01 = co7A0055;
        CO7 co7A0056 = A00("PROMPT_ACCOUNT_SWITCH_QP", 61, 62L);
        CO7 co7A0057 = A00("VIEW_FEATURED_CHANNEL", 62, 63L);
        CO7 co7A0058 = A00("PROFILE_PUBLISH_BAR", 63, 64L);
        CO7 co7A0059 = A00("NEWSFEED", 64, 65L);
        CO7 co7A0060 = A00("PROFILE_PAGE", 65, 66L);
        CO7 co7A0061 = A00("THREAD_TAKEDOWN_BOTTOMSHEET", 66, 67L);
        A0X = co7A0061;
        CO7 co7A0062 = A00("FIRST_CREATE_FULLSCREEN_NUX", 67, 68L);
        CO7 co7A0063 = A00("CHANNELS_DIRECTORY", 68, 175L);
        A04 = co7A0063;
        CO7 co7A0064 = A00("PEOPLE_TAB", 69, 176L);
        A0P = co7A0064;
        System.arraycopy(new CO7[]{co7A0049, co7A0050, co7A0051, co7A0052, co7A0053, co7A0054, co7A0055, co7A0056, co7A0057, co7A0058, co7A0059, co7A0060, co7A0061, co7A0062, co7A0063, co7A0064, A00("SEARCH", 70, 177L), A00("NEWS_FEED", 71, 69L), A00("CHANNEL_WAITLIST", 72, 70L), A00("DIRECTORY_RECOMMENDATION_SCREEN", 73, 71L), A00("CHANNELS_WAITLIST_QP", 74, 72L), A00("CHANNELS_WAITLIST_LANDING_PAGE", 75, 73L), A00("CHANNELS_SURVEY", 76, 74L), A00("CHANNELS_WAITLIST_SCREEN", 77, 75L), A00("CHANNELS_SURVEY_SCREEN", 78, 76L), A00("CHANNELS_SURVEY_BOTTOMSHEET", 79, 77L), A00("WAITLIST_ACCOUNT_SWITCH_SCREEN", 80, 78L)}, 0, co7Arr, 54, 27);
        CO7 co7A0065 = A00("WAITLIST_ACCOUNT_SWITCH_BOTTOMSHEET", 81, 79L);
        CO7 co7A0066 = A00("MBS_INBOX_TAB", 82, 80L);
        CO7 co7A0067 = A00("JOIN_CHAT_NUX", 83, 81L);
        A0J = co7A0067;
        CO7 co7A0068 = A00("STORY_VIEWER", 84, 82L);
        CO7 co7A0069 = A00("THREAD_HEADER", 85, 83L);
        A0W = co7A0069;
        CO7 co7A0070 = A00("HIGHLIGHTS_TAB", 86, 84L);
        A0H = co7A0070;
        CO7 co7A0071 = A00("EARLY_ACCESS_AWARENESS", 87, 85L);
        CO7 co7A0072 = A00("SHARE_CHANNEL_TO_STORY_BOTTOMSHEET", 88, 86L);
        CO7 co7A0073 = A00("CREATOR_COMPOSER", 89, 87L);
        CO7 co7A0074 = A00("TOAST", 90, 88L);
        A0Z = co7A0074;
        CO7 co7A0075 = A00("MEMBERSHIP_MILESTONE", 91, 89L);
        CO7 co7A0076 = A00("MBS_CONTENT", 92, 90L);
        CO7 co7A0077 = A00("CHANNELS_GUTTER_UNIT", 93, 91L);
        CO7 co7A0078 = A00("SHARE_POST_TO_BC_SCREEN", 94, 92L);
        CO7 co7A0079 = A00("ENGAGEMENT_REMINDER", 95, 93L);
        CO7 co7A0080 = A00("TOP_FAN_PERKS_SETTINGS", 96, 94L);
        CO7 co7A0081 = A00("BROADCAST_CHANNELS_LEARN_MORE", 97, 95L);
        CO7 co7A0082 = A00("JOIN_TO_INTERACT_BOTTOMSHEET", 98, 96L);
        A0L = co7A0082;
        CO7 co7A0083 = A00("CREATE_OR_MESSAGE_BOTTOMSHEET", 99, 97L);
        CO7 co7A0084 = A00("CONTENT_CHAINING_SCREEN", 100, 98L);
        CO7 co7A0085 = A00("COLLECT_FEEDBACK", 101, 99L);
        CO7 co7A0086 = A00("DAILY_PROMPT_CREATOR_NUX_SHEET", 102, 100L);
        CO7 co7A0087 = A00("DAILY_PROMPT_CREATION_SHEET", 103, 101L);
        A0A = co7A0087;
        CO7 co7A0088 = A00("USER_DEVICE_NOTIFICATION", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 102L);
        CO7 co7A0089 = A00("DAILY_PROMPT_RESPONSES_SHEET", 105, 103L);
        A0B = co7A0089;
        CO7 co7A0090 = A00("DAILY_PROMPT_RESPONSE_REPLY_SHEET", 106, 104L);
        A0D = co7A0090;
        CO7 co7A0091 = A00("DELETE_DAILY_PROMPT_RESPONSE_DIALOG", 107, 105L);
        System.arraycopy(new CO7[]{co7A0065, co7A0066, co7A0067, co7A0068, co7A0069, co7A0070, co7A0071, co7A0072, co7A0073, co7A0074, co7A0075, co7A0076, co7A0077, co7A0078, co7A0079, co7A0080, co7A0081, co7A0082, co7A0083, co7A0084, co7A0085, co7A0086, co7A0087, co7A0088, co7A0089, co7A0090, co7A0091}, 0, co7Arr, 81, 27);
        A0E = co7A0091;
        CO7 co7A0092 = A00("DAILY_PROMPT_RESPONSE_CREATION_SHEET", MinidumpReader.MODULE_FULL_SIZE, 106L);
        A0C = co7A0092;
        CO7 co7A0093 = A00("DELETE_DAILY_PROMPT_DIALOG", 109, 107L);
        CO7 co7A0094 = A00("FIRST_MESSAGE_SCREEN", 110, 108L);
        CO7 co7A0095 = A00("CHANNEL_INSIGHTS", 111, 109L);
        CO7 co7A0096 = A00("BEST_PRACTICES_PAGE", 112, 110L);
        A02 = co7A0096;
        CO7 co7A0097 = A00("PROFESSIONAL_DASHBOARD", 113, 111L);
        CO7 co7A0098 = A00("PAID_PARTNERHIP_BOTTOM_SHEET", 114, 112L);
        A0O = co7A0098;
        System.arraycopy(new CO7[]{co7A0092, co7A0093, co7A0094, co7A0095, co7A0096, co7A0097, co7A0098, A00("CREATOR_DIGEST", 115, 113L), A00("FANDOM_OVERVIEW_MAIN_SCREEN", 116, 114L)}, 0, co7Arr, MinidumpReader.MODULE_FULL_SIZE, 9);
        A00 = co7Arr;
    }

    public CO7(String str, int i, long j) {
        this.mValue = j;
    }

    public static CO7 A00(String str, int i, long j) {
        return new CO7(str, i, j);
    }

    public static CO7 valueOf(String str) {
        return (CO7) Enum.valueOf(CO7.class, str);
    }

    public static CO7[] values() {
        return (CO7[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
