package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Phr {
    public static final /* synthetic */ Phr[] A00;
    public static final Phr A01;
    public final String serverValue;

    static {
        Phr phrA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = phrA00;
        Phr phrA002 = A00("FOR_SALE_RANKED_LISTINGS", 1);
        Phr phrA003 = A00("FOR_SALE_RANKED_POSTS", 2);
        Phr phrA004 = A00("GROUP_BUNDLES_GIFR_RELATED_POSTS", 3);
        Phr phrA005 = A00("GROUP_BUNDLES_RELATED_GROUPS", 4);
        Phr phrA006 = A00("HIGHLIGHTS", 5);
        Phr phrA007 = A00("LESSON_COMPLETE", 6);
        Phr phrA008 = A00("LISTING", 7);
        Phr phrA009 = A00("LOW_ENGAGEMENT_POSTS", 8);
        Phr phrA0010 = A00("MEDIA_POSTS", 9);
        Phr phrA0011 = A00("MEMBER_BIO_POSTS", 10);
        Phr phrA0012 = A00("MORE_FROM_GROUPS", 11);
        Phr phrA0013 = A00("MOST_POPULAR", 12);
        Phr phrA0014 = A00("NEARBY_LISTINGS", 13);
        Phr phrA0015 = A00("NEW_LISTINGS", 14);
        Phr phrA0016 = A00("NEW_POSTS", 15);
        Phr phrA0017 = A00("NOTIFICATIONS", 16);
        Phr phrA0018 = A00("OLDER_POSTS", 17);
        Phr phrA0019 = A00("OTHER_MEMBERS", 18);
        Phr phrA0020 = A00("PHOTO_POSTS", 19);
        Phr phrA0021 = A00("PINNED_POST_HEADER", 20);
        Phr phrA0022 = A00("RANKED_POSTS", 21);
        Phr phrA0023 = A00("RECENTLY_SEEN", 22);
        Phr phrA0024 = A00("RECENT_ACTIVITY", 23);
        Phr phrA0025 = A00("RECENT_LISTING_ACTIVITY", 24);
        Phr phrA0026 = A00("RECENT_PHOTOS", 25);
        Phr phrA0027 = A00("SHARED_GROUP_POST", 26);
        Phr[] phrArr = new Phr[34];
        System.arraycopy(new Phr[]{A00("SHARED_GROUP_POST_FROM_MSGR", 27), A00("SUGGESTED_POST", 28), A00("TOP_POSTS", 29), A00("VIDEO_POSTS", 30), A00("WHALE_GROUP_TOP_POST", 31), A00("YOUR_GROUPS_FEED", 32), A00("YOUR_NEW_GROUP", 33)}, C18O.A1X(new Phr[]{phrA00, phrA002, phrA003, phrA004, phrA005, phrA006, phrA007, phrA008, phrA009, phrA0010, phrA0011, phrA0012, phrA0013, phrA0014, phrA0015, phrA0016, phrA0017, phrA0018, phrA0019, phrA0020, phrA0021, phrA0022, phrA0023, phrA0024, phrA0025, phrA0026, phrA0027}, phrArr) ? 1 : 0, phrArr, 27, 7);
        A00 = phrArr;
    }

    public Phr(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static Phr A00(String str, int i) {
        return new Phr(str, i, str);
    }

    public static Phr valueOf(String str) {
        return (Phr) Enum.valueOf(Phr.class, str);
    }

    public static Phr[] values() {
        return (Phr[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
