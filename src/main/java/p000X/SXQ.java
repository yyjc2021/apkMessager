package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXQ {
    public static final /* synthetic */ SXQ[] A00;
    public static final SXQ A01;
    public final String serverValue;

    static {
        SXQ sxqA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxqA00;
        SXQ sxqA002 = A00("ADS_MANAGER_PREVIEW", 1);
        SXQ sxqA003 = A00("DYNAMIC_ADS_ALPHA_COM_RENDERING", 2);
        SXQ sxqA004 = A00("DYNAMIC_ADS_FA_MULTISCENE_RENDERING", 3);
        SXQ sxqA005 = A00("DYNAMIC_ADS_FA_RENDERING", 4);
        SXQ sxqA006 = A00("DYNAMIC_ADS_IG_FA_RENDERING", 5);
        SXQ sxqA007 = A00("DYNAMIC_ADS_IG_SHOWCASE_RENDERING", 6);
        SXQ sxqA008 = A00("DYNAMIC_ADS_RENDERING", 7);
        SXQ sxqA009 = A00("FB_FEED_SINGLE_MEDIA_ADS_RENDERING", 8);
        SXQ sxqA0010 = A00("FB_FEED_SINGLE_VIDEO", 9);
        SXQ sxqA0011 = A00("FB_FEED_UNIFIED_RENDERING_PLATFORM", 10);
        SXQ sxqA0012 = A00("FB_REELS_CAROUSEL_IMAGES_TO_VIDEO", 11);
        SXQ sxqA0013 = A00("FB_REELS_SINGLE_IMAGE", 12);
        SXQ sxqA0014 = A00("FB_REELS_VIDEO", 13);
        SXQ sxqA0015 = A00("FB_STORIES_ADS", 14);
        SXQ sxqA0016 = A00("FB_VIDEO_COMPOSITION", 15);
        SXQ sxqA0017 = A00("IG_CAROUSEL_ADS", 16);
        SXQ sxqA0018 = A00("IG_COLLECTION_CAROUSEL_ADS", 17);
        SXQ sxqA0019 = A00("IG_FEED_SINGLE_MEDIA_EXPERIENCE", 18);
        SXQ sxqA0020 = A00("IG_IMAGE_SMART_CROP", 19);
        SXQ sxqA0021 = A00("IG_KINETIC_TEXT_VIDEO_COMPONENT", 20);
        SXQ sxqA0022 = A00("IG_NON_9X16_EXPERIENCE", 21);
        SXQ sxqA0023 = A00("IG_NON_9X16_EXPERIENCE_D1", 22);
        SXQ sxqA0024 = A00("IG_NON_9X16_VIDEO_BLOKS", 23);
        SXQ sxqA0025 = A00("IG_REELS_9X16_VIDEO", 24);
        SXQ sxqA0026 = A00("IG_REELS_CAROUSEL_IMAGES_TO_VIDEO", 25);
        SXQ sxqA0027 = A00("IG_REELS_GLADOS_VIDEO", 26);
        SXQ[] sxqArr = new SXQ[43];
        System.arraycopy(new SXQ[]{A00("IG_REELS_SINGLE_IMAGE", 27), A00("IG_REELS_SINGLE_IMAGE_ASSET", 28), A00("IG_REELS_VIDEO_TEXT_OVERLAY", 29), A00("IG_STORY_9X16_CAROUSEL_IMAGE", 30), A00("IG_STORY_9X16_IMAGE", 31), A00("IG_STORY_CAROUSEL_MEDIA_SHOWCASE", 32), A00("IG_STORY_CAROUSEL_TRANSFORMATION", 33), A00("IG_STORY_MAI_CARD", 34), A00("INTERNAL_AUTHORING_TOOL", 35), A00("INTERNAL_BI_REVIEW", 36), A00("INTERNAL_DEV_TOOLS", 37), A00("INTERNAL_SHADOW_TRAFFIC", 38), A00("INTERNAL_TESTING", 39), A00("MMT_STATIC_CAROUSEL_TO_VIDEO", 40), A00("SHOWREEL_DYNAMIC_VIDEO_ADS_AT_SCALE", 41), A00("UNIFIED_RENDERING_PLATFORM", 42)}, C18O.A1X(new SXQ[]{sxqA00, sxqA002, sxqA003, sxqA004, sxqA005, sxqA006, sxqA007, sxqA008, sxqA009, sxqA0010, sxqA0011, sxqA0012, sxqA0013, sxqA0014, sxqA0015, sxqA0016, sxqA0017, sxqA0018, sxqA0019, sxqA0020, sxqA0021, sxqA0022, sxqA0023, sxqA0024, sxqA0025, sxqA0026, sxqA0027}, sxqArr) ? 1 : 0, sxqArr, 27, 16);
        A00 = sxqArr;
    }

    public SXQ(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXQ A00(String str, int i) {
        return new SXQ(str, i, str);
    }

    public static SXQ valueOf(String str) {
        return (SXQ) Enum.valueOf(SXQ.class, str);
    }

    public static SXQ[] values() {
        return (SXQ[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
