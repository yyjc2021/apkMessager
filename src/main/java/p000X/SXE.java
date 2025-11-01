package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXE {
    public static final /* synthetic */ SXE[] A00;
    public static final SXE A01;
    public final String serverValue;

    static {
        SXE sxeA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxeA00;
        SXE sxeA002 = A00("BUMP_ACTION_TYPE", 1);
        SXE sxeA003 = A00("BUMP_CHATROOM_STORY", 2);
        SXE sxeA004 = A00("BUMP_CLEAN_NATIVE_SIF", 3);
        SXE sxeA005 = A00("BUMP_COMMENT_FROM_MUTIPLE_OBJECTS", 4);
        SXE sxeA006 = A00("BUMP_CONNECTED_LIVE", 5);
        SXE sxeA007 = A00("BUMP_ENGAGEMENT_QP", 6);
        SXE sxeA008 = A00("BUMP_EXPLORE_FEED_WIDGET", 7);
        SXE sxeA009 = A00("BUMP_FIXED_QP_STORY", 8);
        SXE sxeA0010 = A00("BUMP_FROM_NOTIFICATION", 9);
        SXE sxeA0011 = A00("BUMP_FURTHER_EXTENDED_TIME_RANGE", 10);
        SXE sxeA0012 = A00("BUMP_HOISTED_STORY", 11);
        SXE sxeA0013 = A00("BUMP_HOT_CONVERSATION", 12);
        SXE sxeA0014 = A00("BUMP_IMAGE_NOT_LOADED", 13);
        SXE sxeA0015 = A00("BUMP_INTENTIONALLY_RESURFACE_SEEN_STORY", 14);
        SXE sxeA0016 = A00("BUMP_LIKE_ACTION", 15);
        SXE sxeA0017 = A00("BUMP_LIVE_VIDEO", 16);
        SXE sxeA0018 = A00("BUMP_NEW_APP", 17);
        SXE sxeA0019 = A00("BUMP_NEW_ATTACHED_PHOTO", 18);
        SXE sxeA0020 = A00("BUMP_NEW_STORY", 19);
        SXE sxeA0021 = A00("BUMP_NONE", 20);
        SXE sxeA0022 = A00("BUMP_OUT_OF_TIME_RANGE", 21);
        SXE sxeA0023 = A00("BUMP_PREMIUM_MUSIC_VIDEO", 22);
        SXE sxeA0024 = A00("BUMP_PRIVACY_UPDATED", 23);
        SXE sxeA0025 = A00("BUMP_READ", 24);
        SXE sxeA0026 = A00("BUMP_REVIVE_FROM_VIEWSTATE", 25);
        SXE sxeA0027 = A00("BUMP_SAVED", 26);
        SXE[] sxeArr = new SXE[43];
        System.arraycopy(new SXE[]{A00("BUMP_SCHEDULED_LIVE", 27), A00("BUMP_SHARE_COMPOSER_ABANDON", 28), A00("BUMP_SHORT_VPVD", 29), A00("BUMP_SKIPPED", 30), A00("BUMP_STORY_TIME", 31), A00("BUMP_UNFINISHED_VIDEO", 32), A00("BUMP_UNREAD", 33), A00("BUMP_UNREAD_ACTION_TYPE", 34), A00("BUMP_UNREAD_FROM_MULTI_PHOTO", 35), A00("BUMP_UNREAD_FROM_MUTIPLE_OBJECTS", 36), A00("BUMP_UPDATED_PROFILE_DIRECTORY", 37), A00("BUMP_VH_LIVE", 38), A00("BUMP_VIDEO", 39), A00("BUMP_VIDEO_CHAINING", 40), A00("BUMP_VIDEO_NOT_PLAY", 41), A00("BUMP_VIDEO_ON_GOOD_BWE", 42)}, C18O.A1X(new SXE[]{sxeA00, sxeA002, sxeA003, sxeA004, sxeA005, sxeA006, sxeA007, sxeA008, sxeA009, sxeA0010, sxeA0011, sxeA0012, sxeA0013, sxeA0014, sxeA0015, sxeA0016, sxeA0017, sxeA0018, sxeA0019, sxeA0020, sxeA0021, sxeA0022, sxeA0023, sxeA0024, sxeA0025, sxeA0026, sxeA0027}, sxeArr) ? 1 : 0, sxeArr, 27, 16);
        A00 = sxeArr;
    }

    public SXE(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXE A00(String str, int i) {
        return new SXE(str, i, str);
    }

    public static SXE valueOf(String str) {
        return (SXE) Enum.valueOf(SXE.class, str);
    }

    public static SXE[] values() {
        return (SXE[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
