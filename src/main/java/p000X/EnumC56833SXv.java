package p000X;

import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SXv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56833SXv implements AnonymousClass088 {
    public static final /* synthetic */ EnumC56833SXv[] A00;
    public static final EnumC56833SXv A01;
    public static final EnumC56833SXv A02;
    public final String mValue;

    static {
        EnumC56833SXv enumC56833SXvA00 = A00("APPLE_PAY", "apple_pay", 0);
        EnumC56833SXv enumC56833SXvA002 = A00("APPLE_IAP", "apple_iap", 1);
        EnumC56833SXv enumC56833SXvA003 = A00("CREDIT_CARD", "credit_card", 2);
        A01 = enumC56833SXvA003;
        EnumC56833SXv enumC56833SXvA004 = A00("DEBIT_CARD_PAYOUT", "debit_card_payout", 3);
        EnumC56833SXv enumC56833SXvA005 = A00("PAYPAL_BA", "paypal_ba", 4);
        A02 = enumC56833SXvA005;
        EnumC56833SXv enumC56833SXvA006 = A00("PAYPAL_TOKEN", "paypal_token", 5);
        EnumC56833SXv enumC56833SXvA007 = A00("PAYPAL_PAYOUT", "paypal_payout", 6);
        EnumC56833SXv enumC56833SXvA008 = A00("PAYONEER", "payoneer", 7);
        EnumC56833SXv enumC56833SXvA009 = A00("STORED_CREDIT", "stored_credit", 8);
        EnumC56833SXv enumC56833SXvA0010 = A00("FACEBOOK_PAY", "facebook_pay", 9);
        EnumC56833SXv enumC56833SXvA0011 = A00("META_PAY", "meta_pay", 10);
        EnumC56833SXv enumC56833SXvA0012 = A00("ADS_STORED_BALANCE", "ads_stored_balance", 11);
        EnumC56833SXv enumC56833SXvA0013 = A00("NEW_BUSINESS_STORED_BALANCE", "new_business_store_balance", 12);
        EnumC56833SXv enumC56833SXvA0014 = A00("EXTENDED_CREDIT", "extended_credit", 13);
        EnumC56833SXv enumC56833SXvA0015 = A00("NEW_EXTENDED_CREDIT", "new_extended_credit", 14);
        EnumC56833SXv enumC56833SXvA0016 = A00("FB_TOKEN", "fb_token", 15);
        EnumC56833SXv enumC56833SXvA0017 = A00("UPI", "upi", 16);
        EnumC56833SXv enumC56833SXvA0018 = A00("EXTERNAL_UPI", "external_upi", 17);
        EnumC56833SXv enumC56833SXvA0019 = A00("DIRECT_DEBIT", "direct_debit", 18);
        EnumC56833SXv enumC56833SXvA0020 = A00("EXTERNAL_WALLET", "external_wallet", 19);
        EnumC56833SXv enumC56833SXvA0021 = A00("STORED_VALUE", "stored_value", 20);
        EnumC56833SXv enumC56833SXvA0022 = A00("NET_BANKING", "net_banking", 21);
        EnumC56833SXv enumC56833SXvA0023 = A00("NET_BANKING_BUALUANG", "net_banking_bualuang", 22);
        EnumC56833SXv enumC56833SXvA0024 = A00("NET_BANKING_KMA", "net_banking_kma", 23);
        EnumC56833SXv enumC56833SXvA0025 = A00("NET_BANKING_SCB", "net_banking_scb", 24);
        EnumC56833SXv enumC56833SXvA0026 = A00("NET_BANKING_KRUNGTHAI_NEXT", "net_banking_krungthai_next", 25);
        EnumC56833SXv enumC56833SXvA0027 = A00("NET_BANKING_K_PLUS", "net_banking_k_plus", 26);
        EnumC56833SXv enumC56833SXvA0028 = A00("ALT_PAY", "alt_pay", 27);
        EnumC56833SXv enumC56833SXvA0029 = A00("GIFTCARD", "giftcard", 28);
        EnumC56833SXv enumC56833SXvA0030 = A00("GIFTCARD_BALANCE", "giftcard_balance", 29);
        EnumC56833SXv enumC56833SXvA0031 = A00("AFFIRM", "affirm", 30);
        EnumC56833SXv enumC56833SXvA0032 = A00("DUMMY", "dummy", 31);
        EnumC56833SXv enumC56833SXvA0033 = A00("MOCK_OPAQUE_REDIRECT_LPM", "mock_opaque_redirect_lpm", 32);
        EnumC56833SXv enumC56833SXvA0034 = A00("WA_EXTERNAL_WALLET", "wa_external_wallet", 33);
        EnumC56833SXv enumC56833SXvA0035 = A00("NEW_CREDIT_CARD", "new_credit_card", 34);
        EnumC56833SXv enumC56833SXvA0036 = A00("NEW_PAYPAL_BA", "new_paypal_ba", 35);
        EnumC56833SXv enumC56833SXvA0037 = A00("NEW_EXTERNAL_WALLET", "new_external_wallet", 36);
        EnumC56833SXv enumC56833SXvA0038 = A00("NEW_WA_EXTERNAL_WALLET", "wa_new_external_wallet", 37);
        EnumC56833SXv enumC56833SXvA0039 = A00("NEW_CREDENTIAL_NUX", "new_credential_nux", 38);
        EnumC56833SXv enumC56833SXvA0040 = A00("NETWORK_TOKEN", "network_token", 39);
        EnumC56833SXv enumC56833SXvA0041 = A00("SHOP_PAY", "shop_pay", 40);
        EnumC56833SXv enumC56833SXvA0042 = A00("NEW_SHOP_PAY", "new_shop_pay", 41);
        EnumC56833SXv enumC56833SXvA0043 = A00("NEW_PAYPAL_CHECKOUT", "new_paypal_checkout", 42);
        EnumC56833SXv enumC56833SXvA0044 = A00("NEW_PAYPAL_BNPL_CHECKOUT", "new_paypal_bnpl_checkout", 43);
        EnumC56833SXv enumC56833SXvA0045 = A00("EXTERNAL_CREDENTIAL", "external_credential", 44);
        EnumC56833SXv enumC56833SXvA0046 = A00("QR_CODE", "qr_code", 45);
        EnumC56833SXv enumC56833SXvA0047 = A00("CREDIT_CARD_DINERSCLUB", "credit_card_dinersclub", 46);
        EnumC56833SXv enumC56833SXvA0048 = A00("CREDIT_CARD_AMERICANEXPRESS", "credit_card_americanexpress", 47);
        EnumC56833SXv enumC56833SXvA0049 = A00("CREDIT_CARD_DISCOVER", "credit_card_discover", 48);
        EnumC56833SXv enumC56833SXvA0050 = A00("CREDIT_CARD_ELO", "credit_card_elo", 49);
        EnumC56833SXv enumC56833SXvA0051 = A00("CREDIT_CARD_INTERAC", "credit_card_interac", 50);
        EnumC56833SXv enumC56833SXvA0052 = A00("CREDIT_CARD_JCB", "credit_card_jcb", 51);
        EnumC56833SXv enumC56833SXvA0053 = A00("CREDIT_CARD_MASTERCARD", "credit_card_mastercard", 52);
        EnumC56833SXv enumC56833SXvA0054 = A00("CREDIT_CARD_PIN_ONLY", "credit_card_pin_only", 53);
        EnumC56833SXv enumC56833SXvA0055 = A00("CREDIT_CARD_CUP", "credit_card_cup", 54);
        EnumC56833SXv enumC56833SXvA0056 = A00("CREDIT_CARD_VISA", "credit_card_visa", 55);
        EnumC56833SXv enumC56833SXvA0057 = A00("CREDIT_CARD_RUPAY", "credit_card_rupay", 56);
        EnumC56833SXv enumC56833SXvA0058 = A00("CREDIT_CARD_MAESTRO", "credit_card_maestro", 57);
        EnumC56833SXv enumC56833SXvA0059 = A00("INCENTIVE_FUNDING", "incentive_funding", 58);
        EnumC56833SXv enumC56833SXvA0060 = A00(PriceTableAnnotation$Companion.OFFER, "offer", 59);
        EnumC56833SXv enumC56833SXvA0061 = A00("REWARD", "reward", 60);
        EnumC56833SXv enumC56833SXvA0062 = A00("INCENTIVE_MOR_OMNIPE_MIGRATION", "incentive_mor_omnipe_migration", 61);
        EnumC56833SXv enumC56833SXvA0063 = A00("INCENTIVE_MOR_OMNIPE_MIGRATION_MERCHANT_FUNDED", "incentive_mor_omnipe_migration_merchant_funded", 62);
        EnumC56833SXv enumC56833SXvA0064 = A00("INCENTIVE_NMOR_OMNIPE_MIGRATION", "incentive_nmor_omnipe_migration", 63);
        EnumC56833SXv enumC56833SXvA0065 = A00("META_REWARD_DONATION", "meta_reward_donation", 64);
        EnumC56833SXv enumC56833SXvA0066 = A00("META_DUMMY", "meta_dummy", 65);
        EnumC56833SXv enumC56833SXvA0067 = A00("VIRTUAL_CARD_KLARNA_BNPL", "virtual_card_klarna_bnpl", 66);
        EnumC56833SXv enumC56833SXvA0068 = A00("HPP_PAYMENT_LINK", "hpp_payment_link", 67);
        EnumC56833SXv enumC56833SXvA0069 = A00("PIX_KEY", "pix_key", 68);
        EnumC56833SXv enumC56833SXvA0070 = A00("PIX", "pix", 69);
        EnumC56833SXv enumC56833SXvA0071 = A00("PAY_ON_DELIVERY", "pay_on_delivery", 70);
        EnumC56833SXv enumC56833SXvA0072 = A00("GOOGLE_PAY", "google_pay", 71);
        EnumC56833SXv enumC56833SXvA0073 = A00("SHOPIFY_BNPL", "shopify_bnpl", 72);
        EnumC56833SXv enumC56833SXvA0074 = A00("EARNINGS_PAYOUT", "earnings_payout", 73);
        EnumC56833SXv enumC56833SXvA0075 = A00("SHOPIFY_OTC", "shopify_otc", 74);
        EnumC56833SXv enumC56833SXvA0076 = A00("SOFORT", "sofort", 75);
        EnumC56833SXv enumC56833SXvA0077 = A00("MOMO", "momo", 76);
        EnumC56833SXv enumC56833SXvA0078 = A00("PAYOUT_CONSUMER_EARNING", "payout_consumer_earning", 77);
        EnumC56833SXv enumC56833SXvA0079 = A00("KBANK", "kbank", 78);
        EnumC56833SXv enumC56833SXvA0080 = A00("TOUCH_N_GO", "touch_n_go", 79);
        EnumC56833SXv enumC56833SXvA0081 = A00("GCASH", "gcash", 80);
        EnumC56833SXv enumC56833SXvA0082 = A00("DANA", "dana", 81);
        EnumC56833SXv enumC56833SXvA0083 = A00("ALIPAY", "alipay", 82);
        EnumC56833SXv[] enumC56833SXvArr = new EnumC56833SXv[83];
        System.arraycopy(new EnumC56833SXv[]{enumC56833SXvA00, enumC56833SXvA002, enumC56833SXvA003, enumC56833SXvA004, enumC56833SXvA005, enumC56833SXvA006, enumC56833SXvA007, enumC56833SXvA008, enumC56833SXvA009, enumC56833SXvA0010, enumC56833SXvA0011, enumC56833SXvA0012, enumC56833SXvA0013, enumC56833SXvA0014, enumC56833SXvA0015, enumC56833SXvA0016, enumC56833SXvA0017, enumC56833SXvA0018, enumC56833SXvA0019, enumC56833SXvA0020, enumC56833SXvA0021, enumC56833SXvA0022, enumC56833SXvA0023, enumC56833SXvA0024, enumC56833SXvA0025, enumC56833SXvA0026, enumC56833SXvA0027}, 0, enumC56833SXvArr, 0, 27);
        System.arraycopy(new EnumC56833SXv[]{enumC56833SXvA0028, enumC56833SXvA0029, enumC56833SXvA0030, enumC56833SXvA0031, enumC56833SXvA0032, enumC56833SXvA0033, enumC56833SXvA0034, enumC56833SXvA0035, enumC56833SXvA0036, enumC56833SXvA0037, enumC56833SXvA0038, enumC56833SXvA0039, enumC56833SXvA0040, enumC56833SXvA0041, enumC56833SXvA0042, enumC56833SXvA0043, enumC56833SXvA0044, enumC56833SXvA0045, enumC56833SXvA0046, enumC56833SXvA0047, enumC56833SXvA0048, enumC56833SXvA0049, enumC56833SXvA0050, enumC56833SXvA0051, enumC56833SXvA0052, enumC56833SXvA0053, enumC56833SXvA0054}, 0, enumC56833SXvArr, 27, 27);
        System.arraycopy(new EnumC56833SXv[]{enumC56833SXvA0055, enumC56833SXvA0056, enumC56833SXvA0057, enumC56833SXvA0058, enumC56833SXvA0059, enumC56833SXvA0060, enumC56833SXvA0061, enumC56833SXvA0062, enumC56833SXvA0063, enumC56833SXvA0064, enumC56833SXvA0065, enumC56833SXvA0066, enumC56833SXvA0067, enumC56833SXvA0068, enumC56833SXvA0069, enumC56833SXvA0070, enumC56833SXvA0071, enumC56833SXvA0072, enumC56833SXvA0073, enumC56833SXvA0074, enumC56833SXvA0075, enumC56833SXvA0076, enumC56833SXvA0077, enumC56833SXvA0078, enumC56833SXvA0079, enumC56833SXvA0080, enumC56833SXvA0081}, 0, enumC56833SXvArr, 54, 27);
        System.arraycopy(new EnumC56833SXv[]{enumC56833SXvA0082, enumC56833SXvA0083}, 0, enumC56833SXvArr, 81, 2);
        A00 = enumC56833SXvArr;
    }

    public EnumC56833SXv(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static EnumC56833SXv A00(String str, String str2, int i) {
        return new EnumC56833SXv(str, i, str2);
    }

    public static EnumC56833SXv valueOf(String str) {
        return (EnumC56833SXv) Enum.valueOf(EnumC56833SXv.class, str);
    }

    public static EnumC56833SXv[] values() {
        return (EnumC56833SXv[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
