package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3kS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC78313kS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC78313kS[] A01;
    public static final EnumC78313kS A1t;
    public final String eventName;
    public final boolean isCritical;
    public final ArrayList tags;
    public static final EnumC78313kS A1p = new EnumC78313kS("SYSTEM_NOTIFICATION_TAPPED", "system_notification_tapped", AbstractC16250gj.A1D("system_notification"), 0, false);
    public static final EnumC78313kS A04 = new EnumC78313kS("ANSWER_FROM_SYSTEM_NOTIFICATION", "answer_from_system_notification", AbstractC16250gj.A1D("system_notification", "incoming_call"), 1, true);
    public static final EnumC78313kS A0K = new EnumC78313kS("DECLINE_FROM_SYSTEM_NOTIFICATION", "decline_from_system_notification", AbstractC16250gj.A1D("system_notification", "incoming_call"), 2, true);
    public static final EnumC78313kS A0X = new EnumC78313kS("END_CALL_FROM_SYSTEM_NOTIFICATION", "end_call_from_system_notification", AbstractC16250gj.A1D("system_notification"), 3, true);
    public static final EnumC78313kS A0p = new EnumC78313kS("FOREGROUND_SERVICE_STARTED", "foreground_service_started", AbstractC16250gj.A1D("system_notification"), 4, true);
    public static final EnumC78313kS A0q = new EnumC78313kS("FOREGROUND_SERVICE_STOPPED", "foreground_service_stopped", AbstractC16250gj.A1D("system_notification"), 5, true);
    public static final EnumC78313kS A0n = new EnumC78313kS("FOREGROUND_SERVICE_FAILURE", "foreground_service_failure", AbstractC16250gj.A1D("system_notification", "error"), 6, true);
    public static final EnumC78313kS A0o = new EnumC78313kS("FOREGROUND_SERVICE_FALLBACK", "foreground_service_fallback", AbstractC16250gj.A1D("system_notification"), 7, true);
    public static final EnumC78313kS A0r = new EnumC78313kS("FOREGROUND_SERVICE_TRACK_CALL", "foreground_service_track_call", AbstractC16250gj.A1D("system_notification"), 8, true);
    public static final EnumC78313kS A1n = new EnumC78313kS("STALE_NOTIFICATION_CLEARED", "stale_notification_interaction", AbstractC16250gj.A1D("system_notification", "error", "incoming_call"), 9, true);
    public static final EnumC78313kS A03 = new EnumC78313kS("ANSWER_FROM_INCOMING_CALL_SCREEN", "answer_from_incoming_call_screen", AbstractC16250gj.A1D("incoming_call"), 10, true);
    public static final EnumC78313kS A0J = new EnumC78313kS("DECLINE_FROM_INCOMING_CALL_SCREEN", "decline_from_incoming_call_screen", AbstractC16250gj.A1D("incoming_call"), 11, true);
    public static final EnumC78313kS A02 = new EnumC78313kS("ANSWER_CALL_ABORTED", "answer_call_aborted", AbstractC16250gj.A1D("incoming_call", "error"), 12, true);
    public static final EnumC78313kS A0B = new EnumC78313kS("CANCEL_OLDEST_NOTIFICATION", "cancel_oldest_notification_incoming_ring", AbstractC16250gj.A1D("system_notification", "incoming_call"), 13, true);
    public static final EnumC78313kS A0x = new EnumC78313kS("INCOMING_NOTIFICATION_FALLBACK", "incoming_notification_fallback", AbstractC16250gj.A1D("system_notification", "incoming_call"), 14, true);
    public static final EnumC78313kS A0u = new EnumC78313kS("INCOMING_CALL_WITH_DND_ENABLED", "incoming_call_with_dnd", AbstractC16250gj.A1D("system_notification", "incoming_call"), 15, true);
    public static final EnumC78313kS A0v = new EnumC78313kS("INCOMING_CALL_WITH_NOTIFICATION_BLOCKED", "incoming_call_with_notification_blocked", AbstractC16250gj.A1D("system_notification", "incoming_call"), 16, true);
    public static final EnumC78313kS A0t = new EnumC78313kS("INCOMING_CALL_WITH_APP_RESTRICTED", "incoming_call_with_app_restricted", AbstractC16250gj.A1D("system_notification", "incoming_call"), 17, true);
    public static final EnumC78313kS A0w = new EnumC78313kS("INCOMING_CALL_WITH_NOTIFICATION_SHOWN", "incoming_call_with_notification_shown", AbstractC16250gj.A1D("system_notification", "incoming_call"), 18, true);
    public static final EnumC78313kS A1W = new EnumC78313kS("OUTGOING_CALL_WITH_DND_ENABLED", "outgoing_call_with_dnd", AbstractC16250gj.A1D("system_notification", "outgoing_call"), 19, true);
    public static final EnumC78313kS A1X = new EnumC78313kS("OUTGOING_CALL_WITH_NOTIFICATION_BLOCKED", "outgoing_call_with_notification_blocked", AbstractC16250gj.A1D("system_notification", "outgoing_call"), 20, true);
    public static final EnumC78313kS A1V = new EnumC78313kS("OUTGOING_CALL_WITH_APP_RESTRICTED", "outgoing_call_with_app_restricted", AbstractC16250gj.A1D("system_notification", "outgoing_call"), 21, true);
    public static final EnumC78313kS A1Y = new EnumC78313kS("OUTGOING_CALL_WITH_NOTIFICATION_IN_TRAY", "outgoing_call_with_notification_in_tray", AbstractC16250gj.A1D("system_notification", "outgoing_call"), 22, true);
    public static final EnumC78313kS A06 = new EnumC78313kS("CALL_ADDED", "call_added", AbstractC16250gj.A1D("incoming_call", "multi_call"), 23, true);
    public static final EnumC78313kS A1K = new EnumC78313kS("MULTI_CALL_NOTIFICATION_SHOWN", "multi_call_notification_shown", AbstractC16250gj.A1D("multi_call", "incoming_call"), 24, true);
    public static final EnumC78313kS A1J = new EnumC78313kS("MULTI_CALL_NOTIFICATION_HIDDEN", "multi_call_notification_hidden", AbstractC16250gj.A1D("multi_call", "incoming_call"), 25, true);
    public static final EnumC78313kS A1I = new EnumC78313kS("MULTI_CALL_ENDED_BY_CALLER", "multi_call_ended_by_caller", AbstractC16250gj.A1D("multi_call"), 26, true);
    public static final EnumC78313kS A1E = new EnumC78313kS("MULTI_CALL_ACCEPT_VIA_NOTIFICATION", "multi_call_accept_via_notification", AbstractC16250gj.A1D("multi_call"), 27, true);
    public static final EnumC78313kS A1F = new EnumC78313kS("MULTI_CALL_ACCEPT_VIA_UI", "multi_call_accept_via_ui", AbstractC16250gj.A1D("multi_call"), 28, true);
    public static final EnumC78313kS A1G = new EnumC78313kS("MULTI_CALL_DECLINE_VIA_NOTIFICATION", "multi_call_decline_via_notification", AbstractC16250gj.A1D("multi_call"), 29, true);
    public static final EnumC78313kS A1H = new EnumC78313kS("MULTI_CALL_DECLINE_VIA_UI", "multi_call_decline_via_ui", AbstractC16250gj.A1D("multi_call"), 30, true);
    public static final EnumC78313kS A1N = new EnumC78313kS("MULTI_CALL_UNHANDLED_ACTION", "multi_call_unhandled_intent_action", AbstractC16250gj.A1D("multi_call"), 31, true);
    public static final EnumC78313kS A1D = new EnumC78313kS("MULTI_CALL_ACCEPT_ERROR", "multi_call_accept_error", AbstractC16250gj.A1D("multi_call", "error"), 32, true);
    public static final EnumC78313kS A1M = new EnumC78313kS("MULTI_CALL_TRANSITIONED_TO_ACTIVE_ERROR", "multi_call_transitioned_to_active_error", AbstractC16250gj.A1D("multi_call", "error"), 33, true);
    public static final EnumC78313kS A1L = new EnumC78313kS("MULTI_CALL_TRANSITIONED_TO_ACTIVE", "multi_call_transitioned_to_active", AbstractC16250gj.A1D("multi_call"), 34, true);
    public static final EnumC78313kS A0m = new EnumC78313kS("FETCH_THREAD_AND_SHOW_NOTIF", "fetch_thread_and_show_notif", AbstractC16250gj.A1D("multi_call"), 35, true);
    public static final EnumC78313kS A0V = new EnumC78313kS("DEVICE_PERMISSION_PROMPTED_FOR_MICROPHONE", "device_permission_prompted_for_microphone", AbstractC16250gj.A1D("permissions"), 36, true);
    public static final EnumC78313kS A0U = new EnumC78313kS("DEVICE_PERMISSION_PROMPTED_FOR_CAMERA", "device_permission_prompted_for_camera", AbstractC16250gj.A1D("permissions"), 37, true);
    public static final EnumC78313kS A0W = new EnumC78313kS("DEVICE_PERMISSION_PROMPTED_FOR_PHONE", "device_permission_prompted_for_phone", AbstractC16250gj.A1D("permissions"), 38, true);
    public static final EnumC78313kS A0S = new EnumC78313kS("DEVICE_PERMISSION_GRANTED_FOR_MICROPHONE", "device_permission_granted_for_microphone", AbstractC16250gj.A1D("permissions"), 39, true);
    public static final EnumC78313kS A0R = new EnumC78313kS("DEVICE_PERMISSION_GRANTED_FOR_CAMERA", "device_permission_granted_for_camera", AbstractC16250gj.A1D("permissions"), 40, true);
    public static final EnumC78313kS A0T = new EnumC78313kS("DEVICE_PERMISSION_GRANTED_FOR_PHONE", "device_permission_granted_for_phone", AbstractC16250gj.A1D("permissions"), 41, true);
    public static final EnumC78313kS A0P = new EnumC78313kS("DEVICE_PERMISSION_DENIED_PREVIOUSLY_FOR_MICROPHONE", "device_permission_denied_previously_for_microphone", AbstractC16250gj.A1D("permissions", "error"), 42, true);
    public static final EnumC78313kS A0O = new EnumC78313kS("DEVICE_PERMISSION_DENIED_PREVIOUSLY_FOR_CAMERA", "device_permission_denied_previously_for_camera", AbstractC16250gj.A1D("permissions", "error"), 43, true);
    public static final EnumC78313kS A0Q = new EnumC78313kS("DEVICE_PERMISSION_DENIED_PREVIOUSLY_FOR_PHONE", "device_permission_denied_previously_for_phone", AbstractC16250gj.A1D("permissions", "error"), 44, true);
    public static final EnumC78313kS A0M = new EnumC78313kS("DEVICE_PERMISSION_DENIED_AFTER_PROMPT_FOR_MICROPHONE", "device_permission_denied_after_prompt_for_microphone", AbstractC16250gj.A1D("permissions", "error"), 45, true);
    public static final EnumC78313kS A0L = new EnumC78313kS("DEVICE_PERMISSION_DENIED_AFTER_PROMPT_FOR_CAMERA", "device_permission_denied_after_prompt_for_camera", AbstractC16250gj.A1D("permissions", "error"), 46, true);
    public static final EnumC78313kS A0N = new EnumC78313kS("DEVICE_PERMISSION_DENIED_AFTER_PROMPT_FOR_PHONE", "device_permission_denied_after_prompt_for_phone", AbstractC16250gj.A1D("permissions", "error"), 47, true);
    public static final EnumC78313kS A1g = new EnumC78313kS("RSYS_SDK_CREATED", "rsys_sdk_created", AbstractC16250gj.A1D("rsys_sdk"), 48, false);
    public static final EnumC78313kS A0s = new EnumC78313kS("INCOMING_CALL_INTENT_RECEIVED", "incoming_call_intent_received", AbstractC16250gj.A1D("incoming_call", "rsys_sdk"), 49, true);
    public static final EnumC78313kS A1U = new EnumC78313kS("OUTGOING_CALL_INTENT_CREATED", "outgoing_call_intent_created", AbstractC16250gj.A1D("outgoing_call", "rsys_sdk"), 50, true);
    public static final EnumC78313kS A0C = new EnumC78313kS("CANNOT_START_OUTGOING_CALL", "cannot_start_outgoing_call", AbstractC16250gj.A1D("outgoing_call", "error", "rsys_sdk"), 51, true);
    public static final EnumC78313kS A1P = new EnumC78313kS("ON_CALL_IDLE", "on_call_idle", AbstractC16250gj.A1D("rsys_sdk"), 52, false);
    public static final EnumC78313kS A1u = new EnumC78313kS("VIDEO_ESCALATION_SHOWN", "video_escalation_shown", AbstractC16250gj.A1D("soc_detected", "video_escalation"), 53, true);
    public static final EnumC78313kS A1b = new EnumC78313kS("PICTURE_IN_PICTURE_REQUESTED", "picture_in_picture_requested", AbstractC16250gj.A1D("picture_in_picture"), 54, false);
    public static final EnumC78313kS A1Z = new EnumC78313kS("PICTURE_IN_PICTURE_ENTERED", "picture_in_picture_entered", AbstractC16250gj.A1D("picture_in_picture"), 55, false);
    public static final EnumC78313kS A1a = new EnumC78313kS("PICTURE_IN_PICTURE_ERROR", "picture_in_picture_error", AbstractC16250gj.A1D("picture_in_picture", "error"), 56, false);
    public static final EnumC78313kS A1f = new EnumC78313kS("PUSH_NOTIFICATION_RECEIVED", "push_notification_received", AbstractC16250gj.A1D("inbound_signaling"), 57, false);
    public static final EnumC78313kS A1c = new EnumC78313kS("PUSH_NOTIFICATION_DROPPED", "push_notification_dropped", AbstractC16250gj.A1D("inbound_signaling", "error"), 58, true);
    public static final EnumC78313kS A1e = new EnumC78313kS("PUSH_NOTIFICATION_OFFER_IGNORED", "push_notification_offer_ignored", AbstractC16250gj.A1D("inbound_signaling", "error"), 59, false);
    public static final EnumC78313kS A1d = new EnumC78313kS("PUSH_NOTIFICATION_OFFER_ACKED", "push_notification_offer_acked", AbstractC16250gj.A1D("inbound_signaling"), 60, true);
    public static final EnumC78313kS A1m = new EnumC78313kS("SIGNAL_HANDOFF_TO_ENGINE", "signal_handoff_to_engine", AbstractC16250gj.A1D("inbound_signaling"), 61, false);
    public static final EnumC78313kS A1s = new EnumC78313kS("USER_NOT_AVAILABLE", "user_not_available", AbstractC16250gj.A1D("inbound_signaling", "error"), 62, true);
    public static final EnumC78313kS A1k = new EnumC78313kS("SIGLITE_SEND_ATTEMPT", "siglite_send_attempt", AbstractC16250gj.A1D("inbound_signaling"), 63, false);
    public static final EnumC78313kS A1l = new EnumC78313kS("SIGLITE_SEND_COMPLETE", "siglite_send_complete", AbstractC16250gj.A1D("inbound_signaling"), 64, false);
    public static final EnumC78313kS A1q = new EnumC78313kS("TRANSPORT_NOT_AVAILABLE", "transport_not_available", AbstractC16250gj.A1D("inbound_signaling", "error"), 65, true);
    public static final EnumC78313kS A0i = new EnumC78313kS("FCM_PUSH_RECEIVED", "fcm_incoming_push_received", AbstractC16250gj.A1D("inbound_signaling"), 66, false);
    public static final EnumC78313kS A0h = new EnumC78313kS("FCM_PUSH_PASSED_TO_RSYS", "fcm_incoming_push_passed_to_rsys", AbstractC16250gj.A1D("inbound_signaling"), 67, false);
    public static final EnumC78313kS A0c = new EnumC78313kS("FCM_NOT_FCM_MULTIWAY_TOPIC", "fcm_not_fcm_multiway_topic", AbstractC16250gj.A1D("push_process", "error"), 68, true);
    public static final EnumC78313kS A0d = new EnumC78313kS("FCM_NULL_MULTIWAY_MESSAGE", "fcm_null_multiway_message", AbstractC16250gj.A1D("push_process", "error"), 69, true);
    public static final EnumC78313kS A0f = new EnumC78313kS("FCM_NULL_PAYLOAD_IN_PUSH_HANDLER", "fcm_null_payload_in_push_handler", AbstractC16250gj.A1D("push_process", "error"), 70, true);
    public static final EnumC78313kS A0g = new EnumC78313kS("FCM_PAGE_NOT_IN_EXPERIMENT", "fcm_page_not_in_experiment", AbstractC16250gj.A1D("push_process", "error"), 71, true);
    public static final EnumC78313kS A0l = new EnumC78313kS("FCM_TARGET_USER_MISMATCH", "fcm_target_user_mismatch", AbstractC16250gj.A1D("push_process", "error"), 72, true);
    public static final EnumC78313kS A0e = new EnumC78313kS("FCM_NULL_PAYLOAD_IN_PUSH_DATA_PROCESSOR", "fcm_null_payload_in_push_data_processor", AbstractC16250gj.A1D("push_process", "error"), 73, true);
    public static final EnumC78313kS A0k = new EnumC78313kS("FCM_RECIPIENT_USER_NOT_ADMIN_OF_PAGE", "fcm_recipient_user_not_admin_of_page", AbstractC16250gj.A1D("push_process", "error"), 74, true);
    public static final EnumC78313kS A0j = new EnumC78313kS("FCM_RECIPIENT_PAGE_ID_NOT_CURRENT_PAGE_ID", "fcm_recipient_page_id_not_current_page_id", AbstractC16250gj.A1D("push_process", "error"), 75, true);
    public static final EnumC78313kS A0a = new EnumC78313kS("ENGINE_INIT_STARTED", "engine_init_started", new ArrayList(), 76, false);
    public static final EnumC78313kS A0Y = new EnumC78313kS("ENGINE_INIT_COMPLETED", "engine_init_completed", new ArrayList(), 77, false);
    public static final EnumC78313kS A0Z = new EnumC78313kS("ENGINE_INIT_FAILED", "engine_init_failed", AbstractC16250gj.A1D("error"), 78, true);
    public static final EnumC78313kS A1Q = new EnumC78313kS("OUTBOUND_CALL_INTENT", "outbound_call_intent", AbstractC16250gj.A1D("outgoing_call"), 79, true);
    public static final EnumC78313kS A1R = new EnumC78313kS("OUTBOUND_CALL_INTENT_ERROR", "outbound_call_intent_error", AbstractC16250gj.A1D("outgoing_call", "error"), 80, true);
    public static final EnumC78313kS A1T = new EnumC78313kS("OUTBOUND_CALL_TRANSPORT_STATUS", "outbound_call_transport_status", AbstractC16250gj.A1D("outgoing_call"), 81, false);
    public static final EnumC78313kS A1S = new EnumC78313kS("OUTBOUND_CALL_STUN_CONNECTION_TEST_FAILED", "outbound_call_stun_connection_test_failed", AbstractC16250gj.A1D("outgoing_call"), 82, true);
    public static final EnumC78313kS A1i = new EnumC78313kS("RTC_CHATD_NECESSARY_LOGIN", "rtc_chatd_necessary_login", AbstractC16250gj.A1D(DGWRegionHintManager.SERVICE_KEY_CHATD), 83, false);
    public static final EnumC78313kS A1h = new EnumC78313kS("RTC_CHATD_DROPPED_OUTGOING", "rtc_chatd_dropped_outgoing", AbstractC16250gj.A1D(DGWRegionHintManager.SERVICE_KEY_CHATD), 84, true);
    public static final EnumC78313kS A0D = new EnumC78313kS("CONNECTION_SERVICE_AUTO_REJECT", "connection_service_auto_reject", AbstractC16250gj.A1D("incoming_call", "connection_service"), 85, true);
    public static final EnumC78313kS A0I = new EnumC78313kS("CONNECTION_SERVICE_REQUEST_CALL_START", "connection_service_request_call_start", AbstractC16250gj.A1D("connection_service"), 86, true);
    public static final EnumC78313kS A0E = new EnumC78313kS("CONNECTION_SERVICE_CONNECTION_CREATED", "connection_service_connection_created", AbstractC16250gj.A1D("connection_service"), 87, true);
    public static final EnumC78313kS A0F = new EnumC78313kS("CONNECTION_SERVICE_CONTINUE_AFTER_ENDED", "connection_service_continue_after_ended", AbstractC16250gj.A1D("connection_service", "error"), 88, true);
    public static final EnumC78313kS A0H = new EnumC78313kS("CONNECTION_SERVICE_NOT_PERMITTED_AFTER_ENDED", "connection_service_reject_after_ended", AbstractC16250gj.A1D("connection_service", "error"), 89, true);
    public static final EnumC78313kS A0G = new EnumC78313kS("CONNECTION_SERVICE_INACTIVE_CALL_CLEARED", "connection_service_inactive_call_cleared", AbstractC16250gj.A1D("connection_service", "error"), 90, true);
    public static final EnumC78313kS A16 = new EnumC78313kS("LOCAL_CALL_ID_NULL", "local_call_id_null", AbstractC16250gj.A1D("error"), 91, true);
    public static final EnumC78313kS A09 = new EnumC78313kS("CALL_NOT_FOUND", "call_not_found", AbstractC16250gj.A1D("error"), 92, true);
    public static final EnumC78313kS A1j = new EnumC78313kS("SCREEN_SHARE_INIT_FAILED", "screen_share_init_failed", AbstractC16250gj.A1D("error"), 93, true);
    public static final EnumC78313kS A0A = new EnumC78313kS("CAMERA_CAPTURE_ERROR", "camera_capture_error", AbstractC16250gj.A1D("error"), 94, true);
    public static final EnumC78313kS A1r = new EnumC78313kS("UNEXPECTED_TEXTURE_IN_USE", "unexpected_texture_in_use", AbstractC16250gj.A1D("error"), 95, true);
    public static final EnumC78313kS A1o = new EnumC78313kS("START_CALL_ATTEMPT_BLOCKED", "start_call_attempt_blocked", AbstractC16250gj.A1D("error"), 96, true);
    public static final EnumC78313kS A0b = new EnumC78313kS("FALLBACK_USER_SESSION_PROVIDED", "fallback_user_session_provided", AbstractC16250gj.A1D("error"), 97, true);
    public static final EnumC78313kS A08 = new EnumC78313kS("CALL_BANNER_TAP", "call_banner_tapped", AbstractC16250gj.A1D("banner"), 98, false);
    public static final EnumC78313kS A07 = new EnumC78313kS("CALL_BANNER_IMPRESSION", "call_banner_impression", AbstractC16250gj.A1D("banner"), 99, false);
    public static final EnumC78313kS A1v = new EnumC78313kS("ZERO_RATE_ACTIVITY_FAILURE", "zero_rate_activity_failure", AbstractC16250gj.A1D("error"), 100, true);
    public static final EnumC78313kS A1O = new EnumC78313kS("ONGOING_CALL_TIMESTAMP_FETCH_FAILURE", "ongoing_call_timestamp_fetch_failure", AbstractC16250gj.A1D("error", "incoming_call"), 101, false);
    public static final EnumC78313kS A0y = new EnumC78313kS("LMS_ENTRYPOINT_IMPRESSION", "lms_entrypoint_impression", AbstractC16250gj.A1D("local_media_sharing"), 102, true);
    public static final EnumC78313kS A13 = new EnumC78313kS("LMS_SESSION_FAILED", "lms_session_failed", AbstractC16250gj.A1D("error", "local_media_sharing"), 103, true);
    public static final EnumC78313kS A14 = new EnumC78313kS("LMS_SESSION_READY", "lms_session_ready", AbstractC16250gj.A1D("local_media_sharing"), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, true);
    public static final EnumC78313kS A15 = new EnumC78313kS("LMS_SESSION_START", "lms_session_start", AbstractC16250gj.A1D("local_media_sharing"), 105, true);
    public static final EnumC78313kS A12 = new EnumC78313kS("LMS_SESSION_END", "lms_session_end", AbstractC16250gj.A1D("local_media_sharing"), 106, true);
    public static final EnumC78313kS A11 = new EnumC78313kS("LMS_MEDIA_SHARED", "lms_media_shared", AbstractC16250gj.A1D("local_media_sharing"), 107, true);
    public static final EnumC78313kS A0z = new EnumC78313kS("LMS_MEDIA_LOAD_TIMEOUT", "lms_media_load_timeout", AbstractC16250gj.A1D("error", "local_media_sharing"), MinidumpReader.MODULE_FULL_SIZE, true);
    public static final EnumC78313kS A10 = new EnumC78313kS("LMS_MEDIA_SEND_TIMEOUT", "lms_media_send_timeout", AbstractC16250gj.A1D("error", "local_media_sharing"), 109, true);
    public static final EnumC78313kS A19 = new EnumC78313kS("MARKETPLACE_CALL_BUTTON_IMPRESSION", "marketplace_call_button_impression", AbstractC16250gj.A1D("marketplace_calling"), 110, true);
    public static final EnumC78313kS A18 = new EnumC78313kS("MARKETPLACE_CALL_BUTTON_CLICK", "marketplace_call_button_click", AbstractC16250gj.A1D("marketplace_calling"), 111, true);
    public static final EnumC78313kS A1C = new EnumC78313kS("MARKETPLACE_REQUEST_CALL_PERMISSION", "marketplace_request_call_permission", AbstractC16250gj.A1D("marketplace_calling"), 112, true);
    public static final EnumC78313kS A17 = new EnumC78313kS("MARKETPLACE_ALLOW_CALLING_XMA_CLICK", "marketplace_allow_calling_xma_click", AbstractC16250gj.A1D("marketplace_calling"), 113, true);
    public static final EnumC78313kS A1B = new EnumC78313kS("MARKETPLACE_CALL_XMA_CLICK", "marketplace_call_xma_click", AbstractC16250gj.A1D("marketplace_calling"), 114, true);
    public static final EnumC78313kS A1A = new EnumC78313kS("MARKETPLACE_CALL_SETTING_TOGGLE", "marketplace_call_setting_toggle", AbstractC16250gj.A1D("marketplace_calling"), 115, true);
    public static final EnumC78313kS A05 = new EnumC78313kS("AUDIO_CALL_BUTTON_IMPRESSION", "audio_call_button_impression", AbstractC16250gj.A1D("call_button"), 116, true);

    static {
        EnumC78313kS enumC78313kS = new EnumC78313kS("VIDEO_CALL_BUTTON_IMPRESSION", "video_call_button_impression", AbstractC16250gj.A1D("call_button"), 117, true);
        A1t = enumC78313kS;
        EnumC78313kS[] enumC78313kSArr = new EnumC78313kS[118];
        System.arraycopy(new EnumC78313kS[]{A1p, A04, A0K, A0X, A0p, A0q, A0n, A0o, A0r, A1n, A03, A0J, A02, A0B, A0x, A0u, A0v, A0t, A0w, A1W, A1X, A1V, A1Y, A06, A1K, A1J, A1I}, 0, enumC78313kSArr, 0, 27);
        System.arraycopy(new EnumC78313kS[]{A1E, A1F, A1G, A1H, A1N, A1D, A1M, A1L, A0m, A0V, A0U, A0W, A0S, A0R, A0T, A0P, A0O, A0Q, A0M, A0L, A0N, A1g, A0s, A1U, A0C, A1P, A1u}, 0, enumC78313kSArr, 27, 27);
        System.arraycopy(new EnumC78313kS[]{A1b, A1Z, A1a, A1f, A1c, A1e, A1d, A1m, A1s, A1k, A1l, A1q, A0i, A0h, A0c, A0d, A0f, A0g, A0l, A0e, A0k, A0j, A0a, A0Y, A0Z, A1Q, A1R}, 0, enumC78313kSArr, 54, 27);
        System.arraycopy(new EnumC78313kS[]{A1T, A1S, A1i, A1h, A0D, A0I, A0E, A0F, A0H, A0G, A16, A09, A1j, A0A, A1r, A1o, A0b, A08, A07, A1v, A1O, A0y, A13, A14, A15, A12, A11}, 0, enumC78313kSArr, 81, 27);
        System.arraycopy(new EnumC78313kS[]{A0z, A10, A19, A18, A1C, A17, A1B, A1A, A05, enumC78313kS}, 0, enumC78313kSArr, MinidumpReader.MODULE_FULL_SIZE, 10);
        A01 = enumC78313kSArr;
        A00 = AbstractC269016z.A00(enumC78313kSArr);
    }

    public EnumC78313kS(String str, String str2, ArrayList arrayList, int i, boolean z) {
        this.eventName = str2;
        this.tags = arrayList;
        this.isCritical = z;
    }

    public static EnumC78313kS valueOf(String str) {
        return (EnumC78313kS) Enum.valueOf(EnumC78313kS.class, str);
    }

    public static EnumC78313kS[] values() {
        return (EnumC78313kS[]) A01.clone();
    }
}
