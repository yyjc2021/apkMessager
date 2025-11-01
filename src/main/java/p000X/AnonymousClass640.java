package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.640, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass640 implements AnonymousClass088 {
    public static final /* synthetic */ AnonymousClass640[] A00;
    public static final AnonymousClass640 A01;
    public static final AnonymousClass640 A02;
    public static final AnonymousClass640 A03;
    public static final AnonymousClass640 A04;
    public static final AnonymousClass640 A05;
    public static final AnonymousClass640 A06;
    public static final AnonymousClass640 A07;
    public static final AnonymousClass640 A08;
    public static final AnonymousClass640 A09;
    public static final AnonymousClass640 A0A;
    public static final AnonymousClass640 A0B;
    public static final AnonymousClass640 A0C;
    public static final AnonymousClass640 A0D;
    public static final AnonymousClass640 A0E;
    public static final AnonymousClass640 A0F;
    public static final AnonymousClass640 A0G;
    public static final AnonymousClass640 A0H;
    public static final AnonymousClass640 A0I;
    public static final AnonymousClass640 A0J;
    public static final AnonymousClass640 A0K;
    public static final AnonymousClass640 A0L;
    public static final AnonymousClass640 A0M;
    public static final AnonymousClass640 A0N;
    public static final AnonymousClass640 A0O;
    public final long mValue;

    static {
        AnonymousClass640 anonymousClass640 = new AnonymousClass640(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, -1L);
        A0N = anonymousClass640;
        AnonymousClass640 anonymousClass6402 = new AnonymousClass640("TEXT_MESSAGE", 1, 0L);
        A0L = anonymousClass6402;
        AnonymousClass640 anonymousClass6403 = new AnonymousClass640("MESSAGE_REACTION", 2, 1L);
        A0H = anonymousClass6403;
        AnonymousClass640 anonymousClass6404 = new AnonymousClass640("UNSEND_MESSAGE", 3, 2L);
        A0O = anonymousClass6404;
        AnonymousClass640 anonymousClass6405 = new AnonymousClass640("FORWARDED_MESSAGE", 4, 3L);
        A04 = anonymousClass6405;
        AnonymousClass640 anonymousClass6406 = new AnonymousClass640("REPLY_MESSAGE", 5, 4L);
        A0J = anonymousClass6406;
        AnonymousClass640 anonymousClass6407 = new AnonymousClass640("SECURE_MEDIA_MESSAGE", 6, 5L);
        A0K = anonymousClass6407;
        AnonymousClass640 anonymousClass6408 = new AnonymousClass640("MESSAGE_REQUEST", 7, 6L);
        A0I = anonymousClass6408;
        AnonymousClass640 anonymousClass6409 = new AnonymousClass640("THREAD_NAME_UPDATE", 8, 7L);
        A0M = anonymousClass6409;
        AnonymousClass640 anonymousClass64010 = new AnonymousClass640("CURRENT_USER_ADDED_TO_THREAD", 9, 8L);
        A02 = anonymousClass64010;
        AnonymousClass640 anonymousClass64011 = new AnonymousClass640("CURRENT_USER_REMOVED_FROM_THREAD", 10, 9L);
        A03 = anonymousClass64011;
        AnonymousClass640 anonymousClass64012 = new AnonymousClass640("GROUP_INVITE", 11, 10L);
        A06 = anonymousClass64012;
        AnonymousClass640 anonymousClass64013 = new AnonymousClass640("TEXT_MESSAGE_WITH_MENTION", 12, 11L);
        AnonymousClass640 anonymousClass64014 = new AnonymousClass640("BUMP_MESSAGE", 13, 12L);
        AnonymousClass640 anonymousClass64015 = new AnonymousClass640("EDIT_MESSAGE", 14, 13L);
        AnonymousClass640 anonymousClass64016 = new AnonymousClass640("REPLY_REMINDER", 15, 14L);
        AnonymousClass640 anonymousClass64017 = new AnonymousClass640("POLL_CREATION", 16, 15L);
        AnonymousClass640 anonymousClass64018 = new AnonymousClass640("POLL_UPDATE", 17, 16L);
        AnonymousClass640 anonymousClass64019 = new AnonymousClass640("RESONANCE", 18, 17L);
        AnonymousClass640 anonymousClass64020 = new AnonymousClass640("ADMIN_NOTIFICATION", 19, 18L);
        A01 = anonymousClass64020;
        AnonymousClass640 anonymousClass64021 = new AnonymousClass640("IG_RAVEN_ACTION", 20, 19L);
        A0C = anonymousClass64021;
        AnonymousClass640 anonymousClass64022 = new AnonymousClass640("MSG_EXTERNAL_LINK_SHARE_AS_REPLY", 21, 20L);
        AnonymousClass640 anonymousClass64023 = new AnonymousClass640("IG_MEDIA_SHARE", 22, 21L);
        A09 = anonymousClass64023;
        AnonymousClass640 anonymousClass64024 = new AnonymousClass640("IG_STORY_SHARE", 23, 22L);
        A0G = anonymousClass64024;
        AnonymousClass640 anonymousClass64025 = new AnonymousClass640("IG_STORY_MENTION", 24, 23L);
        A0D = anonymousClass64025;
        AnonymousClass640 anonymousClass64026 = new AnonymousClass640("GENERIC_FALLBACK", 25, 24L);
        A05 = anonymousClass64026;
        AnonymousClass640 anonymousClass64027 = new AnonymousClass640("IG_SINGLE_IMAGE_POST_SHARE", 26, 1000L);
        AnonymousClass640 anonymousClass64028 = new AnonymousClass640("IG_MULTIPOST_SHARE", 27, 1001L);
        A0A = anonymousClass64028;
        AnonymousClass640 anonymousClass64029 = new AnonymousClass640("IG_STORY_REPLY", 28, 1002L);
        A0F = anonymousClass64029;
        AnonymousClass640 anonymousClass64030 = new AnonymousClass640("IG_STORY_PHOTO_SHARE", 29, 1003L);
        AnonymousClass640 anonymousClass64031 = new AnonymousClass640("IG_STORY_PHOTO_MENTION", 30, 1004L);
        AnonymousClass640 anonymousClass64032 = new AnonymousClass640("IG_CLIPS_SHARE", 31, 1005L);
        A07 = anonymousClass64032;
        AnonymousClass640 anonymousClass64033 = new AnonymousClass640("IG_SINGLE_VIDEO_POST_SHARE", 32, 1006L);
        AnonymousClass640 anonymousClass64034 = new AnonymousClass640("IG_STORY_VIDEO_SHARE", 33, 1007L);
        AnonymousClass640 anonymousClass64035 = new AnonymousClass640("IG_STORY_REACTION", 34, 1008L);
        A0E = anonymousClass64035;
        AnonymousClass640 anonymousClass64036 = new AnonymousClass640("IG_IGTV_SHARE", 35, 1009L);
        A08 = anonymousClass64036;
        AnonymousClass640 anonymousClass64037 = new AnonymousClass640("IG_SHOP_SHARE", 36, 1010L);
        AnonymousClass640 anonymousClass64038 = new AnonymousClass640("IG_PROFILE_SHARE", 37, 1011L);
        A0B = anonymousClass64038;
        AnonymousClass640 anonymousClass64039 = new AnonymousClass640("IG_STORY_PHOTO_HIGHLIGHT_SHARE", 38, 1012L);
        AnonymousClass640 anonymousClass64040 = new AnonymousClass640("IG_STORY_VIDEO_HIGHLIGHT_SHARE", 39, 1013L);
        AnonymousClass640 anonymousClass64041 = new AnonymousClass640("IG_STORY_VIDEO_MENTION", 40, 1014L);
        AnonymousClass640 anonymousClass64042 = new AnonymousClass640("IG_STORY_HIGHLIGHT_REPLY", 41, 1015L);
        AnonymousClass640 anonymousClass64043 = new AnonymousClass640("IG_STORY_HIGHLIGHT_REACTION", 42, 1016L);
        AnonymousClass640 anonymousClass64044 = new AnonymousClass640("IG_EXTERNAL_LINK", 43, 1017L);
        AnonymousClass640 anonymousClass64045 = new AnonymousClass640("IG_RECEIVER_FETCH", 44, 1018L);
        AnonymousClass640 anonymousClass64046 = new AnonymousClass640("FB_FEED_SHARE", 45, 2000L);
        AnonymousClass640 anonymousClass64047 = new AnonymousClass640("FB_STORY_REPLY", 46, 2001L);
        AnonymousClass640 anonymousClass64048 = new AnonymousClass640("FB_STORY_SHARE", 47, 2002L);
        AnonymousClass640 anonymousClass64049 = new AnonymousClass640("FB_STORY_MENTION", 48, 2003L);
        AnonymousClass640 anonymousClass64050 = new AnonymousClass640("FB_FEED_VIDEO_SHARE", 49, 2004L);
        AnonymousClass640 anonymousClass64051 = new AnonymousClass640("FB_GAMING_CUSTOM_UPDATE", 50, 2005L);
        AnonymousClass640 anonymousClass64052 = new AnonymousClass640("FB_PRODUCER_STORY_REPLY", 51, 2006L);
        AnonymousClass640 anonymousClass64053 = new AnonymousClass640("FB_EVENT", 52, 2007L);
        AnonymousClass640 anonymousClass64054 = new AnonymousClass640("FB_FEED_POST_PRIVATE_REPLY", 53, 2008L);
        AnonymousClass640 anonymousClass64055 = new AnonymousClass640("FB_SHORT", 54, 2009L);
        AnonymousClass640 anonymousClass64056 = new AnonymousClass640("FB_COMMENT_MENTION_SHARE", 55, 2010L);
        AnonymousClass640 anonymousClass64057 = new AnonymousClass640("FB_POST_MENTION", 56, 2013L);
        AnonymousClass640 anonymousClass64058 = new AnonymousClass640("MSG_EXTERNAL_LINK_SHARE", 57, 3000L);
        AnonymousClass640 anonymousClass64059 = new AnonymousClass640("MSG_P2P_PAYMENT", 58, 3001L);
        AnonymousClass640 anonymousClass64060 = new AnonymousClass640("MSG_LOCATION_SHARING", 59, 3002L);
        AnonymousClass640 anonymousClass64061 = new AnonymousClass640("MSG_LOCATION_SHARING_V2", 60, 3003L);
        AnonymousClass640 anonymousClass64062 = new AnonymousClass640("MSG_HIGHLIGHTS_TAB_FRIEND_UPDATES_REPLY", 61, 3004L);
        AnonymousClass640 anonymousClass64063 = new AnonymousClass640("MSG_HIGHLIGHTS_TAB_LOCAL_EVENT_REPLY", 62, 3005L);
        AnonymousClass640 anonymousClass64064 = new AnonymousClass640("MSG_RECEIVER_FETCH", 63, 3006L);
        AnonymousClass640 anonymousClass64065 = new AnonymousClass640("MSG_IG_MEDIA_SHARE", 64, 3007L);
        AnonymousClass640 anonymousClass64066 = new AnonymousClass640("MSG_GEN_AI_SEARCH_PLUGIN_RESPONSE", 65, 3008L);
        AnonymousClass640 anonymousClass64067 = new AnonymousClass640("MSG_REELS_LIST", 66, 3009L);
        AnonymousClass640 anonymousClass64068 = new AnonymousClass640("MSG_CONTACT", 67, 3010L);
        AnonymousClass640 anonymousClass64069 = new AnonymousClass640("MSG_THREADS_POST_SHARE", 68, 3011L);
        AnonymousClass640 anonymousClass64070 = new AnonymousClass640("MSG_FILE", 69, 3012L);
        AnonymousClass640 anonymousClass64071 = new AnonymousClass640("MSG_AVATAR_DETAILS", 70, 3013L);
        AnonymousClass640 anonymousClass64072 = new AnonymousClass640("MSG_AI_CONTACT", 71, 3014L);
        AnonymousClass640 anonymousClass64073 = new AnonymousClass640("MSG_MEMORIES_SHARE", 72, 3015L);
        AnonymousClass640 anonymousClass64074 = new AnonymousClass640("MSG_SHARED_ALBUM_REPLY", 73, 3016L);
        AnonymousClass640 anonymousClass64075 = new AnonymousClass640("MSG_SHARED_ALBUM", 74, 3017L);
        AnonymousClass640 anonymousClass64076 = new AnonymousClass640("MSG_OCCAMADILLO_XMA", 75, 3018L);
        AnonymousClass640 anonymousClass64077 = new AnonymousClass640("MSG_GEN_AI_SUBSCRIPTION", 76, 3021L);
        AnonymousClass640 anonymousClass64078 = new AnonymousClass640("MSG_GEN_AI_REMINDER", 77, 3022L);
        AnonymousClass640 anonymousClass64079 = new AnonymousClass640("MSG_GEN_AI_MEMU_ONBOARDING_RESPONSE", 78, 3023L);
        AnonymousClass640 anonymousClass64080 = new AnonymousClass640("MAGICAL_MESSENGER_PLACES", 79, 3024L);
        AnonymousClass640 anonymousClass64081 = new AnonymousClass640("MSG_RECEIVER_FETCH_FALLBACK", 80, 3025L);
        AnonymousClass640 anonymousClass64082 = new AnonymousClass640("MAGICAL_MESSENGER_TASKS", 81, 3026L);
        AnonymousClass640 anonymousClass64083 = new AnonymousClass640("MSG_NOTE_REPLY", 82, 3027L);
        AnonymousClass640 anonymousClass64084 = new AnonymousClass640("MSG_NOTE_MENTION", 83, 3028L);
        AnonymousClass640 anonymousClass64085 = new AnonymousClass640("GEN_AI_RICH_RESPONSE", 84, 3040L);
        AnonymousClass640 anonymousClass64086 = new AnonymousClass640("RTC_AUDIO_CALL", 85, 4000L);
        AnonymousClass640 anonymousClass64087 = new AnonymousClass640("RTC_VIDEO_CALL", 86, 4001L);
        AnonymousClass640 anonymousClass64088 = new AnonymousClass640("RTC_MISSED_AUDIO_CALL", 87, 4002L);
        AnonymousClass640 anonymousClass64089 = new AnonymousClass640("RTC_MISSED_VIDEO_CALL", 88, 4003L);
        AnonymousClass640 anonymousClass64090 = new AnonymousClass640("RTC_GROUP_AUDIO_CALL", 89, 4004L);
        AnonymousClass640 anonymousClass64091 = new AnonymousClass640("RTC_GROUP_VIDEO_CALL", 90, 4005L);
        AnonymousClass640 anonymousClass64092 = new AnonymousClass640("RTC_MISSED_GROUP_AUDIO_CALL", 91, 4006L);
        AnonymousClass640 anonymousClass64093 = new AnonymousClass640("RTC_MISSED_GROUP_VIDEO_CALL", 92, 4007L);
        AnonymousClass640 anonymousClass64094 = new AnonymousClass640("RTC_ONGOING_AUDIO_CALL", 93, 4008L);
        AnonymousClass640 anonymousClass64095 = new AnonymousClass640("RTC_ONGOING_VIDEO_CALL", 94, 4009L);
        AnonymousClass640 anonymousClass64096 = new AnonymousClass640("DATACLASS_SENDER_COPY", 95, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        AnonymousClass640[] anonymousClass640Arr = new AnonymousClass640[96];
        System.arraycopy(new AnonymousClass640[]{anonymousClass640, anonymousClass6402, anonymousClass6403, anonymousClass6404, anonymousClass6405, anonymousClass6406, anonymousClass6407, anonymousClass6408, anonymousClass6409, anonymousClass64010, anonymousClass64011, anonymousClass64012, anonymousClass64013, anonymousClass64014, anonymousClass64015, anonymousClass64016, anonymousClass64017, anonymousClass64018, anonymousClass64019, anonymousClass64020, anonymousClass64021, anonymousClass64022, anonymousClass64023, anonymousClass64024, anonymousClass64025, anonymousClass64026, anonymousClass64027}, 0, anonymousClass640Arr, 0, 27);
        System.arraycopy(new AnonymousClass640[]{anonymousClass64028, anonymousClass64029, anonymousClass64030, anonymousClass64031, anonymousClass64032, anonymousClass64033, anonymousClass64034, anonymousClass64035, anonymousClass64036, anonymousClass64037, anonymousClass64038, anonymousClass64039, anonymousClass64040, anonymousClass64041, anonymousClass64042, anonymousClass64043, anonymousClass64044, anonymousClass64045, anonymousClass64046, anonymousClass64047, anonymousClass64048, anonymousClass64049, anonymousClass64050, anonymousClass64051, anonymousClass64052, anonymousClass64053, anonymousClass64054}, 0, anonymousClass640Arr, 27, 27);
        System.arraycopy(new AnonymousClass640[]{anonymousClass64055, anonymousClass64056, anonymousClass64057, anonymousClass64058, anonymousClass64059, anonymousClass64060, anonymousClass64061, anonymousClass64062, anonymousClass64063, anonymousClass64064, anonymousClass64065, anonymousClass64066, anonymousClass64067, anonymousClass64068, anonymousClass64069, anonymousClass64070, anonymousClass64071, anonymousClass64072, anonymousClass64073, anonymousClass64074, anonymousClass64075, anonymousClass64076, anonymousClass64077, anonymousClass64078, anonymousClass64079, anonymousClass64080, anonymousClass64081}, 0, anonymousClass640Arr, 54, 27);
        System.arraycopy(new AnonymousClass640[]{anonymousClass64082, anonymousClass64083, anonymousClass64084, anonymousClass64085, anonymousClass64086, anonymousClass64087, anonymousClass64088, anonymousClass64089, anonymousClass64090, anonymousClass64091, anonymousClass64092, anonymousClass64093, anonymousClass64094, anonymousClass64095, anonymousClass64096}, 0, anonymousClass640Arr, 81, 15);
        A00 = anonymousClass640Arr;
    }

    public AnonymousClass640(String str, int i, long j) {
        this.mValue = j;
    }

    public static AnonymousClass640 valueOf(String str) {
        return (AnonymousClass640) Enum.valueOf(AnonymousClass640.class, str);
    }

    public static AnonymousClass640[] values() {
        return (AnonymousClass640[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
