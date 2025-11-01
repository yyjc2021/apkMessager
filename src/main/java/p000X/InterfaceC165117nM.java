package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.7nM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC165117nM {
    public static final C101184nw[] A00;
    public static final C101194nx[] A01;

    static {
        C101184nw[] c101184nwArr = new C101184nw[60];
        System.arraycopy(new C101184nw[]{new C101184nw("_id", "INTEGER", null, null, null, null, null, null, null, null, false, true, true, false, false), A00("user_key", "TEXT"), A00("first_name", "TEXT"), A00("last_name", "TEXT"), A00("username", "TEXT"), A00("name", "TEXT"), A00("is_messenger_user", "INTEGER"), A00("profile_pic_square", "TEXT"), A00("profile_type", "TEXT"), A00("allow_admin_create_appointment", "INTEGER"), A00("is_commerce", "INTEGER"), A00("commerce_page_type", "TEXT"), A00("is_partial", "INTEGER"), A00("user_rank", "REAL"), A00("is_blocked_by_viewer", "INTEGER"), A00("is_message_blocked_by_viewer", "INTEGER"), A00("can_viewer_message", "INTEGER"), A00("commerce_page_settings", "TEXT"), A00("is_friend", "INTEGER"), A00("last_fetch_time", "INTEGER"), A00("montage_thread_fbid", "TEXT"), A00("can_see_viewer_montage_thread", "INTEGER"), A00("is_broadcast_recipient_holdout", "INTEGER"), A00("is_messenger_bot", "INTEGER"), A00("is_vc_endpoint", "INTEGER"), A00("is_messenger_promotion_blocked_by_viewer", "INTEGER"), A00("user_custom_tags", "TEXT")}, 0, c101184nwArr, 0, 27);
        System.arraycopy(new C101184nw[]{A00("is_receiving_subscription_messages", "INTEGER"), A00("is_messenger_platform_bot", "INTEGER"), A00("user_call_to_actions", "TEXT"), A00("structured_menu_call_to_actions", "TEXT"), A00("current_country_code", "TEXT"), A00("home_country_code", "TEXT"), A00("extension_resume_url", "TEXT"), A00("extension_resume_text", "TEXT"), A00("extension_payment_policy", "TEXT"), A00("structured_menu_badge_count", "INTEGER"), A00("does_accept_user_feedback", "INTEGER"), A00("extension_properties", "TEXT"), A00("viewer_connection_status", "TEXT"), A00("is_memorialized", "INTEGER"), A00("nested_menu_call_to_actions", "TEXT"), A00("maximum_messenger_version", "TEXT"), A00("managing_ps", "TEXT"), A00("is_aloha_proxy_confirmed", "INTEGER"), A00("aloha_proxy_user_owners", "TEXT"), A00("instant_game_channel", "TEXT"), A00("is_messenger_welcome_page_cta_enabled", "INTEGER"), new C101184nw("is_message_ignored_by_viewer", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, null, null, null, null, null, null, null, true, false, false, false, false), A00("aloha_proxy_users_owned", "TEXT"), new C101184nw("is_viewer_subscribed_to_message_updates", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, null, null, null, null, null, null, null, true, false, false, false, false), new C101184nw("is_conversation_ice_breaker_enabled", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, null, null, null, null, null, null, null, true, false, false, false, false), A00("is_work_user", "INTEGER"), A00("is_viewer_coworker", "INTEGER")}, 0, c101184nwArr, 27, 27);
        System.arraycopy(new C101184nw[]{A00("favorite_color", "TEXT"), A00("work_info", "TEXT"), new C101184nw("is_viewer_managing_parent", "INTEGER", ConstantsKt.CAMERA_ID_FRONT, null, null, null, null, null, null, null, true, false, false, false, false), A00("is_page_callable", "INTEGER"), A00("inbox_profile_pic_uri", "TEXT"), A00("inbox_profile_pic_file_path", "TEXT")}, 0, c101184nwArr, 54, 6);
        A00 = c101184nwArr;
        A01 = new C101194nx[]{new C101194nx(new String[]{"user_key"}, new String[]{""}, true)};
    }

    static C101184nw A00(String str, String str2) {
        return new C101184nw(str, str2, null, null, null, null, null, null, null, null, true, false, false, false, false);
    }
}
