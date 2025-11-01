package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXF {
    public static final /* synthetic */ SXF[] A00;
    public static final SXF A01;
    public final String serverValue;

    static {
        SXF sxfA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxfA00;
        SXF sxfA002 = A00("CHANNEL_STORY_APPROVED", 1);
        SXF sxfA003 = A00("COMMENT", 2);
        SXF sxfA004 = A00("COMMENT_NOTIF_FOR_REACTORS", 3);
        SXF sxfA005 = A00("CROSSPOSTING_FAILURE", 4);
        SXF sxfA006 = A00("EXPIRY", 5);
        SXF sxfA007 = A00("FB_CHALLENGES_PARTICIPATION", 6);
        SXF sxfA008 = A00("FB_NOTES_BFF_CREATION", 7);
        SXF sxfA009 = A00("FB_NOTES_MENTION", 8);
        SXF sxfA0010 = A00("FEEDBACK_GIVEN", 9);
        SXF sxfA0011 = A00("FINAL_REPORT", 10);
        SXF sxfA0012 = A00("HIGH_COEFFICIENT_SAW_POST", 11);
        SXF sxfA0013 = A00("NEW_BIRTHDAY_STORY_POST", 12);
        SXF sxfA0014 = A00("NEW_BIRTHDAY_STORY_POSTED_CELEBRATOR_ALERT", 13);
        SXF sxfA0015 = A00("NEW_EVENT_STORY_POST_FOR_REVIEW", 14);
        SXF sxfA0016 = A00("NEW_HIGH_COEFFICIENT_EVENT_STORY_POST", 15);
        SXF sxfA0017 = A00("NEW_HIGH_COEFFICIENT_POST", 16);
        SXF sxfA0018 = A00("NEW_POST", 17);
        SXF sxfA0019 = A00("PAGE_RESHARE_STORY_REPLY", 18);
        SXF sxfA0020 = A00("PAGE_STORIES_CARD_SHARE", 19);
        SXF sxfA0021 = A00("PAGE_STORIES_CARD_SHARE_REACT", 20);
        SXF sxfA0022 = A00("PAGE_STORY_FINAL_REPORT", 21);
        SXF sxfA0023 = A00("PAGE_STORY_NEW_STORY_REPLY", 22);
        SXF sxfA0024 = A00("POPULAR_UNCONNECTED_STORY", 23);
        SXF sxfA0025 = A00("PREDICTION_STORY_POSTED", 24);
        SXF sxfA0026 = A00("PREDICTION_STORY_RESULTS", 25);
        SXF sxfA0027 = A00("PRODUCER_COMMENT_RESPONSE", 26);
        SXF[] sxfArr = new SXF[36];
        System.arraycopy(new SXF[]{A00("REPLY", 27), A00("REQUESTED_STORIES_POSTED", 28), A00("RESHARE_TO_STORY", 29), A00("STORY_CHANNEL_INVITATION", 30), A00("STORY_POSTED_EXPIRING_SOON", 31), A00("STORY_POSTED_WITHOUT_COMMENTS_DELAY", 32), A00("TAGGED_WITH_STORY", 33), A00("TRENDING_STORY", 34), A00("TRENDING_STORY_PF_NOTIFS", 35)}, C18O.A1X(new SXF[]{sxfA00, sxfA002, sxfA003, sxfA004, sxfA005, sxfA006, sxfA007, sxfA008, sxfA009, sxfA0010, sxfA0011, sxfA0012, sxfA0013, sxfA0014, sxfA0015, sxfA0016, sxfA0017, sxfA0018, sxfA0019, sxfA0020, sxfA0021, sxfA0022, sxfA0023, sxfA0024, sxfA0025, sxfA0026, sxfA0027}, sxfArr) ? 1 : 0, sxfArr, 27, 9);
        A00 = sxfArr;
    }

    public SXF(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXF A00(String str, int i) {
        return new SXF(str, i, str);
    }

    public static SXF valueOf(String str) {
        return (SXF) Enum.valueOf(SXF.class, str);
    }

    public static SXF[] values() {
        return (SXF[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
