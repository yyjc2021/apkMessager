package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CO6 implements AnonymousClass088 {
    public static final /* synthetic */ CO6[] A00;
    public static final CO6 A01;
    public static final CO6 A02;
    public static final CO6 A03;
    public static final CO6 A04;
    public static final CO6 A05;
    public static final CO6 A06;
    public static final CO6 A07;
    public static final CO6 A08;
    public static final CO6 A09;
    public static final CO6 A0A;
    public static final CO6 A0B;
    public static final CO6 A0C;
    public static final CO6 A0D;
    public static final CO6 A0E;
    public static final CO6 A0F;
    public static final CO6 A0G;
    public static final CO6 A0H;
    public static final CO6 A0I;
    public static final CO6 A0J;
    public static final CO6 A0K;
    public static final CO6 A0L;
    public static final CO6 A0M;
    public static final CO6 A0N;
    public static final CO6 A0O;
    public static final CO6 A0P;
    public static final CO6 A0Q;
    public static final CO6 A0R;
    public final String mValue;

    static {
        CO6[] co6Arr = new CO6[130];
        CO6 co6A00 = A00("CLICK", "click", 0);
        A01 = co6A00;
        CO6 co6A002 = A00("IMPRESSION", "impression", 1);
        A0P = co6A002;
        CO6 co6A003 = A00("DISMISS", "dismiss", 2);
        A0O = co6A003;
        CO6 co6A004 = A00("PERMISSION_ACCEPTED", "permission_accepted", 3);
        A0Q = co6A004;
        CO6 co6A005 = A00("PERMISSION_DECLINED", "permission_declined", 4);
        A0R = co6A005;
        CO6 co6A006 = A00("COPLAY_MATCH_CREATED", "coplay_match_created", 5);
        CO6 co6A007 = A00("COPLAY_MATCH_STARTED", "coplay_match_started", 6);
        CO6 co6A008 = A00("COPLAY_MATCH_ABANDONED", "coplay_match_abandoned", 7);
        CO6 co6A009 = A00("COPLAY_MATCH_CONCLUDED", "coplay_match_concluded", 8);
        CO6 co6A0010 = A00("COPLAY_MATCH_JOINED", "coplay_match_joined", 9);
        CO6 co6A0011 = A00("COPLAY_MATCH_LEFT", "coplay_match_left", 10);
        CO6 co6A0012 = A00("COPLAY_MATCH_LEFT_WITHOUT_JOIN", "coplay_match_left_without_join", 11);
        CO6 co6A0013 = A00("COPLAY_GRAPH_START_MATCH_POST_RECEIVED", "coplay_graph_start_match_post_received", 12);
        CO6 co6A0014 = A00("COPLAY_GRAPH_END_MATCH_POST_RECEIVED", "coplay_graph_end_match_post_received", 13);
        CO6 co6A0015 = A00("COPLAY_BLOCKED_MESSAGING", "coplay_blocked_messaging", 14);
        CO6 co6A0016 = A00("COPLAY_NULL_CONTEXT_TOKEN", "coplay_null_context_token", 15);
        CO6 co6A0017 = A00("COPLAY_CUSTOM_UPDATE_START", "coplay_custom_update_start", 16);
        CO6 co6A0018 = A00("COPLAY_STATE_SYNC_OPEN_JOIN_GAME_DIALOG", "coplay_state_sync_open_join_game_dialog", 17);
        CO6 co6A0019 = A00("COPLAY_LOAD_GAME_ATTEMPTED", "coplay_load_game_attempted", 18);
        A0H = co6A0019;
        CO6 co6A0020 = A00("COPLAY_NT_WINBACK_DIALOG_SUCCESS", "coplay_nt_winback_dialog_success", 19);
        A0N = co6A0020;
        CO6 co6A0021 = A00("COPLAY_MATCH_CREATION_FAILED", "coplay_match_creation_failed", 20);
        CO6 co6A0022 = A00("COPLAY_RESOLVE_STATE_FAILED", "coplay_resolve_state_failed", 21);
        CO6 co6A0023 = A00("COPLAY_GRAPH_START_MATCH_POST_EXCEPTION", "coplay_graph_start_match_post_exception", 22);
        CO6 co6A0024 = A00("COPLAY_GRAPH_END_MATCH_POST_EXCEPTION", "coplay_graph_end_match_post_exception", 23);
        CO6 co6A0025 = A00("COPLAY_ERROR_FETCH_SUPPORTED_APPS_SERVER_FAIL", "coplay_error_fetch_supported_apps_server_fail", 24);
        CO6 co6A0026 = A00("COPLAY_ERROR_APP_LIST_ITEM_RENDER_FAIL", "coplay_error_app_list_item_render_fail", 25);
        A06 = co6A0026;
        CO6 co6A0027 = A00("COPLAY_ERROR_FETCH_SUPPORTED_APPS_FAIL", "coplay_error_fetch_supported_apps_fail", 26);
        System.arraycopy(new CO6[]{co6A00, co6A002, co6A003, co6A004, co6A005, co6A006, co6A007, co6A008, co6A009, co6A0010, co6A0011, co6A0012, co6A0013, co6A0014, co6A0015, co6A0016, co6A0017, co6A0018, co6A0019, co6A0020, co6A0021, co6A0022, co6A0023, co6A0024, co6A0025, co6A0026, co6A0027}, 0, co6Arr, 0, 27);
        A08 = co6A0027;
        CO6 co6A0028 = A00("COPLAY_ERROR_JOIN_GAME_DIALOG_ACCEPT_FAIL", "coplay_error_join_game_dialog_accept_fail", 27);
        CO6 co6A0029 = A00("COPLAY_ERROR_START_GAME_FAILED_INVALID_APP_ID", "coplay_error_start_game_failed_invalid_app_id", 28);
        A0D = co6A0029;
        CO6 co6A0030 = A00("COPLAY_ERROR_PARSE_MATCH_ID_FAIL", "coplay_error_parse_match_id_fail", 29);
        CO6 co6A0031 = A00("COPLAY_ERROR_PARSE_GAME_ID_FAIL", "coplay_error_parse_game_id_fail", 30);
        CO6 co6A0032 = A00("COPLAY_ERROR_CREATE_MATCH_MUTATION_FAIL", "coplay_error_create_match_mutation_fail", 31);
        A07 = co6A0032;
        CO6 co6A0033 = A00("COPLAY_ERROR_TOS_MUTATION_FAIL", "coplay_error_tos_mutation_fail", 32);
        A0F = co6A0033;
        CO6 co6A0034 = A00("COPLAY_ERROR_GAME_CRASH", "coplay_error_game_crash", 33);
        A0A = co6A0034;
        CO6 co6A0035 = A00("COPLAY_ERROR_ARMADILLO_OPT_OUT_RESPONSE", "coplay_error_armadillo_opt_out_response", 34);
        CO6 co6A0036 = A00("COPLAY_ERROR_FETCH_MATCH_FAILED", "coplay_error_fetch_match_info_failed", 35);
        CO6 co6A0037 = A00("COPLAY_ERROR_FETCH_MATCH_GAME_FAILED", "coplay_error_fetch_match_game_failed", 36);
        CO6 co6A0038 = A00("COPLAY_ERROR_UPDATE_CUSTOM_UPDATE_CONSENT_FAILED", "coplay_error_update_custom_update__failed", 37);
        CO6 co6A0039 = A00("COPLAY_ERROR_TOS_DISPLAY_FAILED", "coplay_error_tos_display_failed", 38);
        A0E = co6A0039;
        CO6 co6A0040 = A00("COPLAY_ERROR_NT_WINBACK_DIALOG_FAILED", "coplay_error_nt_winback_dialog_failed", 39);
        A0B = co6A0040;
        CO6 co6A0041 = A00("COPLAY_MEMORY_JAVA_HEAP_LIMIT", "coplay_memory_java_heap_limit", 40);
        A0I = co6A0041;
        CO6 co6A0042 = A00("COPLAY_MEMORY_SYSTEM_CRITICALLY_LOW_FG", "coplay_memory_system_critically_low_fg", 41);
        A0J = co6A0042;
        CO6 co6A0043 = A00("COPLAY_MEMORY_SYSTEM_LOW_FG", "coplay_memory_system_low_fg", 42);
        A0L = co6A0043;
        CO6 co6A0044 = A00("COPLAY_MEMORY_SYSTEM_LOW_BG", "coplay_memory_system_low_bg", 43);
        A0K = co6A0044;
        CO6 co6A0045 = A00("COPLAY_ERROR_WEB_COMPONENT", "coplay_error_web_component", 44);
        CO6 co6A0046 = A00("COPLAY_ERROR_PLAYER_WEBVIEW_SERVICE_START_FAIL", "coplay_error_player_webview_service_start_fail", 45);
        A0C = co6A0046;
        CO6 co6A0047 = A00("COPLAY_MATCH_CREATION_FAILED_FETCH_CALL", "coplay_match_creation_failed_fetch_call", 46);
        CO6 co6A0048 = A00("COPLAY_ERROR_FORCE_END_COPLAY_FAIL_INVALID_MATCH_ID", "coplay_error_force_end_coplay_fail_invalid_match_id", 47);
        A09 = co6A0048;
        CO6 co6A0049 = A00("COPLAY_ERROR_FORCE_END_COPLAY_FAIL", "coplay_error_force_end_coplay_fail", 48);
        CO6 co6A0050 = A00("COPLAY_GAME_RESTART_BY_WEBVIEW", "coplay_game_restart_by_webview", 49);
        A0G = co6A0050;
        CO6 co6A0051 = A00("COPLAY_AR_EFFECTS_ERROR", "coplay_ar_effects_error", 50);
        A02 = co6A0051;
        System.arraycopy(new CO6[]{co6A0028, co6A0029, co6A0030, co6A0031, co6A0032, co6A0033, co6A0034, co6A0035, co6A0036, co6A0037, co6A0038, co6A0039, co6A0040, co6A0041, co6A0042, co6A0043, co6A0044, co6A0045, co6A0046, co6A0047, co6A0048, co6A0049, co6A0050, co6A0051, A00("COPLAY_ERROR_MATCH_STATE_NULL", "coplay_error_match_state_null", 51), A00("COPLAY_ERROR_MODEL_NULL", "coplay_error_model_null", 52), A00("COPLAY_ERROR_MATCH_ID_INCONSISTENT", "coplay_error_match_id_inconsistent", 53)}, 0, co6Arr, 27, 27);
        System.arraycopy(new CO6[]{A00("COPLAY_ERROR_GAME_ID_INCONSISTENT", "coplay_error_game_id_inconsistent", 54), A00("COPLAY_ERROR_MATCH_NOT_FOUND", "coplay_error_match_not_found", 55), A00("COPLAY_CORRECT_TOS_STATUS", "coplay_correct_tos_status", 56), A00("COPLAY_ENTRY_POINT_BUTTON_CLICK", "coplay_entry_point_button_click", 57), A00("COPLAY_SELECT_GAME_DIALOG_DISMISS", "coplay_select_game_dialog_dismiss", 58), A00("COPLAY_SELECT_GAME_DIALOG_GAME_CLICK", "coplay_select_game_dialog_game_click", 59), A00("COPLAY_SELECT_GAME_DIALOG_IMPRESSION", "coplay_select_game_dialog_impression", 60), A00("COPLAY_SELECT_GAME_DIALOG_GAME_IMPRESSION", "coplay_select_game_dialog_game_impression", 61), A00("COPLAY_START_GAME_DIALOG_ACCEPT", "coplay_start_game_dialog_accept", 62), A00("COPLAY_START_GAME_DIALOG_DISMISS", "coplay_start_game_dialog_dismiss", 63), A00("COPLAY_START_GAME_DIALOG_IMPRESSION", "coplay_start_game_dialog_impression", 64), A00("COPLAY_START_GAME_DIALOG_WHO_CANT_PLAY_IMPRESSION", "coplay_start_game_dialog_who_cant_play_impression", 65), A00("COPLAY_START_GAME_DIALOG_INVITE_BUTTON_IMPRESSION", "coplay_start_game_dialog_invite_button_impression", 66), A00("COPLAY_START_GAME_DIALOG_INVITE_BUTTON_CLICK", "coplay_start_game_dialog_invite_button_click", 67), A00("COPLAY_INVITE_OTHERS_DIALOG_IMPRESSION", "coplay_invite_others_dialog_impression", 68), A00("COPLAY_INVITE_OTHERS_DIALOG_LINK_COPY_CLICK", "coplay_invite_others_dialog_link_copy_click", 69), A00("COPLAY_INVITE_OTHERS_DIALOG_BACK", "coplay_invite_others_dialog_back", 70), A00("COPLAY_WHO_CANT_PLAY_DIALOG_BACK", "coplay_who_cant_play_dialog_back", 71), A00("COPLAY_WHO_CANT_PLAY_DIALOG_CLOSE", "coplay_who_cant_play_dialog_close", 72), A00("COPLAY_WHO_CANT_PLAY_DIALOG_IMPRESSION", "coplay_who_cant_play_dialog_impression", 73), A00("COPLAY_WHO_CANT_PLAY_DIALOG_CLICK", "coplay_who_cant_play_dialog_click", 74), A00("COPLAY_JOIN_GAME_DIALOG_ACCEPT", "coplay_join_game_dialog_accept", 75), A00("COPLAY_JOIN_GAME_DIALOG_DISMISS", "coplay_join_game_dialog_dismiss", 76), A00("COPLAY_JOIN_GAME_DIALOG_IMPRESSION", "coplay_join_game_dialog_impression", 77), A00("COPLAY_NON_JOINER_VIEW_IMPRESSION", "coplay_non_joiner_view_impression", 78), A00("COPLAY_NON_JOINER_JOIN_CLICK", "coplay_non_joiner_join_click", 79), A00("COPLAY_NON_JOINER_DISMISS_CLICK", "coplay_non_joiner_dismiss_click", 80)}, 0, co6Arr, 54, 27);
        CO6 co6A0052 = A00("COPLAY_NON_JOINER_DISMISS_NOTIFICATION", "coplay_non_joiner_dismiss_notification", 81);
        A0M = co6A0052;
        System.arraycopy(new CO6[]{co6A0052, A00("COPLAY_NON_JOINER_LOGIN_BUTTON_CLICK", "coplay_non_joiner_login_button_click", 82), A00("COPLAY_NON_JOINER_FORCE_END_BUTTON_CLICK", "coplay_non_joiner_force_end_button_click", 83), A00("COPLAY_FORCE_END_DIALOG_ACCEPT", "coplay_force_end_dialog_accept", 84), A00("COPLAY_FORCE_END_DIALOG_DISMISS", "coplay_force_end_dialog_dismiss", 85), A00("COPLAY_CALL_CONTROL_OPEN_JOIN_GAME_DIALOG", "coplay_call_control_open_join_game_dialog", 86), A00("COPLAY_GAME_PLAYER_IMPRESSION", "coplay_game_player_impression", 87), A00("COPLAY_EXIT_BUTTON_CLICK", "coplay_exit_button_click", 88), A00("COPLAY_EXIT_BUTTON_END_GAME_DIALOG_ACCEPT", "coplay_exit_button_end_game_dialog_accept", 89), A00("COPLAY_EXIT_BUTTON_END_GAME_DIALOG_DISMISS", "coplay_exit_button_end_game_dialog_dismiss", 90), A00("COPLAY_EXIT_BUTTON_END_GAME_DIALOG_IMPRESSION", "coplay_exit_button_end_game_dialog_impression", 91), A00("COPLAY_EXIT_BUTTON_LEAVE_GAME_DIALOG_ACCEPT", "coplay_exit_button_leave_game_dialog_accept", 92), A00("COPLAY_EXIT_BUTTON_LEAVE_GAME_DIALOG_DISMISS", "coplay_exit_button_leave_game_dialog_dismiss", 93), A00("COPLAY_EXIT_BUTTON_LEAVE_GAME_DIALOG_IMPRESSION", "coplay_exit_button_leave_game_dialog_impression", 94), A00("COPLAY_CALL_CONTROL_END_GAME_CLICK", "coplay_call_control_end_game_click", 95), A00("COPLAY_CALL_CONTROL_END_GAME_DIALOG_ACCEPT", "coplay_call_control_end_game_dialog_accept", 96), A00("COPLAY_CALL_CONTROL_END_GAME_DIALOG_DISMISS", "coplay_call_control_end_game_dialog_dismiss", 97), A00("COPLAY_CALL_CONTROL_END_GAME_DIALOG_IMPRESSION", "coplay_call_control_end_game_dialog_impression", 98), A00("COPLAY_CALL_CONTROL_LEAVE_GAME_CLICK", "coplay_call_control_leave_game_click", 99), A00("COPLAY_CALL_CONTROL_LEAVE_GAME_DIALOG_ACCEPT", "coplay_call_control_leave_game_dialog_accept", 100), A00("COPLAY_CALL_CONTROL_LEAVE_GAME_DIALOG_DISMISS", "coplay_call_control_leave_game_dialog_dismiss", 101), A00("COPLAY_CALL_CONTROL_LEAVE_GAME_DIALOG_IMPRESSION", "coplay_call_control_leave_game_dialog_impression", 102), A00("COPLAY_NOTIFICATION_PLAYER_JOINED", "coplay_notification_player_joined", 103), A00("COPLAY_NOTIFICATION_PLAYER_LEFT", "coplay_notification_player_left", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), A00("COPLAY_NOTIFICATION_GAME_STARTED", "coplay_notification_game_started", 105), A00("COPLAY_NOTIFICATION_GAME_ENDED", "coplay_notification_game_ended", 106), A00("COPLAY_NOTIFICATION_UNSUPPORTED_APP_VERSION", "coplay_notification_unsupported_app_version", 107)}, 0, co6Arr, 81, 27);
        CO6 co6A0053 = A00("COPLAY_NOTIFICATION_UNSUPPORTED_DEVICE", "coplay_notification_unsupported_device", MinidumpReader.MODULE_FULL_SIZE);
        CO6 co6A0054 = A00("COPLAY_INELIGIBLE_PLAYER_DIALOG_IMPRESSION", "coplay_ineligible_player_dialog_impression", 109);
        CO6 co6A0055 = A00("COPLAY_INELIGIBLE_PLAYER_DIALOG_DISMISS", "coplay_ineligible_player_dialog_dismiss", 110);
        CO6 co6A0056 = A00("COPLAY_USER_TOS_ACCEPTED", "coplay_user_tos_accepted", 111);
        CO6 co6A0057 = A00("COPLAY_USER_START_GAME_TOS_ACCEPTED", "coplay_user_start_game_tos_accepted", 112);
        CO6 co6A0058 = A00("COPLAY_USER_JOIN_GAME_TOS_ACCEPTED", "coplay_user_join_game_tos_accepted", 113);
        CO6 co6A0059 = A00("COPLAY_USER_NON_JOINER_TOS_ACCEPTED", "coplay_user_non_joiner_tos_accepted", 114);
        CO6 co6A0060 = A00("COPLAY_USER_TOS_DECLINED", "coplay_user_tos_declined", 115);
        CO6 co6A0061 = A00("COPLAY_USER_JOIN_GAME_TOS_DECLINED", "coplay_user_join_game_tos_declined", 116);
        CO6 co6A0062 = A00("COPLAY_USER_START_GAME_TOS_DECLINED", "coplay_user_start_game_tos_declined", 117);
        CO6 co6A0063 = A00("COPLAY_USER_TOS_IMPRESSION", "coplay_user_tos_impression", 118);
        CO6 co6A0064 = A00("COPLAY_JOIN_DIALOG_TOS_IMPRESSION", "coplay_join_dialog_tos_impression", 119);
        CO6 co6A0065 = A00("COPLAY_START_GAME_DIALOG_TOS_IMPRESSION", "coplay_start_game_dialog_tos_impression", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        CO6 co6A0066 = A00("COPLAY_NON_JOINER_DIALOG_TOS_IMPRESSION", "coplay_non_joiner_dialog_tos_impression", 121);
        CO6 co6A0067 = A00("COPLAY_FBGG_REJOIN_ROOM_MODAL_IMPRESSION", "coplay_fbgg_rejoin_room_modal_impression", 122);
        CO6 co6A0068 = A00("COPLAY_FBGG_REJOIN_ROOM_MODAL_JOIN", "coplay_fbgg_rejoin_room_modal_join", 123);
        CO6 co6A0069 = A00("COPLAY_FBGG_REJOIN_ROOM_MODAL_DISMISS", "coplay_fbgg_rejoin_room_modal_dismiss", 124);
        CO6 co6A0070 = A00("ANDROID_COPLAY_GAME_LIST_PP_IMPRESSION", "android_coplay_game_list_pp_impression", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
        CO6 co6A0071 = A00("ANDROID_COPLAY_GAME_LIST_PP_CLICK", "android_coplay_game_list_pp_click", 126);
        CO6 co6A0072 = A00("COPLAY_AR_EFFECTS_USER_PERMISSION_DIALOG_IMPRESSION", "coplay_ar_effects_user_permission_dialog_impression", StringTreeSet.OFFSET_BASE_ENCODING);
        A05 = co6A0072;
        CO6 co6A0073 = A00("COPLAY_AR_EFFECTS_USER_PERMISSION_DIALOG_ACCEPT", "coplay_ar_effects_user_permission_dialog_accept", 128);
        A03 = co6A0073;
        CO6 co6A0074 = A00("COPLAY_AR_EFFECTS_USER_PERMISSION_DIALOG_DECLINE", "coplay_ar_effects_user_permission_dialog_decline", 129);
        System.arraycopy(new CO6[]{co6A0053, co6A0054, co6A0055, co6A0056, co6A0057, co6A0058, co6A0059, co6A0060, co6A0061, co6A0062, co6A0063, co6A0064, co6A0065, co6A0066, co6A0067, co6A0068, co6A0069, co6A0070, co6A0071, co6A0072, co6A0073, co6A0074}, 0, co6Arr, MinidumpReader.MODULE_FULL_SIZE, 22);
        A04 = co6A0074;
        A00 = co6Arr;
    }

    public CO6(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static CO6 A00(String str, String str2, int i) {
        return new CO6(str, i, str2);
    }

    public static CO6 valueOf(String str) {
        return (CO6) Enum.valueOf(CO6.class, str);
    }

    public static CO6[] values() {
        return (CO6[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
