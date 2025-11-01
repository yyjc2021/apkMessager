package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SXU {
    public static final /* synthetic */ SXU[] A00;
    public static final SXU A01;
    public static final SXU A02;
    public final String serverValue;

    static {
        SXU sxuA00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A01 = sxuA00;
        SXU sxuA002 = A00("ADS_EVENT_SOURCE", 1);
        SXU sxuA003 = A00("ADVANCED_ANALYTICS_INSTANCE", 2);
        SXU sxuA004 = A00("AD_ACCOUNT", 3);
        SXU sxuA005 = A00("AD_ACCOUNT_CREATION_REQUEST", 4);
        SXU sxuA006 = A00("AD_DRAFT_WORKSPACE", 5);
        SXU sxuA007 = A00("AD_IMAGE", 6);
        SXU sxuA008 = A00("AD_STUDY", 7);
        SXU sxuA009 = A00("APP", 8);
        SXU sxuA0010 = A00("BANK", 9);
        SXU sxuA0011 = A00("BIZ_AI_BILLABLE_ACCOUNT", 10);
        SXU sxuA0012 = A00("BLOCK_LIST", 11);
        SXU sxuA0013 = A00("BRAND", 12);
        SXU sxuA0014 = A00("BUSINESS_CREATIVE_ASSET", 13);
        SXU sxuA0015 = A00("BUSINESS_CREATIVE_FOLDER", 14);
        SXU sxuA0016 = A00("BUSINESS_FRANCHISE_CONFIG", 15);
        SXU sxuA0017 = A00("BUSINESS_IMAGE", 16);
        SXU sxuA0018 = A00("BUSINESS_LOCATIONS_WRAPPER", 17);
        SXU sxuA0019 = A00("BUSINESS_LOYALTY_PROGRAM", 18);
        SXU sxuA0020 = A00("BUSINESS_PAYOUT_ACCOUNT", 19);
        SXU sxuA0021 = A00("BUSINESS_PERSON", 20);
        SXU sxuA0022 = A00("BUSINESS_REQUEST", 21);
        SXU sxuA0023 = A00("BUSINESS_RESOURCE_GROUP", 22);
        SXU sxuA0024 = A00("BUSINESS_UNIT", 23);
        SXU sxuA0025 = A00("BUSINESS_VIDEO", 24);
        SXU sxuA0026 = A00("CAIPT_ASSET", 25);
        SXU sxuA0027 = A00("CLOUD_PLAYABLE_ASSET", 26);
        SXU sxuA0028 = A00("CONTENT_BLOCK_LIST", 27);
        SXU sxuA0029 = A00("CREATOR_MARKETPLACE_BRAND_PROFILE", 28);
        SXU sxuA0030 = A00("CREATOR_SELLER_PROFILE", 29);
        SXU sxuA0031 = A00("CREDENTIAL_SHARE_REQUEST", 30);
        SXU sxuA0032 = A00("CREDIT_CARD", 31);
        SXU sxuA0033 = A00("CREDIT_PARTITION", 32);
        SXU sxuA0034 = A00("CREDIT_PARTITION_CONFIG", 33);
        SXU sxuA0035 = A00("CUSTOM_AUDIENCE", 34);
        SXU sxuA0036 = A00("CUSTOM_CONVERSION", 35);
        SXU sxuA0037 = A00("DYNAMIC_CONTENT_SET", 36);
        SXU sxuA0038 = A00("EVENTS_DATASET", 37);
        SXU sxuA0039 = A00("EVENTS_DATASET_AND_PIXEL", 38);
        SXU sxuA0040 = A00("EVENTS_DATASET_NEW", 39);
        SXU sxuA0041 = A00("EVENT_SOURCE_GROUP", 40);
        SXU sxuA0042 = A00("EXAMPLE_CAT", 41);
        SXU sxuA0043 = A00("FINANCE", 42);
        SXU sxuA0044 = A00("FUNDING_SOURCE", 43);
        SXU sxuA0045 = A00("GRP_PLAN", 44);
        SXU sxuA0046 = A00("HOTEL_PRICE_FETCHER_PULL_CONFIG", 45);
        SXU sxuA0047 = A00("INSTAGRAM_ACCOUNT", 46);
        SXU sxuA0048 = A00("INSTAGRAM_ACCOUNT_V2", 47);
        SXU sxuA0049 = A00("INSTAGRAM_BUSINESS_ASSET", 48);
        SXU sxuA0050 = A00("IP", 49);
        SXU sxuA0051 = A00("LEADS_ACCESS", 50);
        SXU sxuA0052 = A00("LEGACY_LOGIN", 51);
        SXU sxuA0053 = A00("LEGAL_ENTITY", 52);
        SXU sxuA0054 = A00("MARKETPLACE_PARTNER_BILLABLE_ACCOUNT", 53);
        SXU sxuA0055 = A00("MESSAGING_DATASET", 54);
        SXU sxuA0056 = A00("MONETIZATION_PROPERTY", 55);
        SXU sxuA0057 = A00("MV4B_BILLABLE_ACCOUNT", 56);
        SXU sxuA0058 = A00("NEWS_PAGE", 57);
        SXU sxuA0059 = A00("NME_BUSINESS_SUBSCRIPTION_ASSET", 58);
        SXU sxuA0060 = A00("OFFLINE_CONVERSION_DATA_SET", 59);
        SXU sxuA0061 = A00("OFFSITE_EMAIL_ACCOUNT", 60);
        SXU sxuA0062 = A00("OWNED_DOMAIN", 61);
        SXU sxuA0063 = A00("PAGE", 62);
        SXU sxuA0064 = A00("PAGE_FOR_LOCATIONS", 63);
        SXU sxuA0065 = A00("PAYOUT_ACCOUNT", 64);
        SXU sxuA0066 = A00("PHOTO", 65);
        SXU sxuA0067 = A00("PIXEL", 66);
        SXU sxuA0068 = A00("PLACE_PAGE_SET", 67);
        SXU sxuA0069 = A00("PLATFORM_CUSTOM_AUDIENCE", 68);
        SXU sxuA0070 = A00("PRODUCT_CATALOG", 69);
        SXU sxuA0071 = A00("PROFILE_PLUS", 70);
        SXU sxuA0072 = A00("PROJECT", 71);
        SXU sxuA0073 = A00("PUBLISHER_WHITE_LIST", 72);
        SXU sxuA0074 = A00("RECEIPT", 73);
        SXU sxuA0075 = A00("REGISTERED_TRADEMARK", 74);
        SXU sxuA0076 = A00("RESELLER_VETTING_OE_REQUEST", 75);
        SXU sxuA0077 = A00("SAVED_AUDIENCE", 76);
        SXU sxuA0078 = A00("SELLER_PROFILE", 77);
        SXU sxuA0079 = A00("SIGNALS_EVENT_NAME", 78);
        SXU sxuA0080 = A00("SIGNAL_SEGMENT", 79);
        SXU sxuA0081 = A00("SLICED_EVENT_SOURCE_GROUP", 80);
        SXU sxuA0082 = A00("SPACO_DS_DATA_COLLECTION", 81);
        SXU sxuA0083 = A00("SYSTEM_USER", 82);
        SXU sxuA0084 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 83);
        SXU sxuA0085 = A00("USER", 84);
        SXU sxuA0086 = A00("VIDEO_ASSET", 85);
        SXU sxuA0087 = A00("WHATSAPP_BUSINESS_ACCOUNT", 86);
        A02 = sxuA0087;
        SXU sxuA0088 = A00("WHATSAPP_BUSINESS_PRESENCE", 87);
        SXU sxuA0089 = A00("WHATSAPP_MARKETING_MESSAGE_SUBSCRIBER_POOL", 88);
        SXU[] sxuArr = new SXU[89];
        System.arraycopy(new SXU[]{sxuA00, sxuA002, sxuA003, sxuA004, sxuA005, sxuA006, sxuA007, sxuA008, sxuA009, sxuA0010, sxuA0011, sxuA0012, sxuA0013, sxuA0014, sxuA0015, sxuA0016, sxuA0017, sxuA0018, sxuA0019, sxuA0020, sxuA0021, sxuA0022, sxuA0023, sxuA0024, sxuA0025, sxuA0026, sxuA0027}, 0, sxuArr, 0, 27);
        System.arraycopy(new SXU[]{sxuA0028, sxuA0029, sxuA0030, sxuA0031, sxuA0032, sxuA0033, sxuA0034, sxuA0035, sxuA0036, sxuA0037, sxuA0038, sxuA0039, sxuA0040, sxuA0041, sxuA0042, sxuA0043, sxuA0044, sxuA0045, sxuA0046, sxuA0047, sxuA0048, sxuA0049, sxuA0050, sxuA0051, sxuA0052, sxuA0053, sxuA0054}, 0, sxuArr, 27, 27);
        System.arraycopy(new SXU[]{sxuA0055, sxuA0056, sxuA0057, sxuA0058, sxuA0059, sxuA0060, sxuA0061, sxuA0062, sxuA0063, sxuA0064, sxuA0065, sxuA0066, sxuA0067, sxuA0068, sxuA0069, sxuA0070, sxuA0071, sxuA0072, sxuA0073, sxuA0074, sxuA0075, sxuA0076, sxuA0077, sxuA0078, sxuA0079, sxuA0080, sxuA0081}, 0, sxuArr, 54, 27);
        System.arraycopy(new SXU[]{sxuA0082, sxuA0083, sxuA0084, sxuA0085, sxuA0086, sxuA0087, sxuA0088, sxuA0089}, 0, sxuArr, 81, 8);
        A00 = sxuArr;
    }

    public SXU(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static SXU A00(String str, int i) {
        return new SXU(str, i, str);
    }

    public static SXU valueOf(String str) {
        return (SXU) Enum.valueOf(SXU.class, str);
    }

    public static SXU[] values() {
        return (SXU[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
