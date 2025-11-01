package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.PriceTableAnnotation$Companion;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SXy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56835SXy implements AnonymousClass088 {
    public static final /* synthetic */ EnumC56835SXy[] A00;
    public static final EnumC56835SXy A01;
    public static final EnumC56835SXy A02;
    public static final EnumC56835SXy A03;
    public static final EnumC56835SXy A04;
    public static final EnumC56835SXy A05;
    public static final EnumC56835SXy A06;
    public static final EnumC56835SXy A07;
    public static final EnumC56835SXy A08;
    public static final EnumC56835SXy A09;
    public static final EnumC56835SXy A0A;
    public static final EnumC56835SXy A0B;
    public static final EnumC56835SXy A0C;
    public static final EnumC56835SXy A0D;
    public static final EnumC56835SXy A0E;
    public static final EnumC56835SXy A0F;
    public static final EnumC56835SXy A0G;
    public static final EnumC56835SXy A0H;
    public static final EnumC56835SXy A0I;
    public static final EnumC56835SXy A0J;
    public static final EnumC56835SXy A0K;
    public static final EnumC56835SXy A0L;
    public static final EnumC56835SXy A0M;
    public static final EnumC56835SXy A0N;
    public final String mValue;

    static {
        EnumC56835SXy[] enumC56835SXyArr = new EnumC56835SXy[219];
        EnumC56835SXy enumC56835SXyA00 = A00("AD_PUBLISHER", "ad_publisher", 0);
        EnumC56835SXy enumC56835SXyA002 = A00("ADS_MANAGER", "ads_manager", 1);
        EnumC56835SXy enumC56835SXyA003 = A00("ADS_META_PAY_CC_SHARING", "ads_meta_pay_cc_sharing", 2);
        EnumC56835SXy enumC56835SXyA004 = A00("AGE_VERIFICATION_CCV", "age_verification_ccv", 3);
        EnumC56835SXy enumC56835SXyA005 = A00("AI_CHECKOUT", "ai_checkout", 4);
        EnumC56835SXy enumC56835SXyA006 = A00("AURORA", "aurora", 5);
        EnumC56835SXy enumC56835SXyA007 = A00("BILLING", "billing", 6);
        EnumC56835SXy enumC56835SXyA008 = A00("BILLING_HUB", "billing_hub", 7);
        EnumC56835SXy enumC56835SXyA009 = A00("BILLING_WIZARD", "billing_wizard", 8);
        EnumC56835SXy enumC56835SXyA0010 = A00("BUSINESS_AI_AGENT", "business_ai_agent", 9);
        EnumC56835SXy enumC56835SXyA0011 = A00("CAL_SETTING", "cal_setting", 10);
        EnumC56835SXy enumC56835SXyA0012 = A00("CARD_LINKED_REWARDS", "card_linked_rewards", 11);
        EnumC56835SXy enumC56835SXyA0013 = A00("CARRIER_MONETIZATION", "carrier_monetization", 12);
        EnumC56835SXy enumC56835SXyA0014 = A00("CONNECT_VIA_IAW", "connect_via_iaw", 13);
        EnumC56835SXy enumC56835SXyA0015 = A00("CONSUMER_STORED_BALANCE", "consumer_stored_balance", 14);
        EnumC56835SXy enumC56835SXyA0016 = A00("CONTACTLESS_PAYMENT", "contactless_payment", 15);
        EnumC56835SXy enumC56835SXyA0017 = A00("CREATOR_MARKETPLACE", "creator marketplace", 16);
        EnumC56835SXy enumC56835SXyA0018 = A00("CREATOR_STOREFRONT", "creator_storefront", 17);
        EnumC56835SXy enumC56835SXyA0019 = A00("CREATORS_AS_MARKETER_AFFILIATE", "cam_affiliate", 18);
        EnumC56835SXy enumC56835SXyA0020 = A00("DIGITAL_CODE", "digital_code", 19);
        EnumC56835SXy enumC56835SXyA0021 = A00("DIGITAL_COLLECTIBLES", "digital_collectibles", 20);
        EnumC56835SXy enumC56835SXyA0022 = A00("DUMMY_FIRST_PARTY_V2", "dummy_first_party_v2", 21);
        EnumC56835SXy enumC56835SXyA0023 = A00("DUMMY_THIRD_PARTY_V2", "dummy_third_party_v2", 22);
        EnumC56835SXy enumC56835SXyA0024 = A00("ECP", "ecp", 23);
        A01 = enumC56835SXyA0024;
        System.arraycopy(new EnumC56835SXy[]{enumC56835SXyA00, enumC56835SXyA002, enumC56835SXyA003, enumC56835SXyA004, enumC56835SXyA005, enumC56835SXyA006, enumC56835SXyA007, enumC56835SXyA008, enumC56835SXyA009, enumC56835SXyA0010, enumC56835SXyA0011, enumC56835SXyA0012, enumC56835SXyA0013, enumC56835SXyA0014, enumC56835SXyA0015, enumC56835SXyA0016, enumC56835SXyA0017, enumC56835SXyA0018, enumC56835SXyA0019, enumC56835SXyA0020, enumC56835SXyA0021, enumC56835SXyA0022, enumC56835SXyA0023, enumC56835SXyA0024, A00("FB_BROWSER_PAYMENT", "fb_browser_payment", 24), A00("FB_DIGITAL_COLLECTIBLES", "fb_digital_collectibles", 25), A00("FB_DIGITAL_COLLECTIBLES_PAYMENTS", "fb_digital_collectibles_payments", 26)}, 0, enumC56835SXyArr, 0, 27);
        EnumC56835SXy enumC56835SXyA0025 = A00("FB_MINTING", "fb_minting", 27);
        EnumC56835SXy enumC56835SXyA0026 = A00("FBPAY_CARD_TOKENIZATION", "fbpay_card_tokenization", 28);
        EnumC56835SXy enumC56835SXyA0027 = A00("FBPAY_HUB", "fbpay_hub", 29);
        A02 = enumC56835SXyA0027;
        EnumC56835SXy enumC56835SXyA0028 = A00("FINANCIAL_SERVICES", "financial_services", 30);
        EnumC56835SXy enumC56835SXyA0029 = A00("FRAUD_CHECK", "fraud_check", 31);
        EnumC56835SXy enumC56835SXyA0030 = A00("GAME_TIPPING", "game_tipping", 32);
        EnumC56835SXy enumC56835SXyA0031 = A00("IAB_AUTOFILL", "iab_autofill", 33);
        EnumC56835SXy enumC56835SXyA0032 = A00("IAB_AUTOFILL_BINDING_UPDATER", "iab_autofill_binding_updater", 34);
        EnumC56835SXy enumC56835SXyA0033 = A00("IAB_AUTOFILL_CROSS_APP", "iab_autofill_cross_app", 35);
        EnumC56835SXy enumC56835SXyA0034 = A00("IAB_AUTOFILL_CROSS_APP_MIGRATION", "iab_autofill_cross_app_migration", 36);
        EnumC56835SXy enumC56835SXyA0035 = A00("IAB_AUTOFILL_LOOKBACKV3_CREDENTIAL_BINDING", "iab_autofill_lookbackv3_credential_binding", 37);
        EnumC56835SXy enumC56835SXyA0036 = A00("IAB_AUTOFILL_MIGRATION", "iab_autofill_migration", 38);
        EnumC56835SXy enumC56835SXyA0037 = A00("IAB_AUTOFILL_SILENT_BINDING", "iab_autofill_silent_binding", 39);
        EnumC56835SXy enumC56835SXyA0038 = A00("IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN", "iab_autofill_unbound_card_trusted_device_chain", 40);
        EnumC56835SXy enumC56835SXyA0039 = A00("IAP_ADS_BILLING", "iap_ads_billing", 41);
        EnumC56835SXy enumC56835SXyA0040 = A00("IAP_AFS_SUBSCRIPTION", "iap_afs_subscription", 42);
        A03 = enumC56835SXyA0040;
        EnumC56835SXy enumC56835SXyA0041 = A00("IAP_ALL_PRODUCTS", "iap_all_products", 43);
        A04 = enumC56835SXyA0041;
        EnumC56835SXy enumC56835SXyA0042 = A00("IAP_ASTERIA_SUBSCRIPTION", "iap_asteria_subscription", 44);
        A05 = enumC56835SXyA0042;
        EnumC56835SXy enumC56835SXyA0043 = A00("IAP_AVATAR_CONTENT", "iap_avatar_content", 45);
        A06 = enumC56835SXyA0043;
        EnumC56835SXy enumC56835SXyA0044 = A00("IAP_BUSINESS_AI_AGENT", "iap_business_ai_agent", 46);
        EnumC56835SXy enumC56835SXyA0045 = A00("IAP_CREATOR_STOREFRONT", "iap_creator_storefront", 47);
        A07 = enumC56835SXyA0045;
        EnumC56835SXy enumC56835SXyA0046 = A00("IAP_DCP_DEMO", "iap_dcp_demo", 48);
        A08 = enumC56835SXyA0046;
        EnumC56835SXy enumC56835SXyA0047 = A00("IAP_FAN_FUNDING", "iap_fan_funding", 49);
        A09 = enumC56835SXyA0047;
        EnumC56835SXy enumC56835SXyA0048 = A00("IAP_GAME_TIPPING", "iap_game_tipping", 50);
        A0A = enumC56835SXyA0048;
        EnumC56835SXy enumC56835SXyA0049 = A00("IAP_GAMES_SUBSCRIPTION", "iap_games_subscription", 51);
        EnumC56835SXy enumC56835SXyA0050 = A00("IAP_HORIZON_PURCHASES", "iap_horizon_purchases", 52);
        A0B = enumC56835SXyA0050;
        EnumC56835SXy enumC56835SXyA0051 = A00("IAP_INSTAGRAM_CONTENT_APPRECIATION", "iap_instagram_content_appreciation", 53);
        System.arraycopy(new EnumC56835SXy[]{enumC56835SXyA0025, enumC56835SXyA0026, enumC56835SXyA0027, enumC56835SXyA0028, enumC56835SXyA0029, enumC56835SXyA0030, enumC56835SXyA0031, enumC56835SXyA0032, enumC56835SXyA0033, enumC56835SXyA0034, enumC56835SXyA0035, enumC56835SXyA0036, enumC56835SXyA0037, enumC56835SXyA0038, enumC56835SXyA0039, enumC56835SXyA0040, enumC56835SXyA0041, enumC56835SXyA0042, enumC56835SXyA0043, enumC56835SXyA0044, enumC56835SXyA0045, enumC56835SXyA0046, enumC56835SXyA0047, enumC56835SXyA0048, enumC56835SXyA0049, enumC56835SXyA0050, enumC56835SXyA0051}, 0, enumC56835SXyArr, 27, 27);
        A0C = enumC56835SXyA0051;
        EnumC56835SXy enumC56835SXyA0052 = A00("IAP_INSTAGRAM_FAN_SUBS", "iap_instagram_fan_subs", 54);
        A0D = enumC56835SXyA0052;
        EnumC56835SXy enumC56835SXyA0053 = A00("IAP_INSTAGRAM_P2A", "iap_instagram_p2a", 55);
        EnumC56835SXy enumC56835SXyA0054 = A00("IAP_INSTAGRAM_USERPAY_BADGES", "iap_instagram_userpay_badges", 56);
        A0E = enumC56835SXyA0054;
        EnumC56835SXy enumC56835SXyA0055 = A00("IAP_INSTANT_GAME", "iap_instant_game", 57);
        A0F = enumC56835SXyA0055;
        EnumC56835SXy enumC56835SXyA0056 = A00("IAP_META_GEM", "iap_meta_gem", 58);
        EnumC56835SXy enumC56835SXyA0057 = A00("IAP_MV4B", "iap_mv4b", 59);
        A0G = enumC56835SXyA0057;
        EnumC56835SXy enumC56835SXyA0058 = A00("IAP_MV_DIGIGOODS", "iap_mv_digigoods", 60);
        EnumC56835SXy enumC56835SXyA0059 = A00("IAP_MV_PAID_TOKEN", "iap_mv_paid_token", 61);
        A0H = enumC56835SXyA0059;
        EnumC56835SXy enumC56835SXyA0060 = A00("IAP_NFT", "iap_nft", 62);
        EnumC56835SXy enumC56835SXyA0061 = A00("IAP_NME_SUBSCRIPTION", "iap_nme_subscription", 63);
        A0I = enumC56835SXyA0061;
        EnumC56835SXy enumC56835SXyA0062 = A00("IAP_NON_CONSUMABLE_VIDEO", "iap_non_consumable_video", 64);
        EnumC56835SXy enumC56835SXyA0063 = A00("IAP_PAID_ONLINE_EVENT", "iap_paid_online_event", 65);
        EnumC56835SXy enumC56835SXyA0064 = A00("IAP_SUPER_MEET_AND_GREET", "iap_super_meet_and_greet", 66);
        EnumC56835SXy enumC56835SXyA0065 = A00("IAP_SUPER_VIRTUAL_GIFT", "iap_super_virtual_gift", 67);
        EnumC56835SXy enumC56835SXyA0066 = A00("IAP_WA_BUSINESS_CREDIT", "iap_wa_business_credit", 68);
        EnumC56835SXy enumC56835SXyA0067 = A00("IAP_WA_BUSINESS_SUBS", "iap_wa_business_subscription", 69);
        A0J = enumC56835SXyA0067;
        EnumC56835SXy enumC56835SXyA0068 = A00("IAP_WA_PAID_CHANNEL", "iap_wa_paid_channel", 70);
        A0K = enumC56835SXyA0068;
        System.arraycopy(new EnumC56835SXy[]{enumC56835SXyA0052, enumC56835SXyA0053, enumC56835SXyA0054, enumC56835SXyA0055, enumC56835SXyA0056, enumC56835SXyA0057, enumC56835SXyA0058, enumC56835SXyA0059, enumC56835SXyA0060, enumC56835SXyA0061, enumC56835SXyA0062, enumC56835SXyA0063, enumC56835SXyA0064, enumC56835SXyA0065, enumC56835SXyA0066, enumC56835SXyA0067, enumC56835SXyA0068, A00("IG_DIGITAL_COLLECTIBLES", "ig_digital_collectibles", 71), A00("IG_DIGITAL_COLLECTIBLES_PAYMENTS", "ig_digital_collectibles_payments", 72), A00("IG_MINTING", "ig_minting", 73), A00("IG_MOR_DONATIONS", "ig_mor_donations", 74), A00("IG_NMOR_DONATION_P4P", "ig_nmor_donation_p4p", 75), A00("IG_NMOR_P2B", "ig_nmor_p2b", 76), A00("IG_NMOR_SHOP_ADS", "nmor_shop_ads_ig", 77), A00("IG_NMOR_SHOPPING", "ig_nmor_shopping", 78), A00("IG_NMOR_SHOPPING_ONBOARDING", "ig_nmor_shopping_onboarding", 79), A00("IG_PAYMENT_SETTINGS", "ig_payment_settings", 80)}, 0, enumC56835SXyArr, 54, 27);
        System.arraycopy(new EnumC56835SXy[]{A00("IN_APP_WEBVIEWER_PURCHASE", "in_app_webviewer_purchase", 81), A00("INSTAGRAM_CONTENT_APPRECIATION", "instagram_content_appreciation", 82), A00("INSTAGRAM_FAN_SUBS", "instagram_fan_subs", 83), A00("INSTAGRAM_P2M", "instagram_p2m", 84), A00("INSTAGRAM_USERPAY_BADGES", "instagram_userpay_badges", 85), A00("LEAD_GEN", "lead_gen", 86), A00("LITE_CHECKOUT", "lite_checkout", 87), A00("LOYALTY", "loyalty", 88), A00("MENU", "menu", 89), A00("MERCHANT_LOYALTY", "merchant_loyalty", 90), new EnumC56835SXy("MERCHANT_ONBOARDING", 91, "MERCHANT_ONBOARDING"), A00("MESSENGER_BUSINESS_MESSAGING_API", "messenger_business_messaging_api", 92), A00("MESSENGER_P2M", "messenger_p2m", 93), A00("META_CHECKOUT_SDK", "meta_checkout_sdk", 94), A00("META_PAY_VAULT", "meta_pay_vault", 95), A00("META_PAY_WALLET", "meta_pay_wallet", 96), A00("META_REWARD", "meta_reward", 97), A00("MOR_ADS_AFA", "mor_ads_afa", 98), A00("MOR_ADS_AUTH", "mor_ads_auth", 99), A00("MOR_ADS_BUSINESS", "mor_ads_business", 100), A00("MOR_ADS_CONSENT", "mor_ads_consent", 101), A00("MOR_ADS_CONSENT_AFA", "mor_ads_consent_afa", 102), A00("MOR_ADS_INVOICE", "mor_ads_invoice", 103), A00("MOR_ADS_RISK_3DS_AUTHENTICATION", "mor_ads_risk_3ds_authentication", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), A00("MOR_ADS_STORED_BALANCE", "mor_ads_stored_balance", 105), A00("MOR_AFS_SUBSCRIPTION", "mor_afs_subscription", 106), A00("MOR_AIRMAIL", "mor_airmail", 107)}, 0, enumC56835SXyArr, 81, 27);
        System.arraycopy(new EnumC56835SXy[]{A00("MOR_ALT_APP_STORES", "mor_alt_app_stores", MinidumpReader.MODULE_FULL_SIZE), A00("MOR_ASTERIA_SUBSCRIPTION", "mor_asteria_subscription", 109), A00("MOR_BILL", "mor_bill", 110), A00("MOR_BILLING_OMEGA_INVOICE", "mor_billing_omega_invoice", 111), A00("MOR_BIZ_MESSAGING", "mor_biz_messaging", 112), A00("MOR_CP_RETURN_LABEL", "mor_cp_return_label", 113), A00("MOR_DONATIONS", "mor_donations", 114), A00("MOR_DONATIONS_CAUSE_FOR_CHARITIES", "mor_donations_cause_for_charities", 115), A00("MOR_DONATIONS_MATCHING_CONFIRMATION", "mor_donations_matching_confirmation", 116), A00("MOR_DONATIONS_MATCHING_PLEDGE", "mor_donations_matching_pledge", 117), A00("MOR_EVENT_TICKETING", "mor_event_ticketing", 118), A00("MOR_FACEBOOK_SHOP", "mor_facebook_shop", 119), A00("MOR_FAN_FUNDING", "mor_fan_funding", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), A00("MOR_GAME_TIPPING_TOKEN", "mor_game_tipping_token", 121), A00("MOR_GAMES_SUBSCRIPTION", "mor_games_subscription", 122), A00("MOR_GIFTS", "mor_gifts", 123), A00("MOR_HORIZON_STORE", "mor_horizon_store", 124), A00("MOR_INSTANT_GAMES", "mor_instant_games", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), A00("MOR_LLM_DEVELOPER_API", "mor_llm_developer_api", 126), A00("MOR_MARKETPLACE_PARTNER_CLICKS", "mor_marketplace_partner_clicks", StringTreeSet.OFFSET_BASE_ENCODING), A00("MOR_MESSENGER_COMMERCE", "mor_messenger_commerce", 128), A00("MOR_MV4B", "mor_mv4b", 129), A00("MOR_NME_SUBSCRIPTION", "mor_nme_subscription", 130), A00("MOR_NON_CONSUMABLE_VIDEO", "mor_non_consumable_video", 131), A00("MOR_NONE", "mor_none", 132), A00("MOR_OCULUS_CV1", "mor_oculus_cv1", 133), A00("MOR_OCULUS_LAUNCH_V1", "mor_oculus_launch_v1", 134)}, 0, enumC56835SXyArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new EnumC56835SXy[]{A00("MOR_OCULUS_LAUNCH_V2", "mor_oculus_launch_v2", 135), A00("MOR_OCULUS_SUBSCRIPTION", "mor_oculus_subscription", 136), A00("MOR_OPEN_GRAPH_PRODUCT", "mor_open_graph_product", 137), A00("MOR_OZONE", "mor_ozone", 138), A00("MOR_P2P_TRANSFER", "mor_p2p_transfer", 139), A00("MOR_PAID_ONLINE_EVENT", "mor_paid_online_event", 140), A00("MOR_PAYOUT_ADNET", "mor_payout_adnet", 141), A00("MOR_PAYOUT_AUTOPAY", "mor_payout_autopay", 142), A00("MOR_PAYOUT_CHARITY", "mor_payout_charity", 143), A00("MOR_PAYOUT_CONTENT", "mor_payout_content", 144), A00("MOR_PAYOUT_DCP", "mor_payout_dcp", 145), A00("MOR_PAYOUT_DEV", "mor_payout_dev", 146), A00("MOR_PAYOUT_MISCAP", "mor_payout_miscap", 147), A00("MOR_PAYOUT_OCU", "mor_payout_ocu", 148), A00("MOR_REPAYMENT", "mor_repayment", 149), A00("MOR_SUPER_MEET_AND_GREET", "mor_super_meet_and_greet", MapboxConstants.ANIMATION_DURATION_SHORT), A00("MOR_SUPER_VIRTUAL_GIFT", "mor_super_virtual_gift", 151), A00("MOR_THIRD_PARTY_APP_STORES_IAP", "mor_third_party_app_stores_iap", 152), A00("MOR_VOICES", "mor_voices", 153), A00("MOR_WA_PAID_MESSAGING", "mor_wa_paid_messaging", 154), A00("MOR_WA_PAID_MESSAGING_AUTH", "mor_wa_paid_messaging_auth", 155), A00("MOR_WA_PAID_MESSAGING_PREPAID", "mor_wa_paid_messaging_prepaid", 156), A00("MOR_WHATSAPP_P2P", "mor_whatsapp_p2p", 157), A00("MOR_WHATSAPP_SMB", "mor_whatsapp_smb", 158), A00("MOR_WHATSAPP_SMB_TOPUP", "mor_whatsapp_smb_topup", 159), A00("MOR_WORKPLACE_USAGE", "mor_workplace_usage", 160), A00("MP_PAYMENT_SETTINGS", "mp_payment_settings", 161)}, 0, enumC56835SXyArr, 135, 27);
        System.arraycopy(new EnumC56835SXy[]{A00("MV_PAID_TOKEN", "mv_paid_token", 162), A00("NMOR_ADVERTISER_SUBSCRIPTION", "nmor_advertiser_subscription", 163), A00("NMOR_BLACKBAUD_RWR_DONATION", "nmor_blackbaud_rwr_donation", 164), A00("NMOR_BUSINESS_PLATFORM_COMMERCE", "nmor_business_platform_commerce", 165), A00("NMOR_BUY_ON_FACEBOOK", "nmor_buy_on_facebook", 166), A00("NMOR_C2C_CHECKOUT_EXPERIENCES", "nmor_c2c_checkout_experiences", 167), A00("NMOR_CHECKOUT_EXPERIENCES", "nmor_checkout_experiences", 168), A00("NMOR_COMPONENT_FLOW", "nmor_component_flow", 169), A00("NMOR_DONATION_CIELO", "nmor_donation_cielo", 170), A00("NMOR_DONATION_P4C", "nmor_donation_p4c", 171), A00("NMOR_DONATION_P4P", "nmor_donation_p4p", 172), A00("NMOR_DUMMY", "nmor_dummy", 173), A00("NMOR_EVENT_TICKETING", "nmor_event_ticketing", 174), A00("NMOR_FB_SHOP_ADS", "nmor_shop_ads_fb", 175), A00("NMOR_INSTAGRAM_P2B", "nmor_instagram_p2b", 176), A00("NMOR_INSTANT_EXPERIENCES", "nmor_instant_experiences", 177), A00("NMOR_LIBRA", "nmor_libra", 178), A00("NMOR_MARKETPLACE_SHIPPING", "nmor_marketplace_shipping", 179), A00("NMOR_MARKETPLACE_TICKETING", "nmor_marketplace_ticketing", 180), A00("NMOR_MESSAGING_COMMERCE", "nmor_messaging_commerce", 181), A00("NMOR_MESSENGER_P2P", "nmor_messenger_p2p", 182), A00("NMOR_MESSENGER_PLATFORM", "nmor_messenger_platform", 183), A00("NMOR_MFS", "nmor_mfs", 184), A00("NMOR_MOBILE_TOP_UP", "nmor_mobile_top_up", 185), A00("NMOR_MOVIE_TICKETING", "nmor_movie_ticketing", 186), A00("NMOR_NETWORK_TOKEN_NOTIF", "nmor_network_token_notif", 187), A00("NMOR_NONE", "nmor_none", 188)}, 0, enumC56835SXyArr, 162, 27);
        EnumC56835SXy enumC56835SXyA0069 = A00("NMOR_OFFSITE_SHOPPING", "nmor_offsite_shopping", 189);
        EnumC56835SXy enumC56835SXyA0070 = A00("NMOR_P2P", "nmor_p2p", 190);
        EnumC56835SXy enumC56835SXyA0071 = A00("NMOR_PAGES_COMMERCE", "nmor_pages_commerce", 191);
        A0L = enumC56835SXyA0071;
        EnumC56835SXy enumC56835SXyA0072 = A00("NMOR_PAGES_SOLUTION_DEPRECATED", "nmor_pages_solution", 192);
        EnumC56835SXy enumC56835SXyA0073 = A00("NMOR_PLATFORM_SELF_SERVE", "nmor_platform_self_serve", 193);
        EnumC56835SXy enumC56835SXyA0074 = A00("NMOR_PPGF_DONATION", "nmor_ppgf_donation", 194);
        EnumC56835SXy enumC56835SXyA0075 = A00("NMOR_SERVICES", "nmor_services", 195);
        EnumC56835SXy enumC56835SXyA0076 = A00("NMOR_SHIPPING_LABEL_DEPRECATED", "nmor_shipping_label", 196);
        EnumC56835SXy enumC56835SXyA0077 = A00("NMOR_SYNCHRONOUS_COMPONENT_FLOW", "nmor_synchronous_component_flow", 197);
        EnumC56835SXy enumC56835SXyA0078 = A00("NMOR_TIP_JAR", "nmor_tip_jar", 198);
        EnumC56835SXy enumC56835SXyA0079 = A00("NMOR_UNKNOWN", "nmor_unknown", 199);
        EnumC56835SXy enumC56835SXyA0080 = A00("NMOR_WHATSAPP_P2M", "nmor_whatsapp_p2m", 200);
        EnumC56835SXy enumC56835SXyA0081 = A00("NMOR_WHATSAPP_P2P", "nmor_whatsapp_p2p", 201);
        EnumC56835SXy enumC56835SXyA0082 = A00(PriceTableAnnotation$Companion.OFFER, "offer", 202);
        EnumC56835SXy enumC56835SXyA0083 = A00("OFFSITE_ACCT_LINKING_PAYPAL", "offsite_acct_linking_paypal", 203);
        A0M = enumC56835SXyA0083;
        System.arraycopy(new EnumC56835SXy[]{enumC56835SXyA0069, enumC56835SXyA0070, enumC56835SXyA0071, enumC56835SXyA0072, enumC56835SXyA0073, enumC56835SXyA0074, enumC56835SXyA0075, enumC56835SXyA0076, enumC56835SXyA0077, enumC56835SXyA0078, enumC56835SXyA0079, enumC56835SXyA0080, enumC56835SXyA0081, enumC56835SXyA0082, enumC56835SXyA0083, A00("OFFSITE_ACCT_LINKING_STRIPE", "offsite_acct_linking_stripe", 204), A00("PAYMENT_SETTINGS", "payment_settings", 205), A00("PAYMENTS_API_UNKNOWN_PRODUCT", "payments_api_unknown_product", 206), A00("PAYOUT_CONSUMER", "payout_consumer", 207), A00("PAYOUTHUB_MSC", "payouthub_msc", 208), A00("PAYPAL_LOGIN_OPTIMIZATION", "paypal_login_optimization", 209), A00("REWARDS_CENTER", "rewards_center", 210), A00("SHOPIFY_API", "shopify_api", 211), A00("SIGMA", "sigma", 212), A00("SOFT_DESCRIPTOR_AUTH", "soft_descriptor_auth", 213), A00("TRUST_BINDING", "trust_binding", 214), A00("TRUST_PROFILE", "trust_profile", 215)}, 0, enumC56835SXyArr, 189, 27);
        EnumC56835SXy enumC56835SXyA0084 = A00("TTM_TEST", "ttm_test", 216);
        EnumC56835SXy enumC56835SXyA0085 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 217);
        A0N = enumC56835SXyA0085;
        System.arraycopy(new EnumC56835SXy[]{enumC56835SXyA0084, enumC56835SXyA0085, A00("WHATSAPP_P2M_LITE", "whatsapp_p2m_lite", 218)}, 0, enumC56835SXyArr, 216, 3);
        A00 = enumC56835SXyArr;
    }

    public EnumC56835SXy(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static EnumC56835SXy A00(String str, String str2, int i) {
        return new EnumC56835SXy(str, i, str2);
    }

    public static EnumC56835SXy valueOf(String str) {
        return (EnumC56835SXy) Enum.valueOf(EnumC56835SXy.class, str);
    }

    public static EnumC56835SXy[] values() {
        return (EnumC56835SXy[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
