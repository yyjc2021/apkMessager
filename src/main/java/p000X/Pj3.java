package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pj3 implements AnonymousClass088 {
    public static final /* synthetic */ Pj3[] A00;
    public static final Pj3 A01;
    public static final Pj3 A02;
    public final String mValue;

    static {
        Pj3 pj3A00 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 0);
        Pj3 pj3A002 = A00("EXPIRATION", "expiration", 1);
        Pj3 pj3A003 = A00("PURCHASE", "purchase", 2);
        A02 = pj3A003;
        Pj3 pj3A004 = A00("REFUND", "refund", 3);
        Pj3 pj3A005 = A00("GOOGLE_CONFIRMATION", "google_confirmation", 4);
        Pj3 pj3A006 = A00("SPEND", "spend", 5);
        Pj3 pj3A007 = A00("BREAKAGE", "breakage", 6);
        Pj3 pj3A008 = A00("RENEWAL", "renewal", 7);
        Pj3 pj3A009 = A00("CANCELLATION", "cancellation", 8);
        Pj3 pj3A0010 = A00("REVOCATION", "revocation", 9);
        Pj3 pj3A0011 = A00("NOTIFICATION", "notification", 10);
        Pj3 pj3A0012 = A00("USER_NOTIFICATION", "user_notification", 11);
        Pj3 pj3A0013 = A00("PAYOUT", "payout", 12);
        Pj3 pj3A0014 = A00("CONSUME", "consume", 13);
        Pj3 pj3A0015 = A00("XGRADE", "xgrade", 14);
        Pj3 pj3A0016 = A00("UPGRADE", "upgrade", 15);
        Pj3 pj3A0017 = A00("DOWNGRADE", "downgrade", 16);
        Pj3 pj3A0018 = A00("PAUSE", "pause", 17);
        Pj3 pj3A0019 = A00("GRACE_PERIOD", "grace_period", 18);
        Pj3 pj3A0020 = A00("SEED", "seed", 19);
        Pj3 pj3A0021 = A00("SUBS_MANAGEMENT", "subs_management", 20);
        Pj3 pj3A0022 = A00("DCP_ASYNC_SIGNAL_INFRA", "dcp_async_signal_infra", 21);
        Pj3 pj3A0023 = A00("LOGGED_OUT_FORM_CANCELLATION", "logged_out_form_cancellation", 22);
        Pj3 pj3A0024 = A00("REACTIVATE", "reactivate", 23);
        Pj3 pj3A0025 = A00("CHARGEBACK_REVERSAL", "chargeback_reversal", 24);
        Pj3 pj3A0026 = A00("IAP_SYNC", "iap_sync", 25);
        Pj3 pj3A0027 = A00("SUBSCRIPTION_DETAILS", "subscription_details", 26);
        Pj3 pj3A0028 = A00("SUBSCRIPTION_FULFILLED_PLAN_INFO", "subscription_fulfilled_plan_info", 27);
        Pj3 pj3A0029 = A00("CATALOG", "catalog", 28);
        A01 = pj3A0029;
        Pj3 pj3A0030 = A00("DCP_HUB", "dcp_hub", 29);
        Pj3 pj3A0031 = A00("FETCH_CATALOG_ITEM", "fetch_catalog_item", 30);
        Pj3 pj3A0032 = A00("GIFT", "gift", 31);
        Pj3 pj3A0033 = A00("ACCEPT_GIFT", "accept_gift", 32);
        Pj3 pj3A0034 = A00("SAFETYNET", "safetynet", 33);
        Pj3 pj3A0035 = A00("FREE_CONSUME", "free_consume", 34);
        Pj3 pj3A0036 = A00("CANCEL_SUBSCRIPTION", "cancel_subscription", 35);
        Pj3 pj3A0037 = A00("REVOKE_AND_REFUND_SUBSCRIPTION", "revoke_and_refund_subscription", 36);
        Pj3 pj3A0038 = A00("REACTIVATE_SUBSCRIPTION", "reactivate_subscription", 37);
        Pj3 pj3A0039 = A00("CREATE_SUBSCRIPTION_PRODUCT", "create_subscription_product", 38);
        Pj3 pj3A0040 = A00("CREATE_CONSUMABLE_PRODUCT", "create_consumable_product", 39);
        Pj3 pj3A0041 = A00("CREATE_NON_CONSUMABLE_PRODUCT", "create_non_consumable_product", 40);
        Pj3 pj3A0042 = A00("FETCH_ALL_ENTITLEMENT_FOR_RECEIVER", "fetch_all_entitlement_for_receiver", 41);
        Pj3 pj3A0043 = A00("FETCH_DIGITAL_BALANCE", "fetch_digital_balance", 42);
        Pj3 pj3A0044 = A00("CREATE_SUBSCRIPTION_OFFER", "create_subscription_offer", 43);
        Pj3 pj3A0045 = A00("FETCH_SUBSCRIPTION_OFFER", "fetch_subscription_offer", 44);
        Pj3 pj3A0046 = A00("DEACTIVATE_SUBSCRIPTION_OFFER", "deactivate_subscription_offer", 45);
        Pj3 pj3A0047 = A00("ACTIVATE_SUBSCRIPTION_OFFER", "activate_subscription_offer", 46);
        Pj3 pj3A0048 = A00("UPDATE_SUBSCRIPTION_OFFER", "update_subscription_offer", 47);
        Pj3 pj3A0049 = A00("FETCH_ENTITLEMENT_FROM_SUBSCRIPTION_PRODUCT", "fetch_entitlement_from_subscription_product", 48);
        Pj3 pj3A0050 = A00("FETCH_CONSUMABLE_PRODUCTS", "fetch_consumable_products", 49);
        Pj3 pj3A0051 = A00("FETCH_ENTITLEMENT_DETAILS_FROM_SUBSCRIPTION_TIER", "fetch_entitlement_details_from_subscription_tier", 50);
        Pj3 pj3A0052 = A00("FETCH_ENTITLEMENT_FROM_SUBSCRIPTION", "fetch_entitlement_from_subscription", 51);
        Pj3 pj3A0053 = A00("FETCH_ALL_INTERNAL_IAP_PRODUCTS", "fetch_all_internal_iap_products", 52);
        Pj3 pj3A0054 = A00("FETCH_PRICE_RANGE_FOR_PURCHASE", "fetch_price_range_for_purchase", 53);
        Pj3 pj3A0055 = A00("UPDATE_SUBSCRIPTION_PRODUCT_PRICE", "update_subscription_product_price", 54);
        Pj3 pj3A0056 = A00("UPDATE_CONSUMABLE_DIGITAL_BALANCE_PRODUCT_PRICE", "update_consumable_digital_balance_product_price", 55);
        Pj3 pj3A0057 = A00("UPDATE_NONCONSUMABLE_DIGITAL_BALANCE_PRODUCT_PRICE", "update_nonconsumable_digital_balance_product_price", 56);
        Pj3 pj3A0058 = A00("CREATE_GIFT", "create_gift", 57);
        Pj3 pj3A0059 = A00("SEND_GIFT", "send_gift", 58);
        Pj3 pj3A0060 = A00("FETCH_GIFT_QUOTES", "fetch_gift_quotes", 59);
        Pj3 pj3A0061 = A00("FETCH_SUBSCRIPTION_EXTENSION_HISTORY", "fetch_subscription_extension_history", 60);
        Pj3 pj3A0062 = A00("FETCH_SUPPORTED_PRICE_POINTS", "fetch_supported_price_points", 61);
        Pj3 pj3A0063 = A00("FETCH_SUBSCRIBER_COUNT_CHANGE_FROM_PRODUCT", "fetch_subscriber_count_change_from_product", 62);
        Pj3 pj3A0064 = A00("FETCH_SUBSCRIBER_CHURNED_COUNT_FROM_PRODUCT", "fetch_subscriber_churned_count_from_product", 63);
        Pj3 pj3A0065 = A00("DEMONETIZE_PRODUCT", "demonetize_product", 64);
        Pj3 pj3A0066 = A00("FETCH_PRODUCT_PRICE_BY_QUOTABLE", "fetch_product_price_by_quotable", 65);
        Pj3 pj3A0067 = A00("FETCH_SUBSCRIPTION_XGRADE_DETAILS", "fetch_subscription_xgrade_details", 66);
        Pj3 pj3A0068 = A00("FETCH_ENTITLEMENT_DETAILS_FOR_RECEIVER_LEGACY", "fetch_entitlement_details_for_receiver_legacy", 67);
        Pj3 pj3A0069 = A00("EXTEND_SUBSCRIPTION", "extend_subscription", 68);
        Pj3 pj3A0070 = A00("FETCH_SUBSCRIPTION_EXTENSION_INIT", "fetch_subscription_extension_init", 69);
        Pj3 pj3A0071 = A00("FETCH_ACTIVE_SKU_FOR_SUBSCRIPTION_PRODUCT", "fetch_active_sku_for_subscription_product", 70);
        Pj3 pj3A0072 = A00("FETCH_SUBSCRIPTION_TIER_BY_PRICE_AND_PLATFORM", "fetch_subscription_tier_by_price_and_platform", 71);
        Pj3 pj3A0073 = A00("FETCH_GIFT_SUBSCRIBER_COUNT_FROM_PRODUCT", "fetch_gift_subscriber_count_from_product", 72);
        Pj3 pj3A0074 = A00("REVOKE_ALL_ENTITLEMENT_FOR_USER", "revoke_all_entitlement_for_user", 73);
        Pj3 pj3A0075 = A00("FETCH_CREATOR_EARNINGS", "fetch_creator_earnings", 74);
        Pj3 pj3A0076 = A00("FETCH_PRODUCT_DETAILS", "fetch_product_details", 75);
        Pj3 pj3A0077 = A00("FETCH_IAP_EXTERNAL_PRODUCT_ID", "fetch_iap_external_product_id", 76);
        Pj3 pj3A0078 = A00("SEED_DIGITAL_BALANCE", "seed_digital_balance", 77);
        Pj3 pj3A0079 = A00("REVENUE_RECOGNITION_SUBSCRIPTION_CHARGE", "revenue_recognition_subscription_charge", 78);
        Pj3 pj3A0080 = A00("REVENUE_RECOGNITION_GOOGLE_CONFIRMATION", "revenue_recognition_google_confirmation", 79);
        Pj3 pj3A0081 = A00("REVENUE_RECOGNITION_PAYMENT_REFUND", "revenue_recognition_payment_refund", 80);
        Pj3 pj3A0082 = A00("REVENUE_RECOGNITION_UPGRADE", "revenue_recognition_upgrade", 81);
        Pj3 pj3A0083 = A00("REVENUE_RECOGNITION_DOWNGRADE", "revenue_recognition_downgrade", 82);
        Pj3 pj3A0084 = A00("TRANSFER_HORIZON_STORE_DIGITAL_BALANCE", "transfer_horizon_store_digital_balance", 83);
        Pj3 pj3A0085 = A00("FREEMIUM", "freemium", 84);
        Pj3 pj3A0086 = A00("EVENT_MANAGER", "event_manager", 85);
        Pj3 pj3A0087 = A00("SUBSCRIPTION_TOP_UP", "subscription_top_up", 86);
        Pj3 pj3A0088 = A00("EXPIRE_DIGITAL_BALANCE", "expire_digital_balance", 87);
        Pj3 pj3A0089 = A00("REVOKE_ALL_ENTITLEMENT_FOR_BUSINESS", "revoke_all_entitlement_for_business", 88);
        Pj3 pj3A0090 = A00("FETCH_ENTITLEMENT_STATUS", "fetch_entitlement_status", 89);
        Pj3 pj3A0091 = A00("TRANSFER", "transfer", 90);
        Pj3 pj3A0092 = A00("FETCH_DIGITAL_BALANCE_FUND_TRANSACTION_DETAILS", "fetch_digital_balance_fund_transaction_details", 91);
        Pj3 pj3A0093 = A00("RETURN", "return", 92);
        Pj3 pj3A0094 = A00("CREATE_SUBSCRIPTION_GIFT_OPTIONS", "create_subscription_gift_options", 93);
        Pj3 pj3A0095 = A00("FETCH_SUBSCRIPTION_DETAILS", "fetch_subscription_details", 94);
        Pj3 pj3A0096 = A00("UPDATE_SUBSCRIPTION_CREDENTIAL", "update_subscription_credential", 95);
        Pj3 pj3A0097 = A00("CROSS_GRADE_FOR_PB_SUBSCRIPTION", "cross_grade_for_pb_subscription", 96);
        Pj3 pj3A0098 = A00("UPDATE_SUBSCRIPTION_OWNER", "update_subscription_owner", 97);
        Pj3 pj3A0099 = A00("FETCH_GIFT_OPTION_DETAILS", "fetch_gift_option_details", 98);
        Pj3[] pj3Arr = new Pj3[99];
        System.arraycopy(new Pj3[]{pj3A00, pj3A002, pj3A003, pj3A004, pj3A005, pj3A006, pj3A007, pj3A008, pj3A009, pj3A0010, pj3A0011, pj3A0012, pj3A0013, pj3A0014, pj3A0015, pj3A0016, pj3A0017, pj3A0018, pj3A0019, pj3A0020, pj3A0021, pj3A0022, pj3A0023, pj3A0024, pj3A0025, pj3A0026, pj3A0027}, 0, pj3Arr, 0, 27);
        System.arraycopy(new Pj3[]{pj3A0028, pj3A0029, pj3A0030, pj3A0031, pj3A0032, pj3A0033, pj3A0034, pj3A0035, pj3A0036, pj3A0037, pj3A0038, pj3A0039, pj3A0040, pj3A0041, pj3A0042, pj3A0043, pj3A0044, pj3A0045, pj3A0046, pj3A0047, pj3A0048, pj3A0049, pj3A0050, pj3A0051, pj3A0052, pj3A0053, pj3A0054}, 0, pj3Arr, 27, 27);
        System.arraycopy(new Pj3[]{pj3A0055, pj3A0056, pj3A0057, pj3A0058, pj3A0059, pj3A0060, pj3A0061, pj3A0062, pj3A0063, pj3A0064, pj3A0065, pj3A0066, pj3A0067, pj3A0068, pj3A0069, pj3A0070, pj3A0071, pj3A0072, pj3A0073, pj3A0074, pj3A0075, pj3A0076, pj3A0077, pj3A0078, pj3A0079, pj3A0080, pj3A0081}, 0, pj3Arr, 54, 27);
        System.arraycopy(new Pj3[]{pj3A0082, pj3A0083, pj3A0084, pj3A0085, pj3A0086, pj3A0087, pj3A0088, pj3A0089, pj3A0090, pj3A0091, pj3A0092, pj3A0093, pj3A0094, pj3A0095, pj3A0096, pj3A0097, pj3A0098, pj3A0099}, 0, pj3Arr, 81, 18);
        A00 = pj3Arr;
    }

    public Pj3(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static Pj3 A00(String str, String str2, int i) {
        return new Pj3(str, i, str2);
    }

    public static Pj3 valueOf(String str) {
        return (Pj3) Enum.valueOf(Pj3.class, str);
    }

    public static Pj3[] values() {
        return (Pj3[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
