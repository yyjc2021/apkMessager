package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pi9 {
    public static final /* synthetic */ Pi9[] A00;
    public static final Pi9 A01;
    public static final Pi9 A02;
    public static final Pi9 A03;
    public static final Pi9 A04;
    public static final Pi9 A05;
    public static final Pi9 A06;
    public final String serverValue;

    static {
        Pi9 pi9A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A06 = pi9A00;
        Pi9 pi9A002 = A00("API", 1);
        Pi9 pi9A003 = A00("ARCHIVE", 2);
        Pi9 pi9A004 = A00("CAMERA_SYSTEM", 3);
        A01 = pi9A004;
        Pi9 pi9A005 = A00("COMPOSER", 4);
        A02 = pi9A005;
        Pi9 pi9A006 = A00("DAILY_LAUGH", 5);
        Pi9 pi9A007 = A00("FACEBOOK_PROMOTIONS", 6);
        Pi9 pi9A008 = A00("FBLITE_MESSENGER", 7);
        Pi9 pi9A009 = A00("FB_STORIES_WEB", 8);
        Pi9 pi9A0010 = A00("FEED_CTA", 9);
        Pi9 pi9A0011 = A00("GOODWILL_VIDEO", 10);
        Pi9 pi9A0012 = A00("IMBE", 11);
        Pi9 pi9A0013 = A00("INSTAGRAM", 12);
        Pi9 pi9A0014 = A00("INTERNAL_TOOL", 13);
        Pi9 pi9A0015 = A00("KOTOTORO", 14);
        Pi9 pi9A0016 = A00("LIVE", 15);
        Pi9 pi9A0017 = A00("MEMORIES", 16);
        Pi9 pi9A0018 = A00("MESSENGER", 17);
        A03 = pi9A0018;
        Pi9 pi9A0019 = A00("NEWSFEED", 18);
        Pi9 pi9A0020 = A00("NOTES_FB", 19);
        Pi9 pi9A0021 = A00("NO_COMPOSER", 20);
        A04 = pi9A0021;
        Pi9 pi9A0022 = A00("PLATFORM_COMPOSER", 21);
        A05 = pi9A0022;
        Pi9 pi9A0023 = A00("PLATFORM_STORY_SHORTCUT", 22);
        Pi9 pi9A0024 = A00("PREMIUM_MUSIC_VIDEO_PREVIEW_STORY", 23);
        Pi9 pi9A0025 = A00("PROFILE_ACTION_BAR", 24);
        Pi9 pi9A0026 = A00("PROFILE_ACTION_SHEET", 25);
        Pi9 pi9A0027 = A00("PROFILE_PICTURE_UPDATE", 26);
        Pi9[] pi9Arr = new Pi9[34];
        System.arraycopy(new Pi9[]{A00("READY_MADE_STORY", 27), A00("SELL_COMPOSER", 28), A00("SERVER_GENERATED_CARDS", 29), A00("STORIES_INSTANT_SHARE", 30), A00("STORY_CHANNEL_CROSSPOST", 31), A00("WEARABLE", 32), A00("WHATSAPP", 33)}, C18O.A1X(new Pi9[]{pi9A00, pi9A002, pi9A003, pi9A004, pi9A005, pi9A006, pi9A007, pi9A008, pi9A009, pi9A0010, pi9A0011, pi9A0012, pi9A0013, pi9A0014, pi9A0015, pi9A0016, pi9A0017, pi9A0018, pi9A0019, pi9A0020, pi9A0021, pi9A0022, pi9A0023, pi9A0024, pi9A0025, pi9A0026, pi9A0027}, pi9Arr) ? 1 : 0, pi9Arr, 27, 7);
        A00 = pi9Arr;
    }

    public Pi9(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Pi9 A00(String str, int i) {
        return new Pi9(str, i, str);
    }

    public static Pi9 valueOf(String str) {
        return (Pi9) Enum.valueOf(Pi9.class, str);
    }

    public static Pi9[] values() {
        return (Pi9[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
