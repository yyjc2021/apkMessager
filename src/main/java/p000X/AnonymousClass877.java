package p000X;

import com.facebook.proxygen.LigerSamplePolicy;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.877, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass877 implements AnonymousClass088 {
    public static final /* synthetic */ AnonymousClass877[] A00;
    public final long mValue;

    static {
        AnonymousClass877 anonymousClass877 = new AnonymousClass877("TEST", 0, -1L);
        AnonymousClass877 anonymousClass8772 = new AnonymousClass877("NONE", 1, 0L);
        AnonymousClass877 anonymousClass8773 = new AnonymousClass877("IG_SINGLE_IMAGE_POST_SHARE", 2, 1000L);
        AnonymousClass877 anonymousClass8774 = new AnonymousClass877("IG_MULTIPOST_SHARE", 3, 1001L);
        AnonymousClass877 anonymousClass8775 = new AnonymousClass877("IG_STORY_REPLY", 4, 1002L);
        AnonymousClass877 anonymousClass8776 = new AnonymousClass877("IG_STORY_PHOTO_SHARE", 5, 1003L);
        AnonymousClass877 anonymousClass8777 = new AnonymousClass877("IG_STORY_PHOTO_MENTION", 6, 1004L);
        AnonymousClass877 anonymousClass8778 = new AnonymousClass877("IG_CLIPS_SHARE", 7, 1005L);
        AnonymousClass877 anonymousClass8779 = new AnonymousClass877("IG_SINGLE_VIDEO_POST_SHARE", 8, 1006L);
        AnonymousClass877 anonymousClass87710 = new AnonymousClass877("IG_STORY_VIDEO_SHARE", 9, 1007L);
        AnonymousClass877 anonymousClass87711 = new AnonymousClass877("IG_STORY_REACTION", 10, 1008L);
        AnonymousClass877 anonymousClass87712 = new AnonymousClass877("IG_IGTV_SHARE", 11, 1009L);
        AnonymousClass877 anonymousClass87713 = new AnonymousClass877("IG_SHOP_SHARE", 12, 1010L);
        AnonymousClass877 anonymousClass87714 = new AnonymousClass877("IG_PROFILE_SHARE", 13, 1011L);
        AnonymousClass877 anonymousClass87715 = new AnonymousClass877("IG_STORY_PHOTO_HIGHLIGHT_SHARE", 14, 1012L);
        AnonymousClass877 anonymousClass87716 = new AnonymousClass877("IG_STORY_VIDEO_HIGHLIGHT_SHARE", 15, 1013L);
        AnonymousClass877 anonymousClass87717 = new AnonymousClass877("IG_STORY_VIDEO_MENTION", 16, 1014L);
        AnonymousClass877 anonymousClass87718 = new AnonymousClass877("IG_STORY_HIGHLIGHT_REPLY", 17, 1015L);
        AnonymousClass877 anonymousClass87719 = new AnonymousClass877("IG_STORY_HIGHLIGHT_REACTION", 18, 1016L);
        AnonymousClass877 anonymousClass87720 = new AnonymousClass877("IG_EXTERNAL_LINK", 19, 1017L);
        AnonymousClass877 anonymousClass87721 = new AnonymousClass877("IG_RECEIVER_FETCH", 20, 1018L);
        AnonymousClass877 anonymousClass87722 = new AnonymousClass877("IG_TEXT_POST_APP_SHARE", 21, 1019L);
        AnonymousClass877 anonymousClass87723 = new AnonymousClass877("IG_MULTI_MEDIA_RESPONSE", 22, 1020L);
        AnonymousClass877 anonymousClass87724 = new AnonymousClass877("FB_FEED_SHARE", 23, 2000L);
        AnonymousClass877 anonymousClass87725 = new AnonymousClass877("FB_STORY_REPLY", 24, 2001L);
        AnonymousClass877 anonymousClass87726 = new AnonymousClass877("FB_STORY_SHARE", 25, 2002L);
        AnonymousClass877 anonymousClass87727 = new AnonymousClass877("FB_STORY_MENTION", 26, 2003L);
        AnonymousClass877 anonymousClass87728 = new AnonymousClass877("FB_FEED_VIDEO_SHARE", 27, 2004L);
        AnonymousClass877 anonymousClass87729 = new AnonymousClass877("FB_GAMING_CUSTOM_UPDATE", 28, 2005L);
        AnonymousClass877 anonymousClass87730 = new AnonymousClass877("FB_PRODUCER_STORY_REPLY", 29, 2006L);
        AnonymousClass877 anonymousClass87731 = new AnonymousClass877("FB_EVENT", 30, 2007L);
        AnonymousClass877 anonymousClass87732 = new AnonymousClass877("FB_FEED_POST_PRIVATE_REPLY", 31, 2008L);
        AnonymousClass877 anonymousClass87733 = new AnonymousClass877("FB_SHORT", 32, 2009L);
        AnonymousClass877 anonymousClass87734 = new AnonymousClass877("FB_COMMENT_MENTION_SHARE", 33, 2010L);
        AnonymousClass877 anonymousClass87735 = new AnonymousClass877("FB_STORY_LWI_REPLY", 34, 2011L);
        AnonymousClass877 anonymousClass87736 = new AnonymousClass877("FB_COMMENT_SHARE", 35, 2012L);
        AnonymousClass877 anonymousClass87737 = new AnonymousClass877("FB_POST_MENTION", 36, 2013L);
        AnonymousClass877 anonymousClass87738 = new AnonymousClass877("FB_PROFILE_DIRECTORY_ITEM", 37, 2014L);
        AnonymousClass877 anonymousClass87739 = new AnonymousClass877("FB_FEED_POST_REACTION_REPLY", 38, 2015L);
        AnonymousClass877 anonymousClass87740 = new AnonymousClass877("FB_QUICKSNAP_REPLY", 39, 2016L);
        AnonymousClass877 anonymousClass87741 = new AnonymousClass877("MSG_EXTERNAL_LINK_SHARE", 40, 3000L);
        AnonymousClass877 anonymousClass87742 = new AnonymousClass877("MSG_P2P_PAYMENT", 41, 3001L);
        AnonymousClass877 anonymousClass87743 = new AnonymousClass877("MSG_LOCATION_SHARING", 42, 3002L);
        AnonymousClass877 anonymousClass87744 = new AnonymousClass877("MSG_LOCATION_SHARING_V2", 43, 3003L);
        AnonymousClass877 anonymousClass87745 = new AnonymousClass877("MSG_HIGHLIGHTS_TAB_FRIEND_UPDATES_REPLY", 44, 3004L);
        AnonymousClass877 anonymousClass87746 = new AnonymousClass877("MSG_HIGHLIGHTS_TAB_LOCAL_EVENT_REPLY", 45, 3005L);
        AnonymousClass877 anonymousClass87747 = new AnonymousClass877("MSG_RECEIVER_FETCH", 46, 3006L);
        AnonymousClass877 anonymousClass87748 = new AnonymousClass877("MSG_IG_MEDIA_SHARE", 47, 3007L);
        AnonymousClass877 anonymousClass87749 = new AnonymousClass877("MSG_GEN_AI_SEARCH_PLUGIN_RESPONSE", 48, 3008L);
        AnonymousClass877 anonymousClass87750 = new AnonymousClass877("MSG_REELS_LIST", 49, 3009L);
        AnonymousClass877 anonymousClass87751 = new AnonymousClass877("MSG_CONTACT", 50, 3010L);
        AnonymousClass877 anonymousClass87752 = new AnonymousClass877("MSG_THREADS_POST_SHARE", 51, 3011L);
        AnonymousClass877 anonymousClass87753 = new AnonymousClass877("MSG_FILE", 52, 3012L);
        AnonymousClass877 anonymousClass87754 = new AnonymousClass877("MSG_AVATAR_DETAILS", 53, 3013L);
        AnonymousClass877 anonymousClass87755 = new AnonymousClass877("MSG_AI_CONTACT", 54, 3014L);
        AnonymousClass877 anonymousClass87756 = new AnonymousClass877("MSG_MEMORIES_SHARE", 55, 3015L);
        AnonymousClass877 anonymousClass87757 = new AnonymousClass877("MSG_SHARED_ALBUM_REPLY", 56, 3016L);
        AnonymousClass877 anonymousClass87758 = new AnonymousClass877("MSG_SHARED_ALBUM", 57, 3017L);
        AnonymousClass877 anonymousClass87759 = new AnonymousClass877("MSG_OCCAMADILLO_XMA", 58, 3018L);
        AnonymousClass877 anonymousClass87760 = new AnonymousClass877("MSG_GEN_AI_1P_SEARCH_RESULT", 59, 3019L);
        AnonymousClass877 anonymousClass87761 = new AnonymousClass877("MSG_EARLY_ACCESS_FB_SHARE", 60, 3020L);
        AnonymousClass877 anonymousClass87762 = new AnonymousClass877("MSG_GEN_AI_SUBSCRIPTION", 61, 3021L);
        AnonymousClass877 anonymousClass87763 = new AnonymousClass877("MSG_GEN_AI_REMINDER", 62, 3022L);
        AnonymousClass877 anonymousClass87764 = new AnonymousClass877("MSG_GEN_AI_MEMU_ONBOARDING_RESPONSE", 63, 3023L);
        AnonymousClass877 anonymousClass87765 = new AnonymousClass877("MSG_MAGICAL_MESSENGER_PLACES", 64, 3024L);
        AnonymousClass877 anonymousClass87766 = new AnonymousClass877("MSG_RECEIVER_FETCH_FALLBACK", 65, 3025L);
        AnonymousClass877 anonymousClass87767 = new AnonymousClass877("MSG_MAGICAL_MESSENGER_TASKS", 66, 3026L);
        AnonymousClass877 anonymousClass87768 = new AnonymousClass877("MSG_NOTE_REPLY", 67, 3027L);
        AnonymousClass877 anonymousClass87769 = new AnonymousClass877("MSG_NOTE_MENTION", 68, 3028L);
        AnonymousClass877 anonymousClass87770 = new AnonymousClass877("MSG_PROMPT_REPLY", 69, 3029L);
        AnonymousClass877 anonymousClass87771 = new AnonymousClass877("MSG_GEN_AI_TASK", 70, 3030L);
        AnonymousClass877 anonymousClass87772 = new AnonymousClass877("MSG_GEN_AI_RICH_RESPONSE", 71, 3040L);
        AnonymousClass877 anonymousClass87773 = new AnonymousClass877("MSG_RECEIVER_FETCH_ENT_DELETED", 72, 3041L);
        AnonymousClass877 anonymousClass87774 = new AnonymousClass877("MSG_GEN_AI_APP_DOWNLOAD_LINK", 73, 3042L);
        AnonymousClass877 anonymousClass87775 = new AnonymousClass877("MSG_GEN_AI_ENTITY", 74, 3043L);
        AnonymousClass877 anonymousClass87776 = new AnonymousClass877("MSG_OPG_P2P_PAYMENT", 75, 3044L);
        AnonymousClass877 anonymousClass87777 = new AnonymousClass877("MSG_MARKETPLACE", 76, 3045L);
        AnonymousClass877 anonymousClass87778 = new AnonymousClass877("MSG_MUSIC_STICKER", 77, 3046L);
        AnonymousClass877 anonymousClass87779 = new AnonymousClass877("MSG_META_AI_DIGEST", 78, 3047L);
        AnonymousClass877 anonymousClass87780 = new AnonymousClass877("MSG_PHONE_NUMBER", 79, 3048L);
        AnonymousClass877 anonymousClass87781 = new AnonymousClass877("RTC_AUDIO_CALL", 80, 4000L);
        AnonymousClass877 anonymousClass87782 = new AnonymousClass877("RTC_VIDEO_CALL", 81, 4001L);
        AnonymousClass877 anonymousClass87783 = new AnonymousClass877("RTC_MISSED_AUDIO_CALL", 82, 4002L);
        AnonymousClass877 anonymousClass87784 = new AnonymousClass877("RTC_MISSED_VIDEO_CALL", 83, 4003L);
        AnonymousClass877 anonymousClass87785 = new AnonymousClass877("RTC_GROUP_AUDIO_CALL", 84, 4004L);
        AnonymousClass877 anonymousClass87786 = new AnonymousClass877("RTC_GROUP_VIDEO_CALL", 85, 4005L);
        AnonymousClass877 anonymousClass87787 = new AnonymousClass877("RTC_MISSED_GROUP_AUDIO_CALL", 86, 4006L);
        AnonymousClass877 anonymousClass87788 = new AnonymousClass877("RTC_MISSED_GROUP_VIDEO_CALL", 87, 4007L);
        AnonymousClass877 anonymousClass87789 = new AnonymousClass877("RTC_ONGOING_AUDIO_CALL", 88, 4008L);
        AnonymousClass877 anonymousClass87790 = new AnonymousClass877("RTC_ONGOING_VIDEO_CALL", 89, 4009L);
        AnonymousClass877 anonymousClass87791 = new AnonymousClass877("DATACLASS_SENDER_COPY", 90, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        AnonymousClass877 anonymousClass87792 = new AnonymousClass877("OC_AVATAR_STATIC_STICKER", 91, 6000L);
        AnonymousClass877 anonymousClass87793 = new AnonymousClass877("LIVE_LOCATION", 92, 7000L);
        AnonymousClass877[] anonymousClass877Arr = new AnonymousClass877[93];
        System.arraycopy(new AnonymousClass877[]{anonymousClass877, anonymousClass8772, anonymousClass8773, anonymousClass8774, anonymousClass8775, anonymousClass8776, anonymousClass8777, anonymousClass8778, anonymousClass8779, anonymousClass87710, anonymousClass87711, anonymousClass87712, anonymousClass87713, anonymousClass87714, anonymousClass87715, anonymousClass87716, anonymousClass87717, anonymousClass87718, anonymousClass87719, anonymousClass87720, anonymousClass87721, anonymousClass87722, anonymousClass87723, anonymousClass87724, anonymousClass87725, anonymousClass87726, anonymousClass87727}, 0, anonymousClass877Arr, 0, 27);
        System.arraycopy(new AnonymousClass877[]{anonymousClass87728, anonymousClass87729, anonymousClass87730, anonymousClass87731, anonymousClass87732, anonymousClass87733, anonymousClass87734, anonymousClass87735, anonymousClass87736, anonymousClass87737, anonymousClass87738, anonymousClass87739, anonymousClass87740, anonymousClass87741, anonymousClass87742, anonymousClass87743, anonymousClass87744, anonymousClass87745, anonymousClass87746, anonymousClass87747, anonymousClass87748, anonymousClass87749, anonymousClass87750, anonymousClass87751, anonymousClass87752, anonymousClass87753, anonymousClass87754}, 0, anonymousClass877Arr, 27, 27);
        System.arraycopy(new AnonymousClass877[]{anonymousClass87755, anonymousClass87756, anonymousClass87757, anonymousClass87758, anonymousClass87759, anonymousClass87760, anonymousClass87761, anonymousClass87762, anonymousClass87763, anonymousClass87764, anonymousClass87765, anonymousClass87766, anonymousClass87767, anonymousClass87768, anonymousClass87769, anonymousClass87770, anonymousClass87771, anonymousClass87772, anonymousClass87773, anonymousClass87774, anonymousClass87775, anonymousClass87776, anonymousClass87777, anonymousClass87778, anonymousClass87779, anonymousClass87780, anonymousClass87781}, 0, anonymousClass877Arr, 54, 27);
        System.arraycopy(new AnonymousClass877[]{anonymousClass87782, anonymousClass87783, anonymousClass87784, anonymousClass87785, anonymousClass87786, anonymousClass87787, anonymousClass87788, anonymousClass87789, anonymousClass87790, anonymousClass87791, anonymousClass87792, anonymousClass87793}, 0, anonymousClass877Arr, 81, 12);
        A00 = anonymousClass877Arr;
    }

    public AnonymousClass877(String str, int i, long j) {
        this.mValue = j;
    }

    public static AnonymousClass877 valueOf(String str) {
        return (AnonymousClass877) Enum.valueOf(AnonymousClass877.class, str);
    }

    public static AnonymousClass877[] values() {
        return (AnonymousClass877[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
