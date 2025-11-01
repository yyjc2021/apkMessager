package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.C0424R;
import java.util.AbstractMap;

/* loaded from: classes9.dex */
public abstract class NHM {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return ECE.A00(627);
            case 1:
                return "sso_account_row_number";
            case 2:
                return "sso_unread_badge_count";
            case 3:
                return "sso_unread_message_badge_count";
            case 4:
                return "sso_unseen_message_badge_count";
            case 5:
                return "sso_unseen_stories_count";
            case 6:
                return "sso_online_friends_count";
            case 7:
                return "user_id";
            case 8:
                return "access_flow_version";
            case 9:
                return "incoming_user_id";
            case 10:
                return "out_going_user_id";
            case 11:
                return "msite_user_id";
            case 12:
                return TraceFieldType.ErrorCode;
            case 13:
                return "contact_point";
            case 14:
                return AbstractC165597oP.A00(41);
            case 15:
                return "error";
            case 16:
                return "launch_state";
            case 17:
                return "account_position";
            case 18:
                return "email";
            case 19:
                return "phone";
            case 20:
                return "is_from_switcher_add_account";
            case 21:
                return AbstractC36434HSp.A00(49);
            case 22:
                return "browser_name";
            case 23:
                return "entry_point";
            case 24:
                return "screen_name";
            case 25:
                return "same_user";
            case 26:
                return "duration_since_login_form_impression";
            case 27:
                return "fb4a_sso_size";
            case 28:
                return "num_dedupped_accounts";
            case 29:
                return "clicked_account_index";
            case 30:
                return "clicked_sso_account_description_type";
            case 31:
                return "has_prior_permission";
            case 32:
                return "oauth_dialog_decline_count";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "error_message";
            case 34:
                return "non_gmail_oauth_token_count";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "password_incorrect_count";
            case 36:
                return "contact_point_incorrect_count";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "read_contact_permission_when_SSO_ineligible";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "sso_like_oauth_account_search_result_gmail_account_number";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "sso_like_oauth_account_search_result_non_gmail_account_number";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "fb4a_installed";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "num_fb_logged_in_account";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "num_fb_pwd_saved_only_account";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "num_fb_cp_saved_only_account";
            case 44:
                return "fb_logged_in_account";
            case 45:
                return "fb_pwd_saved_only_account";
            case 46:
                return "fb_cp_saved_only_account";
            case 47:
                return "loading_stage";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "loading_value";
            case 49:
                return "delay_launch";
            default:
                return "control_type";
        }
    }

    public static void A01(Integer num, Object obj, AbstractMap abstractMap) {
        abstractMap.put(A00(num), obj);
    }

    public static void A02(Integer num, AbstractMap abstractMap, int i) {
        abstractMap.put(A00(num), String.valueOf(i));
    }
}
