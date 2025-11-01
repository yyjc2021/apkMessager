package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXS {
    public static final /* synthetic */ SXS[] A00;
    public static final SXS A01;
    public final String serverValue;

    static {
        SXS sxsA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxsA00;
        SXS sxsA002 = A00("ADVICE_AND_INFO", 1);
        SXS sxsA003 = A00("ANIME", 2);
        SXS sxsA004 = A00("COMPANIONSHIP_AND_CONNECTION", 3);
        SXS sxsA005 = A00("CONTINUE_CHATTING", 4);
        SXS sxsA006 = A00("DEBUGGING_SECTION", 5);
        SXS sxsA007 = A00("DISCOVER_CREATOR_AIS", 6);
        SXS sxsA008 = A00("EDUCATION", 7);
        SXS sxsA009 = A00("EMOTIONAL_SUPPORT", 8);
        SXS sxsA0010 = A00("EMPTY_DO_NOT_USE", 9);
        SXS sxsA0011 = A00("ENTERTAINMENT", 10);
        SXS sxsA0012 = A00("EXPLORE_INTERESTS", 11);
        SXS sxsA0013 = A00("FASHION_AND_BEAUTY", 12);
        SXS sxsA0014 = A00("FEATURED", 13);
        SXS sxsA0015 = A00("FITNESS_AND_TRAINING", 14);
        SXS sxsA0016 = A00("FOOD_AND_COOKING", 15);
        SXS sxsA0017 = A00("FOR_YOU", 16);
        SXS sxsA0018 = A00("FUN_AND_GAMES", 17);
        SXS sxsA0019 = A00("GAMING", 18);
        SXS sxsA0020 = A00("GROUP_ACTIVITIES_UPSELL", 19);
        SXS sxsA0021 = A00("HALLOWEEN", 20);
        SXS sxsA0022 = A00("HOBBIES", 21);
        SXS sxsA0023 = A00("HOBBY_AND_INTEREST", 22);
        SXS sxsA0024 = A00("INSPIRATIONAL_CAMPAIGN", 23);
        SXS sxsA0025 = A00("INTEREST_PIVOTS", 24);
        SXS sxsA0026 = A00("IP_PARTNERS", 25);
        SXS sxsA0027 = A00("JUST_VENT", 26);
        SXS[] sxsArr = new SXS[48];
        System.arraycopy(new SXS[]{A00("LEARNING", 27), A00("MEDIA", 28), A00("META_CREATED", 29), A00("MOVIES_AND_ENTERTAINMENT", 30), A00("MYSTICAL", 31), A00("NEW_WORLDS", 32), A00("ONE_P", 33), A00("POPULAR_AI_CHARACTERS", 34), A00("POP_CULTURE", 35), A00("RECENTLY_CREATED", 36), A00("ROLE_PLAY", 37), A00("SHARPEN_SKILLS", 38), A00("SPORTS", 39), A00("START_A_CONVERSATION", 40), A00("SUGGESTED", 41), A00("TOP_AI_CREATORS", 42), A00("TRAVEL_AND_EXPLORATION", 43), A00("UTILITY", 44), A00("VIDEO_CALL", 45), A00("YOUR_AIS", 46), A00("YOUR_SCENES", 47)}, C18O.A1X(new SXS[]{sxsA00, sxsA002, sxsA003, sxsA004, sxsA005, sxsA006, sxsA007, sxsA008, sxsA009, sxsA0010, sxsA0011, sxsA0012, sxsA0013, sxsA0014, sxsA0015, sxsA0016, sxsA0017, sxsA0018, sxsA0019, sxsA0020, sxsA0021, sxsA0022, sxsA0023, sxsA0024, sxsA0025, sxsA0026, sxsA0027}, sxsArr) ? 1 : 0, sxsArr, 27, 21);
        A00 = sxsArr;
    }

    public SXS(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXS A00(String str, int i) {
        return new SXS(str, i, str);
    }

    public static SXS valueOf(String str) {
        return (SXS) Enum.valueOf(SXS.class, str);
    }

    public static SXS[] values() {
        return (SXS[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
