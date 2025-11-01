package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXD {
    public static final /* synthetic */ SXD[] A00;
    public static final SXD A01;
    public final String serverValue;

    static {
        SXD sxdA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxdA00;
        SXD sxdA002 = A00("ACCOUNT_FOLLOWER", 1);
        SXD sxdA003 = A00("AD_CLICKS", 2);
        SXD sxdA004 = A00("AD_VIEWS", 3);
        SXD sxdA005 = A00("APP_AWARDS", 4);
        SXD sxdA006 = A00("APP_CATEGORY_RANK", 5);
        SXD sxdA007 = A00("APP_DOWNLOADS", 6);
        SXD sxdA008 = A00("APP_RATING", 7);
        SXD sxdA009 = A00("CUSTOMER_SERVICE", 8);
        SXD sxdA0010 = A00("DESTINATION_URL", 9);
        SXD sxdA0011 = A00("DISCOUNTS", 10);
        SXD sxdA0012 = A00("FREE_FORM_LONG_TEXT", 11);
        SXD sxdA0013 = A00("FREE_FORM_TEXT", 12);
        SXD sxdA0014 = A00("LOCATION", 13);
        SXD sxdA0015 = A00("MUSIC", 14);
        SXD sxdA0016 = A00("OPENING_HOURS", 15);
        SXD sxdA0017 = A00("PAGE_CATEGORY", 16);
        SXD sxdA0018 = A00("PAGE_CHECKINS", 17);
        SXD sxdA0019 = A00("PAGE_DESCRIPTION", 18);
        SXD sxdA0020 = A00("PAGE_FOLLOW", 19);
        SXD sxdA0021 = A00("PAGE_FOLLOW_WITH_SOCIAL_CONTEXT", 20);
        SXD sxdA0022 = A00("PAGE_LIKES", 21);
        SXD sxdA0023 = A00("PAGE_LIKES_WITH_SOCIAL_CONTEXT", 22);
        SXD sxdA0024 = A00("PAGE_PRICE_RANGE", 23);
        SXD sxdA0025 = A00("PAGE_RATING", 24);
        SXD sxdA0026 = A00("PAGE_RECENT_CHECKINS", 25);
        SXD sxdA0027 = A00("PAGE_RECOMMENDATION_TAGS", 26);
        SXD[] sxdArr = new SXD[39];
        System.arraycopy(new SXD[]{A00("PAGE_SELLER_ORDER_COUNT", 27), A00("PAGE_SELLER_RATING_AND_REVIEWS", 28), A00("PAYMENT_OPTIONS", 29), A00("PROMO", 30), A00("PROMO_ADS_PRECLICK", 31), A00("RANDOM", 32), A00("RESPONSE_TIME", 33), A00("RETURN_POLICY", 34), A00("SHIPPING_POLICY", 35), A00("SITELINKS", 36), A00("SPA_SMALL_BUSINESS", 37), A00("WARRANTY", 38)}, C18O.A1X(new SXD[]{sxdA00, sxdA002, sxdA003, sxdA004, sxdA005, sxdA006, sxdA007, sxdA008, sxdA009, sxdA0010, sxdA0011, sxdA0012, sxdA0013, sxdA0014, sxdA0015, sxdA0016, sxdA0017, sxdA0018, sxdA0019, sxdA0020, sxdA0021, sxdA0022, sxdA0023, sxdA0024, sxdA0025, sxdA0026, sxdA0027}, sxdArr) ? 1 : 0, sxdArr, 27, 12);
        A00 = sxdArr;
    }

    public SXD(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXD A00(String str, int i) {
        return new SXD(str, i, str);
    }

    public static SXD valueOf(String str) {
        return (SXD) Enum.valueOf(SXD.class, str);
    }

    public static SXD[] values() {
        return (SXD[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
