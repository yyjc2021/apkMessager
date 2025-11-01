package p000X;

import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXC {
    public static final /* synthetic */ SXC[] A00;
    public final String serverValue;

    static {
        SXC sxcA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        SXC sxcA002 = A00("BLOKS_UNKNOWN", 1);
        SXC sxcA003 = A00("CASE_50", 2);
        SXC sxcA004 = A00("EVALUATION", 3);
        SXC sxcA005 = A00("FACEBOOK", 4);
        SXC sxcA006 = A00("FBLITE__COMPOSER_POST__WRITE_WITH_AI", 5);
        SXC sxcA007 = A00("FB_AD", 6);
        SXC sxcA008 = A00("FB_AI_CHARACTERS_STYLES_SELECTION", 7);
        SXC sxcA009 = A00("FB_AI_CHARACTER_CONTENT_MANAGEMENT", 8);
        SXC sxcA0010 = A00("FB_APPLUS_COVER_PHOTO", 9);
        SXC sxcA0011 = A00("FB_APPLUS_PROFILE_PIC", 10);
        SXC sxcA0012 = A00("FB_BIRTHDAY_CENTER", 11);
        SXC sxcA0013 = A00("FB_BIRTHDAY_IN_FAB", 12);
        SXC sxcA0014 = A00("FB_COMMENTS", 13);
        SXC sxcA0015 = A00("FB_COMMENT_SUMMARY", 14);
        SXC sxcA0016 = A00("FB_COMPOSER_STORIES", 15);
        SXC sxcA0017 = A00("FB_FAB", 16);
        SXC sxcA0018 = A00("FB_FEED", 17);
        SXC sxcA0019 = A00("FB_FEED_ATTRIBUTION", 18);
        SXC sxcA0020 = A00("FB_FEED_DEEP_DIVE", 19);
        SXC sxcA0021 = A00("FB_FEED_DETERMINISTIC_ENTRYPOINT", 20);
        SXC sxcA0022 = A00("FB_FEED_IMAGINE_ME", 21);
        SXC sxcA0023 = A00("FB_FEED_IMAGINE_QP", 22);
        SXC sxcA0024 = A00("FB_FEED_KADABRA_IMAGINE_QP", 23);
        SXC sxcA0025 = A00("FB_FEED_MIMICRY", 24);
        SXC sxcA0026 = A00("FB_FEED_MIMICRY_CTA", 25);
        SXC sxcA0027 = A00("FB_FEED_MIMICRY_QP", 26);
        SXC sxcA0028 = A00("FB_FEED_RESTYLE_QP", 27);
        SXC sxcA0029 = A00("FB_FEED_RESTYLE_QP_CHANGE_PHOTO", 28);
        SXC sxcA0030 = A00("FB_FEED_SATP", 29);
        SXC sxcA0031 = A00("FB_FEED_SILVERSTONE_IMAGINE_QP", 30);
        SXC sxcA0032 = A00("FB_FEED_SILVERSTONE_IMAGINE_VIDEO_QP", 31);
        SXC sxcA0033 = A00("FB_MARKETPLACE_COMPOSER", 32);
        SXC sxcA0034 = A00("FB_MESSENGER", 33);
        SXC sxcA0035 = A00("FB_NOTES_CREATION", 34);
        SXC sxcA0036 = A00("FB_NOTIF", 35);
        SXC sxcA0037 = A00("FB_POG", 36);
        SXC sxcA0038 = A00("FB_PROFILE", 37);
        SXC sxcA0039 = A00("FB_SEARCH_AI_DISCOVER_MODULE", 38);
        SXC sxcA0040 = A00("FB_STORIES", 39);
        SXC sxcA0041 = A00("FB_STORIES_BACKDROP", 40);
        SXC sxcA0042 = A00("FB_STORIES_MIDCARD", 41);
        SXC sxcA0043 = A00("FB_STORIES_REPLY", 42);
        SXC sxcA0044 = A00("FB_STORIES_TRY_IMAGINE_STICKER", 43);
        SXC sxcA0045 = A00("FB_STORIES_VIEWER_ATTRIBUTION", 44);
        SXC sxcA0046 = A00("FB_VIDEO_CREATION", 45);
        SXC sxcA0047 = A00("IG_AI_CHARACTERS_CAPTION", 46);
        SXC sxcA0048 = A00("IG_AI_CHARACTERS_STYLES_SELECTION", 47);
        SXC sxcA0049 = A00("IG_AI_CHARACTER_CONTENT_MANAGEMENT", 48);
        SXC sxcA0050 = A00("IG_CALLING", 49);
        SXC sxcA0051 = A00("IG_CANVAS_CREATE_LONG_PRESS", 50);
        SXC sxcA0052 = A00("IG_CANVAS_INSPIRATION_COMPOSER", 51);
        SXC sxcA0053 = A00("IG_COLD_START_COMMENTS", 52);
        SXC sxcA0054 = A00("IG_COLD_START_COMMENTS_FEED", 53);
        SXC sxcA0055 = A00("IG_COLD_START_COMMENTS_STORIES", 54);
        SXC sxcA0056 = A00("IG_COMMENTS", 55);
        SXC sxcA0057 = A00("IG_COMPOSER_GALLERY", 56);
        SXC sxcA0058 = A00("IG_CONNECT_2025_DEEPLINK", 57);
        SXC sxcA0059 = A00("IG_DIRECT", 58);
        SXC sxcA0060 = A00("IG_DIRECT_AI_LOOKUP", 59);
        SXC sxcA0061 = A00("IG_DIRECT_CELEBRATION_INTENT", 60);
        SXC sxcA0062 = A00("IG_DIRECT_GROUP_CHAT_IMAGE", 61);
        SXC sxcA0063 = A00("IG_DIRECT_INTENT_DETECTION_MESSAGE_LONG_PRESS", 62);
        SXC sxcA0064 = A00("IG_DIRECT_INTENT_DETECTION_MUSTACHE_TEXT", 63);
        SXC sxcA0065 = A00("IG_DIRECT_THEMES", 64);
        SXC sxcA0066 = A00("IG_FEED_COMPOSER", 65);
        SXC sxcA0067 = A00("IG_MEMU_IN_FEED_MIMICRY", 66);
        SXC sxcA0068 = A00("IG_MEMU_IN_FEED_STORY_MIMICRY", 67);
        SXC sxcA0069 = A00("IG_NETEGO_SILVERSTONE_IMAGINE_QP", 68);
        SXC sxcA0070 = A00("IG_POST_CAPTION", 69);
        SXC sxcA0071 = A00("IG_PROFILE", 70);
        SXC sxcA0072 = A00("IG_REELS_COMPOSER", 71);
        SXC sxcA0073 = A00("IG_STICKER_TRAY", 72);
        SXC sxcA0074 = A00("IG_STORIES", 73);
        SXC sxcA0075 = A00("IG_STORIES_CONTEXTUAL_BACKGROUND_FEED_RESHARE", 74);
        SXC sxcA0076 = A00("IG_STORIES_CONTEXTUAL_BACKGROUND_MUSIC", 75);
        SXC sxcA0077 = A00("IG_STORIES_CONTEXTUAL_BACKGROUND_REELS", 76);
        SXC sxcA0078 = A00("IG_STORIES_CONTEXTUAL_BACKGROUND_STORY_RESHARE", 77);
        SXC sxcA0079 = A00("IG_STORIES_CONTEXTUAL_BACKGROUND_TEXT_CREATE", 78);
        SXC sxcA0080 = A00("IG_STORIES_IMAGE", 79);
        SXC sxcA0081 = A00("IG_STORIES_REPLY", 80);
        SXC sxcA0082 = A00("MARKETPLACE_DEEP_DIVE", 81);
        SXC sxcA0083 = A00("MBS_COMPOSER", 82);
        SXC sxcA0084 = A00("MESSENGER", 83);
        SXC sxcA0085 = A00("MESSENGER_AI_LOOKUP", 84);
        SXC sxcA0086 = A00("MSGR_AI_STUDIO_AVATAR_IMAGE", 85);
        SXC sxcA0087 = A00("MSGR_CALLING", 86);
        SXC sxcA0088 = A00("MSGR_CANVAS_CREATE_LONG_PRESS", 87);
        SXC sxcA0089 = A00("MSGR_CANVAS_INSPIRATION_COMPOSER", 88);
        SXC sxcA0090 = A00("MSGR_CELERATION_INTENT", 89);
        SXC sxcA0091 = A00("MSGR_COMPOSER_GALLERY", 90);
        SXC sxcA0092 = A00("MSGR_GROUP_CHAT_IMAGE", 91);
        SXC sxcA0093 = A00("MSGR_INTENT_DETECTION_MESSAGE_LONG_PRESS", 92);
        SXC sxcA0094 = A00("MSGR_INTENT_DETECTION_MUSTACHE_NUX", 93);
        SXC sxcA0095 = A00("MSGR_MEDIA_EDITOR", 94);
        SXC sxcA0096 = A00("MSGR_META_AI_THREAD_DETERMINISTIC_ENTRYPOINT", 95);
        SXC sxcA0097 = A00("MSGR_STORIES", 96);
        SXC sxcA0098 = A00("MSGR_THEMES", 97);
        SXC sxcA0099 = A00("REFERENCE_IOS", 98);
        SXC sxcA00100 = A00("SILVERSTONE", 99);
        SXC sxcA00101 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 100);
        SXC sxcA00102 = A00("WHATSAPP", 101);
        SXC sxcA00103 = A00("WHATSAPP_AI_AR_CALLING", 102);
        SXC sxcA00104 = A00("WHATSAPP_AI_CHAT_THEMES", 103);
        SXC sxcA00105 = A00("WHATSAPP_AI_CHAT_WALLPAPERS", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        SXC sxcA00106 = A00("WHATSAPP_ATTACHMENT_TRAY", 105);
        SXC[] sxcArr = new SXC[106];
        System.arraycopy(new SXC[]{sxcA00, sxcA002, sxcA003, sxcA004, sxcA005, sxcA006, sxcA007, sxcA008, sxcA009, sxcA0010, sxcA0011, sxcA0012, sxcA0013, sxcA0014, sxcA0015, sxcA0016, sxcA0017, sxcA0018, sxcA0019, sxcA0020, sxcA0021, sxcA0022, sxcA0023, sxcA0024, sxcA0025, sxcA0026, sxcA0027}, 0, sxcArr, 0, 27);
        System.arraycopy(new SXC[]{sxcA0028, sxcA0029, sxcA0030, sxcA0031, sxcA0032, sxcA0033, sxcA0034, sxcA0035, sxcA0036, sxcA0037, sxcA0038, sxcA0039, sxcA0040, sxcA0041, sxcA0042, sxcA0043, sxcA0044, sxcA0045, sxcA0046, sxcA0047, sxcA0048, sxcA0049, sxcA0050, sxcA0051, sxcA0052, sxcA0053, sxcA0054}, 0, sxcArr, 27, 27);
        System.arraycopy(new SXC[]{sxcA0055, sxcA0056, sxcA0057, sxcA0058, sxcA0059, sxcA0060, sxcA0061, sxcA0062, sxcA0063, sxcA0064, sxcA0065, sxcA0066, sxcA0067, sxcA0068, sxcA0069, sxcA0070, sxcA0071, sxcA0072, sxcA0073, sxcA0074, sxcA0075, sxcA0076, sxcA0077, sxcA0078, sxcA0079, sxcA0080, sxcA0081}, 0, sxcArr, 54, 27);
        System.arraycopy(new SXC[]{sxcA0082, sxcA0083, sxcA0084, sxcA0085, sxcA0086, sxcA0087, sxcA0088, sxcA0089, sxcA0090, sxcA0091, sxcA0092, sxcA0093, sxcA0094, sxcA0095, sxcA0096, sxcA0097, sxcA0098, sxcA0099, sxcA00100, sxcA00101, sxcA00102, sxcA00103, sxcA00104, sxcA00105, sxcA00106}, 0, sxcArr, 81, 25);
        A00 = sxcArr;
    }

    public SXC(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXC A00(String str, int i) {
        return new SXC(str, i, str);
    }

    public static SXC valueOf(String str) {
        return (SXC) Enum.valueOf(SXC.class, str);
    }

    public static SXC[] values() {
        return (SXC[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
