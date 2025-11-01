package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Phn {
    public static final /* synthetic */ Phn[] A00;
    public static final Phn A01;
    public final String serverValue;

    static {
        Phn phnA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = phnA00;
        Phn phnA002 = A00("ABOUT_ME_TEMPLATE", 1);
        Phn phnA003 = A00("ADD_YOURS", 2);
        Phn phnA004 = A00("ADD_YOURS_HOLIDAYS", 3);
        Phn phnA005 = A00("ADD_YOURS_TEMPLATE", 4);
        Phn phnA006 = A00("AI_IMAGINE_ME", 5);
        Phn phnA007 = A00("AR_GAMES_RECOMMENDATION", 6);
        Phn phnA008 = A00("ATS_TILE", 7);
        Phn phnA009 = A00("CAMERA_ROLL", 8);
        Phn phnA0010 = A00("CAMERA_ROLL_MUSIC_COMBINED", 9);
        Phn phnA0011 = A00("CELEBRATORY_POST_RESHARE", 10);
        Phn phnA0012 = A00("CULTURAL_MOMENTS", 11);
        Phn phnA0013 = A00("EFFECT_RECOMMENDATION", 12);
        Phn phnA0014 = A00("EFFECT_TRENDING", 13);
        Phn phnA0015 = A00("FAN_CONTENT_PROMPT", 14);
        Phn phnA0016 = A00("FB_NOTES", 15);
        Phn phnA0017 = A00("FRIENDVERSARY", 16);
        Phn phnA0018 = A00("FRIEND_BIRTHDAY", 17);
        Phn phnA0019 = A00("IG_FB_ARCHIVED_STORIES_GALLERY", 18);
        Phn phnA0020 = A00("IG_STORIES_XPOST", 19);
        Phn phnA0021 = A00("MEMORIES", 20);
        Phn phnA0022 = A00("MEMORIES_AI_BACKDROP", 21);
        Phn phnA0023 = A00("MEMORIES_AI_CAPTIONS", 22);
        Phn phnA0024 = A00("MESSENGER_MUSIC_RECOMMENDATION", 23);
        Phn phnA0025 = A00("MUSICAL_PROMPTS", 24);
        Phn phnA0026 = A00("MUSIC_PMV", 25);
        Phn phnA0027 = A00("MUSIC_RECOMMENDATION", 26);
        Phn[] phnArr = new Phn[48];
        System.arraycopy(new Phn[]{A00("MUSIC_SAVED", 27), A00("MUSIC_TRENDING", 28), A00("NO_MEDIA_AI_BACKDROP", 29), A00("OLD_ATS", 30), A00("PRE_CREATION_ML_EFFECT", 31), A00("READY_MADE_STORY", 32), A00("RECENT_RECAP", 33), A00("RMS_ADV_PRO_PHOTO_DUMPS", 34), A00("RMS_ADV_PRO_SINGLE_MEDIA", 35), A00("RMS_COLLAGE", 36), A00("RMS_MAGIC_MOST_RECENT", 37), A00("RMS_MEMORIES", 38), A00("RMS_NO_MEDIA", 39), A00("SIF_ATS", 40), A00("START_YOUR_DAY_QUOTES", 41), A00("STORIES_DRAFT", 42), A00("TAGGED_RESHARE", 43), A00("THEN_AND_NOW", 44), A00("THEN_AND_NOW_STORIES", 45), A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 46), A00("WOYM_STORIES", 47)}, C18O.A1X(new Phn[]{phnA00, phnA002, phnA003, phnA004, phnA005, phnA006, phnA007, phnA008, phnA009, phnA0010, phnA0011, phnA0012, phnA0013, phnA0014, phnA0015, phnA0016, phnA0017, phnA0018, phnA0019, phnA0020, phnA0021, phnA0022, phnA0023, phnA0024, phnA0025, phnA0026, phnA0027}, phnArr) ? 1 : 0, phnArr, 27, 21);
        A00 = phnArr;
    }

    public Phn(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Phn A00(String str, int i) {
        return new Phn(str, i, str);
    }

    public static Phn valueOf(String str) {
        return (Phn) Enum.valueOf(Phn.class, str);
    }

    public static Phn[] values() {
        return (Phn[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
