package p000X;

/* renamed from: X.Phu */
/* loaded from: classes10.dex */
public final class EnumC52244Phu extends Enum {
    public static final /* synthetic */ EnumC52244Phu[] A00;
    public static final EnumC52244Phu A01;
    public final String serverValue;

    static {
        EnumC52244Phu enumC52244PhuA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = enumC52244PhuA00;
        EnumC52244Phu enumC52244PhuA002 = A00("AIRPORT", 1);
        EnumC52244Phu enumC52244PhuA003 = A00("BIRTHDAY", 2);
        EnumC52244Phu enumC52244PhuA004 = A00("CHECKIN", 3);
        EnumC52244Phu enumC52244PhuA005 = A00("CLIPBOARD", 4);
        EnumC52244Phu enumC52244PhuA006 = A00("CULTURAL", 5);
        EnumC52244Phu enumC52244PhuA007 = A00("DRAFT_RECOVERY", 6);
        EnumC52244Phu enumC52244PhuA008 = A00("EVENT", 7);
        EnumC52244Phu enumC52244PhuA009 = A00("EVERGREEN_FILTER", 8);
        EnumC52244Phu enumC52244PhuA0010 = A00("EVERGREEN_LOCATION", 9);
        EnumC52244Phu enumC52244PhuA0011 = A00("EVERGREEN_WEATHER", 10);
        EnumC52244Phu enumC52244PhuA0012 = A00("FEED_STORY", 11);
        EnumC52244Phu enumC52244PhuA0013 = A00("FRIENDS_BIRTHDAY", 12);
        EnumC52244Phu enumC52244PhuA0014 = A00("FRIENDS_HOLIDAY", 13);
        EnumC52244Phu enumC52244PhuA0015 = A00("GAMEFACE", 14);
        EnumC52244Phu enumC52244PhuA0016 = A00("GROUP", 15);
        EnumC52244Phu enumC52244PhuA0017 = A00("INSPIRATION_EFFECT", 16);
        EnumC52244Phu enumC52244PhuA0018 = A00("INSPIRATION_PROGRAMMATIC_EFFECT", 17);
        EnumC52244Phu enumC52244PhuA0019 = A00("INSTAGRAM", 18);
        EnumC52244Phu enumC52244PhuA0020 = A00("LOCATION", 19);
        EnumC52244Phu enumC52244PhuA0021 = A00("MANUAL", 20);
        EnumC52244Phu enumC52244PhuA0022 = A00("MOVIE_EVERGREEN", 21);
        EnumC52244Phu enumC52244PhuA0023 = A00("MOVIE_HOLIDAY", 22);
        EnumC52244Phu enumC52244PhuA0024 = A00("MPS", 23);
        EnumC52244Phu enumC52244PhuA0025 = A00("OG_MUSIC", 24);
        EnumC52244Phu enumC52244PhuA0026 = A00("PARTICIPATION_RATE", 25);
        EnumC52244Phu enumC52244PhuA0027 = A00("PHOTO", 26);
        EnumC52244Phu[] enumC52244PhuArr = new EnumC52244Phu[38];
        System.arraycopy(new EnumC52244Phu[]{A00("PHOTO_AND_SLIDESHOW", 27), A00("PHOTO_WEEKEND", 28), A00("SOUVENIR", 29), A00("SPORTS", 30), A00("SPORTS_MLB", 31), A00("SPORTS_NBA", 32), A00("SPORTS_NFL", 33), A00("SPORTS_POSTGAME", 34), A00("SPORTS_PREGAME", 35), A00("TRENDING_SHARE", 36), A00("TV_SHOW", 37)}, C18O.A1X(new EnumC52244Phu[]{enumC52244PhuA00, enumC52244PhuA002, enumC52244PhuA003, enumC52244PhuA004, enumC52244PhuA005, enumC52244PhuA006, enumC52244PhuA007, enumC52244PhuA008, enumC52244PhuA009, enumC52244PhuA0010, enumC52244PhuA0011, enumC52244PhuA0012, enumC52244PhuA0013, enumC52244PhuA0014, enumC52244PhuA0015, enumC52244PhuA0016, enumC52244PhuA0017, enumC52244PhuA0018, enumC52244PhuA0019, enumC52244PhuA0020, enumC52244PhuA0021, enumC52244PhuA0022, enumC52244PhuA0023, enumC52244PhuA0024, enumC52244PhuA0025, enumC52244PhuA0026, enumC52244PhuA0027}, enumC52244PhuArr) ? 1 : 0, enumC52244PhuArr, 27, 11);
        A00 = enumC52244PhuArr;
    }

    public EnumC52244Phu(String str, int i, String str2) {
        super(str, i);
        this.serverValue = str2;
    }

    public static EnumC52244Phu A00(String str, int i) {
        return new EnumC52244Phu(str, i, str);
    }

    public static EnumC52244Phu valueOf(String str) {
        return (EnumC52244Phu) Enum.valueOf(EnumC52244Phu.class, str);
    }

    public static EnumC52244Phu[] values() {
        return (EnumC52244Phu[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
