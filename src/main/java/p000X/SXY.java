package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXY {
    public static final /* synthetic */ SXY[] A00;
    public static final SXY A01;
    public static final SXY A02;
    public static final SXY A03;
    public static final SXY A04;
    public static final SXY A05;
    public static final SXY A06;
    public static final SXY A07;
    public final String serverValue;

    static {
        SXY sxyA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A07 = sxyA00;
        SXY sxyA002 = A00("ACTIVITY_UPDATES_STORY", 1);
        SXY sxyA003 = A00("ADD_PREDICTION_MID_CARD", 2);
        SXY sxyA004 = A00("ADD_TO_STORY", 3);
        SXY sxyA005 = A00("ADD_TO_STORY_MID_CARD", 4);
        SXY sxyA006 = A00("ADMINED_ADDITIONAL_PROFILE_STORY", 5);
        SXY sxyA007 = A00("ADV_PRO_UPSELL", 6);
        SXY sxyA008 = A00("AGGREGATED_BIRTHDAY_STORY", 7);
        SXY sxyA009 = A00("AGGREGATED_STORY", 8);
        SXY sxyA0010 = A00("ARCHIVED_STORY", 9);
        SXY sxyA0011 = A00("BIRTHDAY_GENERATED_STORY", 10);
        SXY sxyA0012 = A00("BIRTHDAY_STORY", 11);
        A01 = sxyA0012;
        SXY sxyA0013 = A00("BIRTHDAY_WALLPOST_GENERATED_STORY", 12);
        SXY sxyA0014 = A00("BUCKET_FEEDBACK_STORY", 13);
        SXY sxyA0015 = A00("CHANNEL_BUCKET", 14);
        SXY sxyA0016 = A00("CHANNEL_GENERATED_STORY", 15);
        SXY sxyA0017 = A00("CHANNEL_STORY", 16);
        SXY sxyA0018 = A00("CHRONOLOGICALLY_AGGREGATED_STORY", 17);
        SXY sxyA0019 = A00("CONTACT_IMPORTER_STORY", 18);
        SXY sxyA0020 = A00("CONVERSATION_STARTER_STORY", 19);
        SXY sxyA0021 = A00("COVID_SUPPORT", 20);
        SXY sxyA0022 = A00("COVID_SUPPORT_GENERATED_STORY", 21);
        SXY sxyA0023 = A00("CREW_STORY", 22);
        SXY sxyA0024 = A00("DEPTH_PLAYGROUND_GENERATED_STORY", 23);
        SXY sxyA0025 = A00("DIRECT", 24);
        SXY sxyA0026 = A00("DIRECT_NUX", 25);
        SXY sxyA0027 = A00("DUMMY_SELF_BUCKET", 26);
        SXY sxyA0028 = A00("EVENT_STORY", 27);
        SXY sxyA0029 = A00("FEATURED_HIGHLIGHTS_STORY", 28);
        SXY sxyA0030 = A00("FRIENDVERSARY_STORY", 29);
        SXY sxyA0031 = A00("FRIEND_COMMENTS_STORY", 30);
        SXY sxyA0032 = A00("FRIEND_GROUP_STORY", 31);
        SXY sxyA0033 = A00("FRIEND_REQUEST_STORY", 32);
        SXY sxyA0034 = A00("FX_FB_STORIES_CROSS_POSTING_AFTER_SELFVIEW_QP", 33);
        SXY sxyA0035 = A00("GEMSTONE_STORY", 34);
        SXY sxyA0036 = A00("GOODWILL_GENERATED_STORY", 35);
        SXY sxyA0037 = A00("GOODWILL_STORY", 36);
        SXY sxyA0038 = A00("GROUP_DIRECT", 37);
        SXY sxyA0039 = A00("GROUP_PALS_STORY", 38);
        SXY sxyA0040 = A00("GROUP_PROMPT_STORY", 39);
        SXY sxyA0041 = A00("GROUP_STORY", 40);
        A02 = sxyA0041;
        SXY sxyA0042 = A00("GROUP_USER_STORY", 41);
        A03 = sxyA0042;
        SXY sxyA0043 = A00("HASHTAG_GENERATED_STORY", 42);
        SXY sxyA0044 = A00("HASHTAG_STORY", 43);
        SXY sxyA0045 = A00("HIGHLIGHTED_STORY", 44);
        SXY sxyA0046 = A00("HIGHLIGHT_DELIVERY_BUCKET", 45);
        SXY sxyA0047 = A00("IMBE_STORY", 46);
        SXY sxyA0048 = A00("INCOMING_POKES_STORY", 47);
        SXY sxyA0049 = A00("LAST_CHANCE_STORY", 48);
        SXY sxyA0050 = A00("LIVE_STORY", 49);
        SXY sxyA0051 = A00("LOCAL_EVENT_RSVP_STORY", 50);
        SXY sxyA0052 = A00("LOCAL_TRENDING_EVENTS_STORY", 51);
        SXY sxyA0053 = A00("LOCKED_PROFILE_COMPREHENSION_MID_CARD", 52);
        SXY sxyA0054 = A00("LOL_DAILY_DROP_STORY", 53);
        SXY sxyA0055 = A00("MEMORIES_STORY", 54);
        SXY sxyA0056 = A00("MESSENGER_THREAD_STORY", 55);
        SXY sxyA0057 = A00("MOMENTS_STORY", 56);
        A04 = sxyA0057;
        SXY sxyA0058 = A00("MULTI_AUTHOR_GENERATED_STORY", 57);
        SXY sxyA0059 = A00("MULTI_AUTHOR_STORY", 58);
        SXY sxyA0060 = A00("MUSIC_MIXTAPE_STORY", 59);
        SXY sxyA0061 = A00("MUSIC_STORY_MID_CARD", 60);
        SXY sxyA0062 = A00("M_GROUP_STORY", 61);
        SXY sxyA0063 = A00("NATIVE_TEMPLATES_GENERATED_STORY", 62);
        SXY sxyA0064 = A00("NEW_FRIENDSHIP_STORY", 63);
        SXY sxyA0065 = A00("NULL_HEADS", 64);
        SXY sxyA0066 = A00("NULL_STATE_STORY", 65);
        SXY sxyA0067 = A00("NUX_PROFILE_PICTURE_POG", 66);
        SXY sxyA0068 = A00("ONE_BY_ONE_MID_CARD", 67);
        SXY sxyA0069 = A00("ONLINE_NOW_STORY", 68);
        SXY sxyA0070 = A00("OPTIMISTIC_STORY", 69);
        SXY sxyA0071 = A00("PAGE_GENERATED_STORY", 70);
        SXY sxyA0072 = A00("PAGE_INSIGHTS_STORY", 71);
        SXY sxyA0073 = A00("PAGE_PALS_STORY", 72);
        SXY sxyA0074 = A00("PAGE_STORY", 73);
        A05 = sxyA0074;
        SXY sxyA0075 = A00("PREDICTION_STORY_RESULTS", 74);
        SXY sxyA0076 = A00("PRODUCTION_POG_STORY", 75);
        SXY sxyA0077 = A00("PROFESSIONAL_STORY", 76);
        SXY sxyA0078 = A00("PROFILE_PLUS_STORY", 77);
        SXY sxyA0079 = A00("PROMOTION_GENERATED_STORY", 78);
        SXY sxyA0080 = A00("PROMOTION_STORY", 79);
        SXY sxyA0081 = A00("PYMK_GENERATED_STORY", 80);
        SXY sxyA0082 = A00("PYMK_PROFILE_FORWARD_STORY", 81);
        SXY sxyA0083 = A00("PYMK_STORY", 82);
        SXY sxyA0084 = A00("QUICK_PROMOTION_STORY_VIEWER_ONLY_STORY", 83);
        SXY sxyA0085 = A00("REPLY_STORY", 84);
        SXY sxyA0086 = A00("SCHOOL_COMMUNITY_STORY", 85);
        SXY sxyA0087 = A00("SC_INDIA_FRIENDING_CTA_STORY", 86);
        SXY sxyA0088 = A00("SELF_BIRTHDAY_STORY", 87);
        SXY sxyA0089 = A00("SHARED_ADMINED_ADDITIONAL_PROFILE_STORY", 88);
        SXY sxyA0090 = A00("SHARED_CHANNEL_STORY", 89);
        SXY sxyA0091 = A00("SHARED_PAGE_STORY", 90);
        SXY sxyA0092 = A00("SHARED_PROFILE_PLUS_STORY", 91);
        SXY sxyA0093 = A00("SHARED_REPLY_STORY", 92);
        SXY sxyA0094 = A00("SHARED_USER_STORY", 93);
        SXY sxyA0095 = A00("SHARED_WITH_YOU", 94);
        SXY sxyA0096 = A00("STICKER_AGGREGATED_GENERATED_STORY", 95);
        SXY sxyA0097 = A00("STICKER_AGGREGATED_STORY", 96);
        SXY sxyA0098 = A00("STORIES_END_CARD", 97);
        SXY sxyA0099 = A00("STORIES_IG_XPOSTING_MID_CARD", 98);
        SXY sxyA00100 = A00("STORIES_READER_MID_CARD_UPSELL", 99);
        SXY sxyA00101 = A00("STORIES_READER_POG_UPSELL", 100);
        SXY sxyA00102 = A00("STORY", 101);
        A06 = sxyA00102;
        SXY sxyA00103 = A00("STORY_AUTOPLAY_MID_CARD", 102);
        SXY sxyA00104 = A00("STORY_NUX", 103);
        SXY sxyA00105 = A00("STORY_QP_RMS_MIDCARD", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        SXY sxyA00106 = A00("STORY_REQUEST_MID_CARD", 105);
        SXY sxyA00107 = A00("STORY_VIEWER_ONLY_GENERATED_STORY", 106);
        SXY sxyA00108 = A00("SUGGESTED_AGGREGATED_STORY", 107);
        SXY sxyA00109 = A00("TOPIC_STORY", MinidumpReader.MODULE_FULL_SIZE);
        SXY sxyA00110 = A00("TOP_CONTENT_STORY", 109);
        SXY sxyA00111 = A00("UNPUBLISHED_STORY", 110);
        SXY sxyA00112 = A00("UNREAD_MESSAGES_STORY", 111);
        SXY sxyA00113 = A00("WAS_LIVE", 112);
        SXY[] sxyArr = new SXY[113];
        System.arraycopy(new SXY[]{sxyA00, sxyA002, sxyA003, sxyA004, sxyA005, sxyA006, sxyA007, sxyA008, sxyA009, sxyA0010, sxyA0011, sxyA0012, sxyA0013, sxyA0014, sxyA0015, sxyA0016, sxyA0017, sxyA0018, sxyA0019, sxyA0020, sxyA0021, sxyA0022, sxyA0023, sxyA0024, sxyA0025, sxyA0026, sxyA0027}, 0, sxyArr, 0, 27);
        System.arraycopy(new SXY[]{sxyA0028, sxyA0029, sxyA0030, sxyA0031, sxyA0032, sxyA0033, sxyA0034, sxyA0035, sxyA0036, sxyA0037, sxyA0038, sxyA0039, sxyA0040, sxyA0041, sxyA0042, sxyA0043, sxyA0044, sxyA0045, sxyA0046, sxyA0047, sxyA0048, sxyA0049, sxyA0050, sxyA0051, sxyA0052, sxyA0053, sxyA0054}, 0, sxyArr, 27, 27);
        System.arraycopy(new SXY[]{sxyA0055, sxyA0056, sxyA0057, sxyA0058, sxyA0059, sxyA0060, sxyA0061, sxyA0062, sxyA0063, sxyA0064, sxyA0065, sxyA0066, sxyA0067, sxyA0068, sxyA0069, sxyA0070, sxyA0071, sxyA0072, sxyA0073, sxyA0074, sxyA0075, sxyA0076, sxyA0077, sxyA0078, sxyA0079, sxyA0080, sxyA0081}, 0, sxyArr, 54, 27);
        System.arraycopy(new SXY[]{sxyA0082, sxyA0083, sxyA0084, sxyA0085, sxyA0086, sxyA0087, sxyA0088, sxyA0089, sxyA0090, sxyA0091, sxyA0092, sxyA0093, sxyA0094, sxyA0095, sxyA0096, sxyA0097, sxyA0098, sxyA0099, sxyA00100, sxyA00101, sxyA00102, sxyA00103, sxyA00104, sxyA00105, sxyA00106, sxyA00107, sxyA00108}, 0, sxyArr, 81, 27);
        System.arraycopy(new SXY[]{sxyA00109, sxyA00110, sxyA00111, sxyA00112, sxyA00113}, 0, sxyArr, MinidumpReader.MODULE_FULL_SIZE, 5);
        A00 = sxyArr;
    }

    public SXY(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXY A00(String str, int i) {
        return new SXY(str, i, str);
    }

    public static SXY valueOf(String str) {
        return (SXY) Enum.valueOf(SXY.class, str);
    }

    public static SXY[] values() {
        return (SXY[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
