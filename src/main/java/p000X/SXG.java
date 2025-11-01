package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXG {
    public static final /* synthetic */ SXG[] A00;
    public static final SXG A01;
    public final String serverValue;

    static {
        SXG sxgA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxgA00;
        SXG sxgA002 = A00("ACTIVITY_UPDATES_STORY", 1);
        SXG sxgA003 = A00("ADD_PREDICTION_MID_CARD", 2);
        SXG sxgA004 = A00("ADD_TO_STORY", 3);
        SXG sxgA005 = A00("ADD_TO_STORY_MID_CARD", 4);
        SXG sxgA006 = A00("ADMINED_ADDITIONAL_PROFILE_STORY", 5);
        SXG sxgA007 = A00("ADV_PRO_UPSELL", 6);
        SXG sxgA008 = A00("AGGREGATED_BIRTHDAY_STORY", 7);
        SXG sxgA009 = A00("AGGREGATED_STORY", 8);
        SXG sxgA0010 = A00("ARCHIVED_STORY", 9);
        SXG sxgA0011 = A00("BIRTHDAY_GENERATED_STORY", 10);
        SXG sxgA0012 = A00("BIRTHDAY_STORY", 11);
        SXG sxgA0013 = A00("BIRTHDAY_WALLPOST_GENERATED_STORY", 12);
        SXG sxgA0014 = A00("BUCKET_FEEDBACK_STORY", 13);
        SXG sxgA0015 = A00("CHANNEL_BUCKET", 14);
        SXG sxgA0016 = A00("CHANNEL_GENERATED_STORY", 15);
        SXG sxgA0017 = A00("CHANNEL_STORY", 16);
        SXG sxgA0018 = A00("CHRONOLOGICALLY_AGGREGATED_STORY", 17);
        SXG sxgA0019 = A00("CONTACT_IMPORTER_STORY", 18);
        SXG sxgA0020 = A00("CONVERSATION_STARTER_STORY", 19);
        SXG sxgA0021 = A00("COVID_SUPPORT", 20);
        SXG sxgA0022 = A00("COVID_SUPPORT_GENERATED_STORY", 21);
        SXG sxgA0023 = A00("CREW_STORY", 22);
        SXG sxgA0024 = A00("DEPTH_PLAYGROUND_GENERATED_STORY", 23);
        SXG sxgA0025 = A00("DIRECT", 24);
        SXG sxgA0026 = A00("DIRECT_NUX", 25);
        SXG sxgA0027 = A00("DUMMY_SELF_BUCKET", 26);
        SXG sxgA0028 = A00("EVENT_STORY", 27);
        SXG sxgA0029 = A00("FEATURED_HIGHLIGHTS_STORY", 28);
        SXG sxgA0030 = A00("FRIENDVERSARY_STORY", 29);
        SXG sxgA0031 = A00("FRIEND_COMMENTS_STORY", 30);
        SXG sxgA0032 = A00("FRIEND_GROUP_STORY", 31);
        SXG sxgA0033 = A00("FRIEND_REQUEST_STORY", 32);
        SXG sxgA0034 = A00("FX_FB_STORIES_CROSS_POSTING_AFTER_SELFVIEW_QP", 33);
        SXG sxgA0035 = A00("GEMSTONE_STORY", 34);
        SXG sxgA0036 = A00("GOODWILL_GENERATED_STORY", 35);
        SXG sxgA0037 = A00("GOODWILL_STORY", 36);
        SXG sxgA0038 = A00("GROUP_DIRECT", 37);
        SXG sxgA0039 = A00("GROUP_PALS_STORY", 38);
        SXG sxgA0040 = A00("GROUP_PROMPT_STORY", 39);
        SXG sxgA0041 = A00("GROUP_STORY", 40);
        SXG sxgA0042 = A00("GROUP_USER_STORY", 41);
        SXG sxgA0043 = A00("HASHTAG_GENERATED_STORY", 42);
        SXG sxgA0044 = A00("HASHTAG_STORY", 43);
        SXG sxgA0045 = A00("HIGHLIGHTED_STORY", 44);
        SXG sxgA0046 = A00("HIGHLIGHT_DELIVERY_BUCKET", 45);
        SXG sxgA0047 = A00("IMBE_STORY", 46);
        SXG sxgA0048 = A00("INCOMING_POKES_STORY", 47);
        SXG sxgA0049 = A00("LAST_CHANCE_STORY", 48);
        SXG sxgA0050 = A00("LIVE_STORY", 49);
        SXG sxgA0051 = A00("LOCAL_EVENT_RSVP_STORY", 50);
        SXG sxgA0052 = A00("LOCAL_TRENDING_EVENTS_STORY", 51);
        SXG sxgA0053 = A00("LOCKED_PROFILE_COMPREHENSION_MID_CARD", 52);
        SXG sxgA0054 = A00("LOL_DAILY_DROP_STORY", 53);
        SXG sxgA0055 = A00("MEMORIES_STORY", 54);
        SXG sxgA0056 = A00("MESSENGER_THREAD_STORY", 55);
        SXG sxgA0057 = A00("MOMENTS_STORY", 56);
        SXG sxgA0058 = A00("MULTI_AUTHOR_GENERATED_STORY", 57);
        SXG sxgA0059 = A00("MULTI_AUTHOR_STORY", 58);
        SXG sxgA0060 = A00("MUSIC_MIXTAPE_STORY", 59);
        SXG sxgA0061 = A00("MUSIC_STORY_MID_CARD", 60);
        SXG sxgA0062 = A00("M_GROUP_STORY", 61);
        SXG sxgA0063 = A00("NATIVE_TEMPLATES_GENERATED_STORY", 62);
        SXG sxgA0064 = A00("NEW_FRIENDSHIP_STORY", 63);
        SXG sxgA0065 = A00("NULL_HEADS", 64);
        SXG sxgA0066 = A00("NULL_STATE_STORY", 65);
        SXG sxgA0067 = A00("NUX_PROFILE_PICTURE_POG", 66);
        SXG sxgA0068 = A00("ONE_BY_ONE_MID_CARD", 67);
        SXG sxgA0069 = A00("ONLINE_NOW_STORY", 68);
        SXG sxgA0070 = A00("OPTIMISTIC_STORY", 69);
        SXG sxgA0071 = A00("PAGE_GENERATED_STORY", 70);
        SXG sxgA0072 = A00("PAGE_INSIGHTS_STORY", 71);
        SXG sxgA0073 = A00("PAGE_PALS_STORY", 72);
        SXG sxgA0074 = A00("PAGE_STORY", 73);
        SXG sxgA0075 = A00("PREDICTION_STORY_RESULTS", 74);
        SXG sxgA0076 = A00("PRODUCTION_POG_STORY", 75);
        SXG sxgA0077 = A00("PROFESSIONAL_STORY", 76);
        SXG sxgA0078 = A00("PROFILE_PLUS_STORY", 77);
        SXG sxgA0079 = A00("PROMOTION_GENERATED_STORY", 78);
        SXG sxgA0080 = A00("PROMOTION_STORY", 79);
        SXG sxgA0081 = A00("PYMK_GENERATED_STORY", 80);
        SXG sxgA0082 = A00("PYMK_PROFILE_FORWARD_STORY", 81);
        SXG sxgA0083 = A00("PYMK_STORY", 82);
        SXG sxgA0084 = A00("QUICK_PROMOTION_STORY_VIEWER_ONLY_STORY", 83);
        SXG sxgA0085 = A00("REPLY_STORY", 84);
        SXG sxgA0086 = A00("SCHOOL_COMMUNITY_STORY", 85);
        SXG sxgA0087 = A00("SC_INDIA_FRIENDING_CTA_STORY", 86);
        SXG sxgA0088 = A00("SELF_BIRTHDAY_STORY", 87);
        SXG sxgA0089 = A00("SHARED_ADMINED_ADDITIONAL_PROFILE_STORY", 88);
        SXG sxgA0090 = A00("SHARED_CHANNEL_STORY", 89);
        SXG sxgA0091 = A00("SHARED_PAGE_STORY", 90);
        SXG sxgA0092 = A00("SHARED_PROFILE_PLUS_STORY", 91);
        SXG sxgA0093 = A00("SHARED_REPLY_STORY", 92);
        SXG sxgA0094 = A00("SHARED_USER_STORY", 93);
        SXG sxgA0095 = A00("SHARED_WITH_YOU", 94);
        SXG sxgA0096 = A00("STICKER_AGGREGATED_GENERATED_STORY", 95);
        SXG sxgA0097 = A00("STICKER_AGGREGATED_STORY", 96);
        SXG sxgA0098 = A00("STORIES_END_CARD", 97);
        SXG sxgA0099 = A00("STORIES_IG_XPOSTING_MID_CARD", 98);
        SXG sxgA00100 = A00("STORIES_READER_MID_CARD_UPSELL", 99);
        SXG sxgA00101 = A00("STORIES_READER_POG_UPSELL", 100);
        SXG sxgA00102 = A00("STORY", 101);
        SXG sxgA00103 = A00("STORY_AUTOPLAY_MID_CARD", 102);
        SXG sxgA00104 = A00("STORY_NUX", 103);
        SXG sxgA00105 = A00("STORY_QP_RMS_MIDCARD", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        SXG sxgA00106 = A00("STORY_REQUEST_MID_CARD", 105);
        SXG sxgA00107 = A00("STORY_VIEWER_ONLY_GENERATED_STORY", 106);
        SXG sxgA00108 = A00("SUGGESTED_AGGREGATED_STORY", 107);
        SXG sxgA00109 = A00("TOPIC_STORY", MinidumpReader.MODULE_FULL_SIZE);
        SXG sxgA00110 = A00("TOP_CONTENT_STORY", 109);
        SXG sxgA00111 = A00("UNPUBLISHED_STORY", 110);
        SXG sxgA00112 = A00("UNREAD_MESSAGES_STORY", 111);
        SXG sxgA00113 = A00("WAS_LIVE", 112);
        SXG[] sxgArr = new SXG[113];
        System.arraycopy(new SXG[]{sxgA00, sxgA002, sxgA003, sxgA004, sxgA005, sxgA006, sxgA007, sxgA008, sxgA009, sxgA0010, sxgA0011, sxgA0012, sxgA0013, sxgA0014, sxgA0015, sxgA0016, sxgA0017, sxgA0018, sxgA0019, sxgA0020, sxgA0021, sxgA0022, sxgA0023, sxgA0024, sxgA0025, sxgA0026, sxgA0027}, 0, sxgArr, 0, 27);
        System.arraycopy(new SXG[]{sxgA0028, sxgA0029, sxgA0030, sxgA0031, sxgA0032, sxgA0033, sxgA0034, sxgA0035, sxgA0036, sxgA0037, sxgA0038, sxgA0039, sxgA0040, sxgA0041, sxgA0042, sxgA0043, sxgA0044, sxgA0045, sxgA0046, sxgA0047, sxgA0048, sxgA0049, sxgA0050, sxgA0051, sxgA0052, sxgA0053, sxgA0054}, 0, sxgArr, 27, 27);
        System.arraycopy(new SXG[]{sxgA0055, sxgA0056, sxgA0057, sxgA0058, sxgA0059, sxgA0060, sxgA0061, sxgA0062, sxgA0063, sxgA0064, sxgA0065, sxgA0066, sxgA0067, sxgA0068, sxgA0069, sxgA0070, sxgA0071, sxgA0072, sxgA0073, sxgA0074, sxgA0075, sxgA0076, sxgA0077, sxgA0078, sxgA0079, sxgA0080, sxgA0081}, 0, sxgArr, 54, 27);
        System.arraycopy(new SXG[]{sxgA0082, sxgA0083, sxgA0084, sxgA0085, sxgA0086, sxgA0087, sxgA0088, sxgA0089, sxgA0090, sxgA0091, sxgA0092, sxgA0093, sxgA0094, sxgA0095, sxgA0096, sxgA0097, sxgA0098, sxgA0099, sxgA00100, sxgA00101, sxgA00102, sxgA00103, sxgA00104, sxgA00105, sxgA00106, sxgA00107, sxgA00108}, 0, sxgArr, 81, 27);
        System.arraycopy(new SXG[]{sxgA00109, sxgA00110, sxgA00111, sxgA00112, sxgA00113}, 0, sxgArr, MinidumpReader.MODULE_FULL_SIZE, 5);
        A00 = sxgArr;
    }

    public SXG(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXG A00(String str, int i) {
        return new SXG(str, i, str);
    }

    public static SXG valueOf(String str) {
        return (SXG) Enum.valueOf(SXG.class, str);
    }

    public static SXG[] values() {
        return (SXG[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
