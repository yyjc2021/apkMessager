package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.EKt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30386EKt {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "action_string";
            case 1:
                return "destination_app";
            case 2:
                return "destination_app_version";
            case 3:
                return AnonymousClass000.A00(29);
            case 4:
                return "host_app";
            case 5:
                return "intent_handled";
            case 6:
                return "is_outgoing";
            case 7:
                return "is_user_triggered";
            case 8:
                return "log_id";
            case 9:
                return "reconnect_state";
            case 10:
                return AbstractC93724aA.A00(199);
            case 11:
                return "source_app";
            case 12:
                return AnonymousClass000.A00(80);
            case 13:
                return "logger_version";
            case 14:
                return "reconnect_not_attempted";
            case 15:
                return "reconnect_successful";
            case 16:
                return "reconnect_failed";
            case 17:
                return "error_log";
            case 18:
                return "error_reason";
            case 19:
                return "account_mismatch";
            case 20:
                return "account_not_connected";
            case 21:
                return "account_not_logged_in";
            case 22:
                return "app_not_installed";
            case 23:
                return "exception_handling_intent";
            case 24:
                return "failed_action";
            case 25:
                return "feature_not_enabled";
            case 26:
                return "ig_account_privacy_status_mismatch";
            case 27:
                return "invalid_request";
            case 28:
                return "invalid_request_json";
            case 29:
                return "failed_ipc_request_processing";
            case 30:
                return "failed_ipc_response";
            case 31:
                return "ipc_service_not_bound";
            case 32:
                return "failed_ipc_transport";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "not_allowed";
            case 34:
                return "process_not_foregrounded";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "not_supported";
            case 36:
                return "package_invalid";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "request_source_media_error";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "security_exception";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "service_not_exposed";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "timeout";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC22351AkC.A00(8);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "unsupported_action";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "user_opt_out";
            case 44:
                return "protocol_version_high";
            case 45:
                return "protocol_version_low";
            case 46:
                return "instagram_direct_not_init";
            case 47:
                return "";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "User does not have close friends";
            case 49:
                return "Missing audio calling permission";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "process_not_foregrounded_with_backup";
            default:
                return "feature_gk_off";
        }
    }
}
