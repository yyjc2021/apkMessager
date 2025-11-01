package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4SN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SN implements AnonymousClass088 {
    public static final /* synthetic */ C4SN[] A00;
    public static final C4SN A01;
    public static final C4SN A02;
    public final String mValue;

    static {
        C4SN c4snA00 = A00("ASYNC_CONTROLLER_CALLED", "async_controller_called", 0);
        C4SN c4snA002 = A00("BAD_LEAD_FEEDBACK_SUBMIT_SUCCESS", "bad_lead_feedback_submit_success", 1);
        C4SN c4snA003 = A00("BLOKS_CONTROLLER_CALLED", "bloks_controller_called", 2);
        C4SN c4snA004 = A00("DATA_FETCHING_FAILURE", "data_fetching_failure", 3);
        C4SN c4snA005 = A00("DEPRECATED_EVENT", "deprecated_event", 4);
        C4SN c4snA006 = A00("DISSATISFIED_FEEDBACK_REASONS_UPDATE_FAILURE", "dissatisfied_feedback_reasons_update_failure", 5);
        C4SN c4snA007 = A00("DISSATISFIED_FEEDBACK_REASONS_UPDATE_SUCCESS", "dissatisfied_feedback_reasons_update_success", 6);
        C4SN c4snA008 = A00("DXMA_IDENTITY_RETRIEVAL_FAILURE", "dxma_identity_retrieval_failure", 7);
        C4SN c4snA009 = A00("DXMA_IMPRESSION", "dxma_impression", 8);
        C4SN c4snA0010 = A00("DXMA_IMPRESSION_FROM_TEMPLATE_FACTORY", "dxma_impression_from_template_factory", 9);
        C4SN c4snA0011 = A00("DXMA_RETRIEVE_CONVERSATION_DEPTH_FAILURE", "dxma_retrieve_conversation_depth_failure", 10);
        C4SN c4snA0012 = A00("DXMA_SEND_FAILURE", "dxma_send_failure", 11);
        C4SN c4snA0013 = A00("DXMA_SEND_SUCCESS", "dxma_send_success", 12);
        C4SN c4snA0014 = A00("DXMA_SUBMIT_EXPIRED_FEEDBACK_FAILURE", "dxma_submit_expired_feedback_failure", 13);
        C4SN c4snA0015 = A00("DXMA_SUBMIT_EXPIRED_FEEDBACK_SUCCESS", "dxma_submit_expired_feedback_success", 14);
        C4SN c4snA0016 = A00("DXMA_UPDATE_FAILURE", "dxma_update_failure", 15);
        C4SN c4snA0017 = A00("DXMA_UPDATE_SUCCESS", "dxma_update_success", 16);
        C4SN c4snA0018 = A00("FEEDBACK_PAGE_IMPRESSION", "feedback_page_impression", 17);
        C4SN c4snA0019 = A00("FRX_BUTTON_CLICK", "frx_button_click", 18);
        C4SN c4snA0020 = A00("GOOD_LEAD_FEEDBACK_SUBMIT_SUCCESS", "good_lead_feedback_submit_success", 19);
        C4SN c4snA0021 = A00("LEAD_FEEDBACK_SUBMIT_FAILURE", "lead_feedback_submit_failure", 20);
        C4SN c4snA0022 = A00("LEAD_SURVEY_BAD_LEAD_CLICK", "lead_survey_bad_lead_click", 21);
        C4SN c4snA0023 = A00("LEAD_SURVEY_BANNER_DISMISS", "lead_survey_banner_dismiss", 22);
        C4SN c4snA0024 = A00("LEAD_SURVEY_BANNER_IMPRESSION", "lead_survey_banner_impression", 23);
        C4SN c4snA0025 = A00("LEAD_SURVEY_ENT_CREATE_ATTEMPT", "lead_survey_ent_create_attempt", 24);
        C4SN c4snA0026 = A00("LEAD_SURVEY_ENT_CREATE_CANCEL", "lead_survey_ent_create_cancel", 25);
        C4SN c4snA0027 = A00("LEAD_SURVEY_ENT_CREATE_FAILURE", "lead_survey_ent_create_failure", 26);
        C4SN c4snA0028 = A00("LEAD_SURVEY_ENT_CREATE_SUCCESS", "lead_survey_ent_create_success", 27);
        C4SN c4snA0029 = A00("LEAD_SURVEY_GOOD_LEAD_CLICK", "lead_survey_good_lead_click", 28);
        C4SN c4snA0030 = A00("LEAD_SURVEY_SEND_ATTEMPT", "lead_survey_send_attempt", 29);
        C4SN c4snA0031 = A00("LEAD_SURVEY_SEND_CANCEL", "lead_survey_send_cancel", 30);
        C4SN c4snA0032 = A00("LEAD_SURVEY_SEND_FAILURE", "lead_survey_send_failure", 31);
        C4SN c4snA0033 = A00("LEAD_SURVEY_SEND_SUCCESS", "lead_survey_send_success", 32);
        C4SN c4snA0034 = A00("LOG_MSGR_PURCHASE_SENTIMENT_QE_EXPOSURE", "log_msgr_purchase_sentiment_qe_exposure", 33);
        C4SN c4snA0035 = A00("MBS_QP_SEND_FAILURE", "mbs_qp_send_failure", 34);
        C4SN c4snA0036 = A00("PRIVACY_POLICY_CLICK", "privacy_policy_click", 35);
        C4SN c4snA0037 = A00("PURCHASE_FEEDBACK_SUBMIT_FAILURE", "purchase_feedback_submit_failure", 36);
        C4SN c4snA0038 = A00("PURCHASE_FEEDBACK_SUBMIT_SUCCESS", "purchase_feedback_submit_success", 37);
        C4SN c4snA0039 = A00("PURCHASE_PLATFORM_UPDATE_FAILURE", "purchase_platform_update_failure", 38);
        C4SN c4snA0040 = A00("PURCHASE_PLATFORM_UPDATE_SUCCESS", "purchase_platform_update_success", 39);
        C4SN c4snA0041 = A00("PURCHASE_PLATFORM_VERIFICATION_PAGE_BUTTON_CLICK", "purchase_platform_verification_page_button_click", 40);
        C4SN c4snA0042 = A00("PURCHASE_SENTIMENT_RATING_UPDATE_FAILURE", "purchase_sentiment_rating_update_failure", 41);
        C4SN c4snA0043 = A00("PURCHASE_SENTIMENT_RATING_UPDATE_PAGE_BUTTON_CLICK", "purchase_sentiment_rating_update_page_button_click", 42);
        C4SN c4snA0044 = A00("PURCHASE_SENTIMENT_RATING_UPDATE_SUCCESS", "purchase_sentiment_rating_update_success", 43);
        C4SN c4snA0045 = A00("PURCHASE_VERIFICATION_FEEDBACK_SUBMIT_FAILURE", "purchase_verification_feedback_submit_failure", 44);
        C4SN c4snA0046 = A00("PURCHASE_VERIFICATION_FEEDBACK_SUBMIT_SUCCESS", "purchase_verification_feedback_submit_success", 45);
        C4SN c4snA0047 = A00("SATISFIED_FEEDBACK_SUBMIT_FAILURE", "satisfied_feedback_submit_failure", 46);
        C4SN c4snA0048 = A00("SATISFIED_FEEDBACK_SUBMIT_SUCCESS", "satisfied_feedback_submit_success", 47);
        C4SN c4snA0049 = A00("SELLER_SENTIMENT_BANNER_DISMISS", "seller_sentiment_banner_dismiss", 48);
        C4SN c4snA0050 = A00("SELLER_SENTIMENT_BANNER_IMPRESSION", "seller_sentiment_banner_impression", 49);
        C4SN c4snA0051 = A00("SELLER_SENTIMENT_BANNER_NEGATIVE_BUTTON_CLICK", "seller_sentiment_banner_negative_button_click", 50);
        C4SN c4snA0052 = A00("SELLER_SENTIMENT_BANNER_POSITIVE_BUTTON_CLICK", "seller_sentiment_banner_positive_button_click", 51);
        C4SN c4snA0053 = A00("SELLER_SENTIMENT_BANNER_PRIMARY_BUTTON_CLICK", "seller_sentiment_banner_primary_button_click", 52);
        C4SN c4snA0054 = A00("SELLER_SENTIMENT_BANNER_SECONDARY_BUTTON_CLICK", "seller_sentiment_banner_secondary_button_click", 53);
        C4SN c4snA0055 = A00("SELLER_SENTIMENT_CHECK_ADS_CONTEXT_FAILURE", "seller_sentiment_check_ads_context_failure", 54);
        C4SN c4snA0056 = A00("SELLER_SENTIMENT_FEEDBACK_SUBMIT_FAILURE", "seller_sentiment_feedback_submit_failure", 55);
        C4SN c4snA0057 = A00("SELLER_SENTIMENT_FEEDBACK_SUBMIT_SUCCESS", "seller_sentiment_feedback_submit_success", 56);
        C4SN c4snA0058 = A00("SELLER_VERIFICATION_BANNER_DISMISS", "seller_verification_banner_dismiss", 57);
        C4SN c4snA0059 = A00("SELLER_VERIFICATION_BANNER_IMPRESSION", "seller_verification_banner_impression", 58);
        C4SN c4snA0060 = A00("SELLER_VERIFICATION_BANNER_PRIMARY_BUTTON_CLICK", "seller_verification_banner_primary_button_click", 59);
        C4SN c4snA0061 = A00("SELLER_VERIFICATION_BANNER_SECONDARY_BUTTON_CLICK", "seller_verification_banner_secondary_button_click", 60);
        C4SN c4snA0062 = A00("SELLER_VERIFICATION_FEEDBACK_SUBMIT_FAILURE", "seller_verification_feedback_submit_failure", 61);
        C4SN c4snA0063 = A00("SELLER_VERIFICATION_FEEDBACK_SUBMIT_SUCCESS", "seller_verification_feedback_submit_success", 62);
        C4SN c4snA0064 = A00("THANKS_PAGE_IMPRESSION", "thanks_page_impression", 63);
        C4SN c4snA0065 = A00("THANKS_PAGE_WITH_FRX_ENTRYPOINT_IMPRESSION", "thanks_page_with_frx_entrypoint_impression", 64);
        C4SN c4snA0066 = A00("UNSATISFIED_FEEDBACK_SUBMIT_BUTTON_CLICK", "unsatisfied_feedback_submit_button_click", 65);
        C4SN c4snA0067 = A00("UNSATISFIED_FEEDBACK_SUBMIT_FAILURE", "unsatisfied_feedback_submit_failure", 66);
        C4SN c4snA0068 = A00("UNSATISFIED_FEEDBACK_SUBMIT_SUCCESS", "unsatisfied_feedback_submit_success", 67);
        C4SN c4snA0069 = A00("CONVERSATION_FEEDBACK_ASYNC_CONTROLLER_DEEPLINK_HANDLER_TRIGGERED", "conversation_feedback_async_controller_deeplink_handler_triggered", 68);
        A01 = c4snA0069;
        C4SN c4snA0070 = A00("CONVERSATION_FEEDBACK_BLOKS_CONTROLLER_DEEPLINK_HANDLER_TRIGGERED", "conversation_feedback_bloks_controller_deeplink_handler_triggered", 69);
        A02 = c4snA0070;
        C4SN[] c4snArr = new C4SN[70];
        System.arraycopy(new C4SN[]{c4snA00, c4snA002, c4snA003, c4snA004, c4snA005, c4snA006, c4snA007, c4snA008, c4snA009, c4snA0010, c4snA0011, c4snA0012, c4snA0013, c4snA0014, c4snA0015, c4snA0016, c4snA0017, c4snA0018, c4snA0019, c4snA0020, c4snA0021, c4snA0022, c4snA0023, c4snA0024, c4snA0025, c4snA0026, c4snA0027}, 0, c4snArr, 0, 27);
        System.arraycopy(new C4SN[]{c4snA0028, c4snA0029, c4snA0030, c4snA0031, c4snA0032, c4snA0033, c4snA0034, c4snA0035, c4snA0036, c4snA0037, c4snA0038, c4snA0039, c4snA0040, c4snA0041, c4snA0042, c4snA0043, c4snA0044, c4snA0045, c4snA0046, c4snA0047, c4snA0048, c4snA0049, c4snA0050, c4snA0051, c4snA0052, c4snA0053, c4snA0054}, 0, c4snArr, 27, 27);
        System.arraycopy(new C4SN[]{c4snA0055, c4snA0056, c4snA0057, c4snA0058, c4snA0059, c4snA0060, c4snA0061, c4snA0062, c4snA0063, c4snA0064, c4snA0065, c4snA0066, c4snA0067, c4snA0068, c4snA0069, c4snA0070}, 0, c4snArr, 54, 16);
        A00 = c4snArr;
    }

    public C4SN(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static C4SN A00(String str, String str2, int i) {
        return new C4SN(str, i, str2);
    }

    public static C4SN valueOf(String str) {
        return (C4SN) Enum.valueOf(C4SN.class, str);
    }

    public static C4SN[] values() {
        return (C4SN[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
