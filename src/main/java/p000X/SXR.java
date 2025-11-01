package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXR {
    public static final /* synthetic */ SXR[] A00;
    public static final SXR A01;
    public final String serverValue;

    static {
        SXR sxrA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxrA00;
        SXR sxrA002 = A00("ALL_VIDEOS", 1);
        SXR sxrA003 = A00("ANIMALS", 2);
        SXR sxrA004 = A00("AUDIO", 3);
        SXR sxrA005 = A00("BEAUTY", 4);
        SXR sxrA006 = A00("CREATE_WATCH_PARTY", 5);
        SXR sxrA007 = A00("EPHEMERAL_DESTINATION", 6);
        SXR sxrA008 = A00("EXPLORE_FEED", 7);
        SXR sxrA009 = A00("EXPLORE_HASHTAG_A", 8);
        SXR sxrA0010 = A00("EXPLORE_HASHTAG_B", 9);
        SXR sxrA0011 = A00("EXPLORE_SUBTAB", 10);
        SXR sxrA0012 = A00("FOLLOWING", 11);
        SXR sxrA0013 = A00("FOLLOWING_CONTINUE_WATCHING", 12);
        SXR sxrA0014 = A00("FOLLOWING_LATEST", 13);
        SXR sxrA0015 = A00("FOLLOWING_NOT_WATCHED", 14);
        SXR sxrA0016 = A00("FOLLOWING_RECOMMENDED", 15);
        SXR sxrA0017 = A00("FOOD", 16);
        SXR sxrA0018 = A00("FOR_YOU", 17);
        SXR sxrA0019 = A00("GAMING", 18);
        SXR sxrA0020 = A00("HOME", 19);
        SXR sxrA0021 = A00("INTERESTS", 20);
        SXR sxrA0022 = A00("LBV", 21);
        SXR sxrA0023 = A00("LIVE", 22);
        SXR sxrA0024 = A00("LIVE_INTEREST", 23);
        SXR sxrA0025 = A00("MAJOR_MOMENTS", 24);
        SXR sxrA0026 = A00("MUSIC", 25);
        SXR sxrA0027 = A00("MY_LIBRARY", 26);
        SXR[] sxrArr = new SXR[39];
        System.arraycopy(new SXR[]{A00("NEWS", 27), A00("PILLS", 28), A00("REELS", 29), A00("SAVED_VIDEOS", 30), A00("SBO", 31), A00("SOCIAL_SUBTAB", 32), A00("SPONSORED", 33), A00("SPORTS", 34), A00("TIMELY", 35), A00("TOP_MOST_SHARED_VIDEOS", 36), A00("TRENDING_LEADERBOARD", 37), A00("WATCHLIST", 38)}, C18O.A1X(new SXR[]{sxrA00, sxrA002, sxrA003, sxrA004, sxrA005, sxrA006, sxrA007, sxrA008, sxrA009, sxrA0010, sxrA0011, sxrA0012, sxrA0013, sxrA0014, sxrA0015, sxrA0016, sxrA0017, sxrA0018, sxrA0019, sxrA0020, sxrA0021, sxrA0022, sxrA0023, sxrA0024, sxrA0025, sxrA0026, sxrA0027}, sxrArr) ? 1 : 0, sxrArr, 27, 12);
        A00 = sxrArr;
    }

    public SXR(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXR A00(String str, int i) {
        return new SXR(str, i, str);
    }

    public static SXR valueOf(String str) {
        return (SXR) Enum.valueOf(SXR.class, str);
    }

    public static SXR[] values() {
        return (SXR[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
