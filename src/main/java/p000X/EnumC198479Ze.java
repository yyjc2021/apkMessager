package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC198479Ze implements AnonymousClass088 {
    public static final /* synthetic */ EnumC198479Ze[] A00;
    public static final EnumC198479Ze A01;
    public static final EnumC198479Ze A02;
    public static final EnumC198479Ze A03;
    public static final EnumC198479Ze A04;
    public static final EnumC198479Ze A05;
    public static final EnumC198479Ze A06;
    public static final EnumC198479Ze A07;
    public static final EnumC198479Ze A08;
    public final String mValue;

    static {
        EnumC198479Ze enumC198479ZeA00 = A00("FOLLOWER_MESSAGE_REQUEST_INTERSTITITAL", "follower_message_request_interstitial", 0);
        A01 = enumC198479ZeA00;
        EnumC198479Ze enumC198479ZeA002 = A00("FOLLOWER_UPDATE_PAGE_SETTINGS", "follower_update_page_settings", 1);
        A02 = enumC198479ZeA002;
        EnumC198479Ze enumC198479ZeA003 = A00("PAGE_INBOX_INTERSTITIAL", "page_inbox_interstitial", 2);
        EnumC198479Ze enumC198479ZeA004 = A00("PAGE_SEND_MSG_REQUEST_INTERSTITIAL", "page_send_msg_request_interstitial", 3);
        A05 = enumC198479ZeA004;
        EnumC198479Ze enumC198479ZeA005 = A00("FBM_OMNIPICKER_IMPRESSION", "fbm_omnipicker_impression", 4);
        EnumC198479Ze enumC198479ZeA006 = A00("THREAD_VIEW_IMPRESSION_POST_ACCEPT", "thread_view_impression_post_accept", 5);
        A06 = enumC198479ZeA006;
        EnumC198479Ze enumC198479ZeA007 = A00("THREAD_VIEW_IMPRESSION_PRE_ACCEPT", "thread_view_impression_pre_accept", 6);
        A07 = enumC198479ZeA007;
        EnumC198479Ze enumC198479ZeA008 = A00("OMNIPICKER_BUTTON_IMPRESSION", "omnipicker_button_impression", 7);
        A03 = enumC198479ZeA008;
        EnumC198479Ze enumC198479ZeA009 = A00("OMNIPICKER_BUTTON_TAPPED", "omnipicker_button_tapped", 8);
        A04 = enumC198479ZeA009;
        EnumC198479Ze enumC198479ZeA0010 = A00("VIEW_PROFILE_TAPPED", "view_profile_tapped", 9);
        A08 = enumC198479ZeA0010;
        EnumC198479Ze enumC198479ZeA0011 = A00("VIEW_PROFILE_TAP_INTENT", "view_profile_tap_intent", 10);
        EnumC198479Ze enumC198479ZeA0012 = A00("SWITCH_PROFILE_SKIPPED", "switch_profile_skipped", 11);
        EnumC198479Ze enumC198479ZeA0013 = A00("RECIPIENT_TURNED_OFF_MESSAGE_REQUESTS", "recipient_turned_off_message_requests", 12);
        EnumC198479Ze enumC198479ZeA0014 = A00("FOLLOWER_SEARCH_QUERY", "follower_search_query", 13);
        EnumC198479Ze enumC198479ZeA0015 = A00("FOLLOWER_CONTACT_SYNC", "follower_contact_sync", 14);
        EnumC198479Ze enumC198479ZeA0016 = A00("FOLLOWER_PARTIAL_CONTACT_ROW_SYNC", "follower_partial_contact_row_sync", 15);
        EnumC198479Ze enumC198479ZeA0017 = A00("CREATOR_MESSAGING_THREAD_CREATED", "creator_messaging_thread_created", 16);
        EnumC198479Ze enumC198479ZeA0018 = A00("NON_CREATOR_MESSAGING_THREAD_CREATED", "non_creator_messaging_thread_created", 17);
        EnumC198479Ze enumC198479ZeA0019 = A00("THREAD_ROUTED_TO_RECIPIENT_FOLDER", "thread_routed_to_recipient_folder", 18);
        EnumC198479Ze enumC198479ZeA0020 = A00("PROFILE_CLASSIFIED_WITH_HEURISTIC", "profile_classified_with_heuristic", 19);
        EnumC198479Ze enumC198479ZeA0021 = A00("SELF_CLASSIFICATION_NOTIF_JEWEL_ASYNC", "self_classification_notif_jewel_async", 20);
        EnumC198479Ze enumC198479ZeA0022 = A00("SELF_CLASSIFICATION_NOTIF_JEWEL_DISPATCHED", "self_classification_notif_jewel_dispatched", 21);
        EnumC198479Ze enumC198479ZeA0023 = A00("SELF_CLASSIFICATION_NOTIF_JEWEL_SENT", "self_classification_notif_jewel_sent", 22);
        EnumC198479Ze enumC198479ZeA0024 = A00("SAFETY_INTERVENTION_HAS_ANY_EXISTING_THREAD", "safety_intervention_has_any_existing_thread", 23);
        EnumC198479Ze enumC198479ZeA0025 = A00("SAFETY_INTERVENTION_HAS_NON_CM_EXISTING_THREAD", "safety_intervention_has_non_cm_existing_thread", 24);
        EnumC198479Ze enumC198479ZeA0026 = A00("DENY_IF_MESSAGE_REQUEST_HAS_MEDIA", "deny_if_message_request_has_media", 25);
        EnumC198479Ze enumC198479ZeA0027 = A00("SEND_MESSAGE_REQUEST_OBSERVER", "send_message_request_observer", 26);
        EnumC198479Ze[] enumC198479ZeArr = new EnumC198479Ze[45];
        System.arraycopy(new EnumC198479Ze[]{A00("SEND_MESSAGE_ADD_THREAD_ATTRIBUTION_OBSERVER", "send_message_add_thread_attribution_observer", 27), A00("RECIPIENT_AGE_POLICY_EVALUATED", "recipient_age_policy_evaluated", 28), A00("RECIPIENT_DID_PASS_HOLDOUT", "recipient_did_pass_holdout", 29), A00("RECIPIENT_ELIGIBILITY_TO_RECEIVE_FIRST_MESSAGES_POLICY_FAILED", "recipient_eligibility_to_receive_first_messages_policy_failed", 30), A00("RECIPIENT_ELIGIBILITY_FOR_CREATOR_MESSAGING_POLICY_FAILED", "recipient_eligibility_for_creator_messaging_policy_failed", 31), A00("RECIPIENT_ELIGIBILITY_FOR_SEARCH_POLICY_FAILED", "recipient_eligibility_for_search_policy_failed", 32), A00("RECIPIENT_HOLDOUT", "recipient_holdout", 33), A00("RECIPIENT_PAGE_YOU_FOLLOW_SETTING_PERMISSION_POLICY_FAILED", "recipient_page_you_follow_setting_eligibility_policy_failed", 34), A00("EMTC_THREAD_CREATION_TRIGGER", "emtc_thread_creation_trigger", 35), A00("PAGE_TO_USER_THREAD_CLASSIFICATION", "page_to_user_thread_classification", 36), A00("GATING_MANAGER_ELIGIBILITY_CHECK", "gating_manager_eligibility_check", 37), A00("ADD_OUTBOUND_LABEL_TO_THREAD", "add_outbound_label_to_thread", 38), A00("PAGE_TO_PAGE_ADD_OUTBOUND_LABEL_TO_THREAD", "page_to_page_add_outbound_label_to_thread", 39), A00("REACHABILITY_STATUS_FROM_GQL", "reachability_status_from_gql", 40), A00("POPULATE_THREAD_INITIATOR_ID", "populate_thread_initiator_id", 41), A00("CREATOR_PIE_FILTER", "creator_pie_filter", 42), A00("ALLOW_IF_PAGE_ELIGIBLE_FOR_MESSAGE_INITIATION_RULE", "allow_if_page_eligible_for_message_initiation_rule", 43), A00("AP_PLUS_SELF_CLASSIFICATION_EVENT", "ap_plus_self_classification_event", 44)}, C18O.A1X(new EnumC198479Ze[]{enumC198479ZeA00, enumC198479ZeA002, enumC198479ZeA003, enumC198479ZeA004, enumC198479ZeA005, enumC198479ZeA006, enumC198479ZeA007, enumC198479ZeA008, enumC198479ZeA009, enumC198479ZeA0010, enumC198479ZeA0011, enumC198479ZeA0012, enumC198479ZeA0013, enumC198479ZeA0014, enumC198479ZeA0015, enumC198479ZeA0016, enumC198479ZeA0017, enumC198479ZeA0018, enumC198479ZeA0019, enumC198479ZeA0020, enumC198479ZeA0021, enumC198479ZeA0022, enumC198479ZeA0023, enumC198479ZeA0024, enumC198479ZeA0025, enumC198479ZeA0026, enumC198479ZeA0027}, enumC198479ZeArr) ? 1 : 0, enumC198479ZeArr, 27, 18);
        A00 = enumC198479ZeArr;
    }

    public EnumC198479Ze(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static EnumC198479Ze A00(String str, String str2, int i) {
        return new EnumC198479Ze(str, i, str2);
    }

    public static EnumC198479Ze valueOf(String str) {
        return (EnumC198479Ze) Enum.valueOf(EnumC198479Ze.class, str);
    }

    public static EnumC198479Ze[] values() {
        return (EnumC198479Ze[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
