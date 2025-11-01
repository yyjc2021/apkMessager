package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FOL implements AnonymousClass088 {
    public static final /* synthetic */ FOL[] A00;
    public static final FOL A01;
    public static final FOL A02;
    public final String mValue;

    static {
        FOL folA00 = A00("TEST", "test", 0);
        FOL folA002 = A00("NO_TARGET", "no_target", 1);
        FOL folA003 = A00("SUBMIT", "submit", 2);
        FOL folA004 = A00("CANCEL", "cancel", 3);
        FOL folA005 = A00("DONE", "done", 4);
        FOL folA006 = A00("COPY", "copy", 5);
        FOL folA007 = A00("CONFIRM", "confirm", 6);
        FOL folA008 = A00("DOWNLOAD", "download", 7);
        FOL folA009 = A00("OPEN_LINK", "open_link", 8);
        A01 = folA009;
        FOL folA0010 = A00("OPEN_SCAN_TO_PAY", "open_scan_to_pay", 9);
        A02 = folA0010;
        FOL folA0011 = A00("APPSWITCH_PARTNER_AUTH_API", "appswitch_partner_auth_api", 10);
        FOL folA0012 = A00("APPSWITCH_PARTNER_CREATE_API", "appswitch_partner_create_api", 11);
        FOL folA0013 = A00("APPSWITCH_PARTNER_INQUIRY_API", "appswitch_partner_inquiry_api", 12);
        FOL folA0014 = A00("EXTERNAL_PAYMENT_ACCOUNT_ID_DETECTION", "external_payment_account_id_detection", 13);
        FOL folA0015 = A00("EXTERNAL_PAYMENT_ACCOUNT_PROVIDER_SELECTOR", "external_payment_account_provider_selector", 14);
        FOL folA0016 = A00("EXTERNAL_PAYMENT_ACCOUNT_CREATE", "external_payment_account_create", 15);
        FOL folA0017 = A00("EXTERNAL_PAYMENT_ACCOUNT_UPDATE", "external_payment_account_update", 16);
        FOL folA0018 = A00("EXTERNAL_PAYMENT_ACCOUNT_DELETE", "external_payment_account_delete", 17);
        FOL folA0019 = A00("CREATE_PAYMENT_REQUEST", "create_payment_request", 18);
        FOL folA0020 = A00("SEND_SHIPMENT_TRACKING_XMA", "send_shipment_tracking_xma", 19);
        FOL folA0021 = A00("SEND_ADDRESS_COLLECTION_XMA", "send_address_collection_xma", 20);
        FOL folA0022 = A00("SEND_PRE_TRACKING_XMA", "send_pre_tracking_xma", 21);
        FOL folA0023 = A00("CASH_ON_DELIVERY_CONFIRM", "cash_on_delivery_confirm", 22);
        FOL folA0024 = A00("SLIP_VERIFICATION_ASYNC_JOB", "slip_verification_async_job", 23);
        FOL folA0025 = A00("KGP_APPSWITCH_AUTH_API", "kgp_appswitch_auth_api", 24);
        FOL folA0026 = A00("KGP_APPSWITCH_CREATE_API", "kgp_appswitch_create_api", 25);
        FOL folA0027 = A00("KGP_APPSWITCH_CREATE_FOR_KTB_API", "kgp_appswitch_create_for_ktb_api", 26);
        FOL folA0028 = A00("KGP_APPSWITCH_CREATE_API_V2", "kgp_appswitch_create_api_v2", 27);
        FOL folA0029 = A00("KGP_APPSWITCH_INQUIRY_API", "kgp_appswitch_inquiry_api", 28);
        FOL folA0030 = A00("KGP_APPSWITCH_INQUIRY_API_V2", "kgp_appswitch_inquiry_api_v2", 29);
        FOL folA0031 = A00("MOMO_APPSWITCH_CREATE_API", "momo_appswitch_create_api", 30);
        FOL folA0032 = A00("MOMO_APPSWITCH_INQUIRY_API", "momo_appswitch_inquiry_api", 31);
        FOL folA0033 = A00("TCB_APPSWITCH_AUTH_API", "tcb_appswitch_auth_api", 32);
        FOL folA0034 = A00("TCB_APPSWITCH_CREATE_API", "tcb_appswitch_create_api", 33);
        FOL folA0035 = A00("TCB_APPSWITCH_INQUIRY_API", "tcb_appswitch_inquiry_api", 34);
        FOL folA0036 = A00("POTENTIAL_FRAUD_QR_DETECTION", "potential_fraud_qr_detection", 35);
        FOL folA0037 = A00("LAST_PAYOUT_UPP", "last_payout_upp", 36);
        FOL folA0038 = A00("LAST_PAYOUT_NMOR", "last_payout_nmor", 37);
        FOL folA0039 = A00("SEND_PAYMENT_ID_DETECTION", "send_payment_id_detection", 38);
        FOL folA0040 = A00("SEND_PAYMENT_QR_DETECTION", "send_payment_qr_detection", 39);
        FOL folA0041 = A00("SEND_NON_PAYMENT_QR_DETECTION", "send_non_payment_qr_detection", 40);
        FOL folA0042 = A00("SEND_APP_SWITCH_XMA", "send_app_switch_xma", 41);
        FOL folA0043 = A00("SEND_SCAN_TO_PAY_XMA", "send_scan_to_pay_xma", 42);
        FOL folA0044 = A00("QUERY_PAYMENT_SLIP_VALIDATION_STATUS", "query_payment_slip_validation_status", 43);
        FOL folA0045 = A00("MARK_AS_X", "mark_as_x", 44);
        FOL folA0046 = A00("DETECT_CUSTOMER_MESSAGE", "detect_customer_message", 45);
        FOL folA0047 = A00("DETECT_CUSTOMER_MESSAGE_LEGACY", "detect_customer_message_legacy", 46);
        FOL folA0048 = A00("DETECT_MERCHANT_MESSAGE", "detect_merchant_message", 47);
        FOL folA0049 = A00("DETECT_PAYMENT_ID", "detect_payment_id", 48);
        FOL folA0050 = A00("DETECT_PAYMENT_SLIP", "detect_payment_slip", 49);
        FOL folA0051 = A00("DETECT_TRACKING_NUMBER", "detect_tracking_number", 50);
        FOL folA0052 = A00("INIT_APP_SWITCH", "init_app_switch", 51);
        FOL folA0053 = A00("APP_SWITCH_INQUIRY_API", "app_switch_inquiry_api", 52);
        FOL folA0054 = A00("APP_SWITCH_ENT_CREATION", "app_switch_ent_creation", 53);
        FOL folA0055 = A00("APP_SWITCH_FEATURE_FLOW", "app_switch_feature_flow", 54);
        FOL folA0056 = A00("OPEN_APP_SWITCH_LINK", "open_app_switch_link", 55);
        FOL folA0057 = A00("BLOKS_ASYNC_CONTROLLER", "bloks_async_controller", 56);
        FOL folA0058 = A00("COMMON_EXECUTE_DETECTED_FLOW", "common_execute_detected_flow", 57);
        FOL folA0059 = A00("LOAD_XMA_FACTORY", "load_xma_factory", 58);
        FOL folA0060 = A00("DETECT_EXTERNAL_PAYMENT_APPS_INSTALL", "detect_external_payment_apps_install", 59);
        FOL folA0061 = A00("P2M_USECASE_FACTORY", "p2m_usecase_factory", 60);
        FOL folA0062 = A00("UPLOAD_BANK_SLIP", "upload_bank_slip", 61);
        FOL folA0063 = A00("APP_SWITCH_TRANSFER_AGAIN", "app_switch_transfer_again", 62);
        FOL folA0064 = A00("PAYMENT_ENGINE", "payment_engine", 63);
        FOL folA0065 = A00("PAYMENT_SLIP_DETECTED_AFTER_APP_SWITCH", "payment_slip_detected_after_app_switch", 64);
        FOL folA0066 = A00("BUYER_CLICK_NUX_LEARN_MORE", "buyer_click_nux_learn_more", 65);
        FOL folA0067 = A00("FINANCIAL_INTEGRITY_SCREENING", "financial_integrity_screening", 66);
        FOL folA0068 = A00("MESSENGER_SEND_API", "messenger_send_api", 67);
        FOL folA0069 = A00("BANNER_IMPRESSION", "banner_impression", 68);
        FOL folA0070 = A00("BANNER_CLICK", "banner_click", 69);
        FOL folA0071 = A00("CIB_FRAUD_DETECTION", "cib_fraud_detection", 70);
        FOL[] folArr = new FOL[71];
        System.arraycopy(new FOL[]{folA00, folA002, folA003, folA004, folA005, folA006, folA007, folA008, folA009, folA0010, folA0011, folA0012, folA0013, folA0014, folA0015, folA0016, folA0017, folA0018, folA0019, folA0020, folA0021, folA0022, folA0023, folA0024, folA0025, folA0026, folA0027}, 0, folArr, 0, 27);
        System.arraycopy(new FOL[]{folA0028, folA0029, folA0030, folA0031, folA0032, folA0033, folA0034, folA0035, folA0036, folA0037, folA0038, folA0039, folA0040, folA0041, folA0042, folA0043, folA0044, folA0045, folA0046, folA0047, folA0048, folA0049, folA0050, folA0051, folA0052, folA0053, folA0054}, 0, folArr, 27, 27);
        System.arraycopy(new FOL[]{folA0055, folA0056, folA0057, folA0058, folA0059, folA0060, folA0061, folA0062, folA0063, folA0064, folA0065, folA0066, folA0067, folA0068, folA0069, folA0070, folA0071}, 0, folArr, 54, 17);
        A00 = folArr;
    }

    public FOL(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static FOL A00(String str, String str2, int i) {
        return new FOL(str, i, str2);
    }

    public static FOL valueOf(String str) {
        return (FOL) Enum.valueOf(FOL.class, str);
    }

    public static FOL[] values() {
        return (FOL[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
