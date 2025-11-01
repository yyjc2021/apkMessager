package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class L8B {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C273418w A00 = C18N.A0L();
    public final L86 A02 = new L86();

    public static final void A00(L8C l8c, L8B l8b, Integer num, Integer num2, Integer num3, Integer num4) {
        A01(l8c, l8b, num, num2, num3, num4, null, null, null);
    }

    public static final void A01(L8C l8c, L8B l8b, Integer num, Integer num2, Integer num3, Integer num4, Long l, String str, HashMap map) {
        String str2;
        String strA00;
        String str3;
        Integer numA00 = l8b.A02.A00(num2, "CAALoginNativeLogger");
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(l8b.A01), "caa_login_client_events_fb_msgr");
        C0M4 c0m4 = l8b.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = L87.A00;
        String strA0q = AbstractC93754aD.A0q(fbSharedPreferencesA0R, c28051Cd);
        if (strA0q.length() == 0) {
            strA0q = C18P.A0i();
            C48c c48cA0U = C18P.A0U(c0m4);
            c48cA0U.CkF(c28051Cd, strA0q);
            c48cA0U.commit();
        }
        if (c62112rgA0A.isSampled()) {
            LO0 lo0 = new LO0();
            switch (num.intValue()) {
                case 19:
                    str2 = "login_credential_manager_save_impression";
                    break;
                case 20:
                    str2 = "login_credential_manager_save_success";
                    break;
                case 21:
                    str2 = "login_credential_manager_save_failed";
                    break;
                case 22:
                    str2 = "login_credential_manager_fetch_impression";
                    break;
                case 23:
                    str2 = "login_credential_manager_fetch_success";
                    break;
                case 24:
                    str2 = "login_credential_manager_fetch_failed";
                    break;
                case 25:
                    str2 = "login_password_saving_opt_in_successful";
                    break;
                case 26:
                    str2 = "login_password_saving_opt_in_failed";
                    break;
                case 27:
                    str2 = "login_password_saving_eligible";
                    break;
                case 28:
                    str2 = "login_password_saving_open_spi_attempt";
                    break;
                case 29:
                    str2 = "login_password_saving_opening_failed";
                    break;
                case 30:
                    str2 = "logout_success";
                    break;
                case 31:
                    str2 = "logout_failed";
                    break;
                case 32:
                    str2 = "logout_profile_not_saved";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    str2 = "phone_hint_dialog_shown_success";
                    break;
                case 34:
                    str2 = "phone_hint_dialog_shown_failed";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    str2 = "phone_hint_dialog_dismissed";
                    break;
                case 36:
                    str2 = "phone_hint_phone_number_selected";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    str2 = "login_frictionless_login_toast_viewed";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    str2 = "login_frictionless_login_toast_logout_pressed";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    str2 = "login_pwd_encryption_attempted";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    str2 = "login_pwd_encryption_attempt_failure";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    str2 = "login_pwd_encryption_attempt_success";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    str2 = "logout_set_machine_id_success";
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    str2 = "machine_id_utils_attempt_remove_machine_id";
                    break;
                case 44:
                    str2 = "machine_id_utils_attempt_replace_machine_id";
                    break;
                case 45:
                    str2 = "machine_id_utils_set_machine_id_success";
                    break;
                case 46:
                    str2 = "machine_id_utils_blockstore";
                    break;
                case 47:
                    str2 = "login_block_store_account_available_in_block_store";
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    str2 = "login_block_store_add_first_account";
                    break;
                case 49:
                    str2 = "login_block_store_key_value_storage_full";
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    str2 = "login_block_store_add_or_update_success";
                    break;
                case 51:
                    str2 = "login_block_store_add_or_update_failed";
                    break;
                case 52:
                    str2 = "login_block_store_account_fetch_success";
                    break;
                case 53:
                    str2 = "login_block_store_account_fetch_no_accounts";
                    break;
                case 54:
                    str2 = "login_block_store_account_fetch_failed";
                    break;
                case 55:
                    str2 = "login_block_store_refresh_eligible";
                    break;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    str2 = "nonce_creation_success";
                    break;
                case 57:
                    str2 = "nonce_creation_failure";
                    break;
                case 58:
                    str2 = "sms_retriever_success";
                    break;
                default:
                    str2 = "sms_retriever_failure";
                    break;
            }
            lo0.A07("event", str2);
            lo0.A07("event_flow", l8c.flow);
            switch (num3.intValue()) {
                case 1:
                    strA00 = AbstractC36434HSp.A00(110);
                    break;
                case 2:
                    strA00 = "logout";
                    break;
                case 3:
                    strA00 = "logged_in";
                    break;
                default:
                    strA00 = "account_recovery";
                    break;
            }
            lo0.A07("event_step", strA00);
            switch (num4.intValue()) {
                case 1:
                    str3 = "spi";
                    break;
                case 2:
                    str3 = "smartlock";
                    break;
                case 3:
                    str3 = "logout_integration";
                    break;
                case 4:
                    str3 = "phone_hint";
                    break;
                case 5:
                    str3 = "frictionless_login";
                    break;
                case 6:
                    str3 = "pwd_encryption";
                    break;
                case 7:
                    str3 = "credential_manager";
                    break;
                case 8:
                    str3 = "machine_id_utils";
                    break;
                default:
                    str3 = "sms_retriever";
                    break;
            }
            lo0.A07("event_category", str3);
            lo0.A09("extra_client_data", map);
            lo0.A06("exception_code", l);
            lo0.A07("exception_message", str);
            lo0.A07("waterfall_id", strA0q);
            lo0.A07("access_flow_version", HTX.A00(numA00));
            c62112rgA0A.A7h(lo0, "core");
            c62112rgA0A.A7h(new LO1(), "login_params");
            c62112rgA0A.Beo();
        }
    }

    public static final void A02(L8B l8b, Integer num, String str, String str2, String str3) {
        String strA13 = AbstractC10760Rg.A13("source: ", str, ", login_type: ", str2, ", login_source: ", str3);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("login_info", strA13);
        A01(L8C.A06, l8b, num, C0RG.A00, C0RG.A01, C0RG.A1G, null, null, mapA0w);
    }

    public static void A03(C0M4 c0m4, int i) {
        ((L8B) c0m4.get()).A06(i);
    }

    public static void A04(C0M4 c0m4, int i) {
        ((L8B) c0m4.get()).A07(i);
    }

    private final void A06(int i) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC44810L6p.A1M("encryption_count", mapA0w, i);
        A01(L8C.A08, this, C0RG.A0X, C0RG.A00, C0RG.A01, C0RG.A0u, null, null, mapA0w);
    }

    private final void A07(int i) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC44810L6p.A1M("encryption_count", mapA0w, i);
        A01(L8C.A08, this, C0RG.A0a, C0RG.A00, C0RG.A01, C0RG.A0u, null, null, mapA0w);
    }

    @NeverInline
    public final void A05() {
        Integer num = C0RG.A0K;
        Integer num2 = C0RG.A01;
        A00(L8C.A0A, this, num, num2, num2, num2);
    }

    public final void A08(int i, int i2) {
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC44810L6p.A1M("encryption_count", mapA0w, i2);
        A01(L8C.A08, this, C0RG.A0Z, C0RG.A00, C0RG.A01, C0RG.A0u, C18N.A0l(i), null, mapA0w);
    }

    @NeverInline
    public final void A09(L8C l8c, Integer num) {
        C24750yX.A0G(num, 0);
        Integer num2 = C0RG.A01;
        A00(l8c, this, num, num2, C0RG.A0N, num2);
    }

    public final void A0A(String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("event_type", str);
        A01(L8C.A06, this, C0RG.A0f, C0RG.A00, C0RG.A01, C0RG.A1G, null, null, mapA0w);
    }

    @NeverInline
    public final void A0B(String str) {
        A01(L8C.A0D, this, C0RG.A0t, C0RG.A01, C0RG.A0Y, C0RG.A1O, null, str, null);
    }
}
