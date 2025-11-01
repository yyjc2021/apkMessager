package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.Date;
import java.util.GregorianCalendar;

/* loaded from: classes9.dex */
public final class MJG extends Enum {
    public static final /* synthetic */ MJG[] A00;
    public static final MJG A01;
    public static final MJG A02;
    public static final MJG A03;
    public static final MJG A04;
    public static final MJG A05;
    public static final MJG A06;
    public static final MJG A07;
    public static final MJG A08;
    public static final MJG A09;
    public static final MJG A0A;
    public static final MJG A0B;
    public static final MJG A0C;
    public static final MJG A0D;
    public static final MJG A0E;
    public static final MJG A0F;
    public static final MJG A0G;
    public static final MJG A0H;
    public static final MJG A0I;
    public static final MJG A0J;
    public static final MJG A0K;
    public static final MJG A0L;
    public static final MJG A0M;
    public static final MJG A0N;
    public static final MJG A0O;
    public static final MJG A0P;
    public static final MJG A0Q;
    public static final MJG A0R;
    public static final MJG A0S;
    public static final MJG A0T;
    public static final MJG A0U;
    public static final MJG A0V;
    public static final MJG A0W;
    public static final MJG A0X;
    public static final MJG A0Y;
    public static final MJG A0Z;
    public final Date endDate;
    public final int groupCount;
    public final String[] groupNames;
    public final int groupSize;
    public C28471Ev killSwitchMC;
    public C28471Ev launchSwitchMC;
    public final InterfaceC50422ORy mConditionalFilter;
    public final String name;
    public final Date startDate;
    public final MI6 universe;

    static {
        Date dateA1B = AbstractC44812L6r.A1B(2021, 0, 18);
        Date time = new GregorianCalendar(2021, 1, 1).getTime();
        MI6 mi6 = MI6.TEST_UNIVERSE;
        A0B = new MJG(null, null, mi6, "FB4A_TEST_EXPERIMENT0", "fb4a_test_experiment_0", dateA1B, time, new String[]{"control", "test1", "test2", "test3", "test4"}, 0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 5);
        A0C = new MJG(null, null, mi6, "FB4A_TEST_EXPERIMENT1", "fb4a_test_experiment_1", AbstractC44812L6r.A1B(2021, 0, 18), new GregorianCalendar(2021, 1, 1).getTime(), new String[]{"control", "test1", "test2"}, 1, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 3);
        A0D = new MJG(null, null, mi6, "FB4A_TEST_EXPERIMENT2", "fb4a_test_experiment_2", AbstractC44812L6r.A1B(2021, 0, 18), AbstractC44812L6r.A1B(2021, 0, 20), new String[]{"control", "test1", "test2", "test3"}, 2, 500, 4);
        A0E = new MJG(null, null, mi6, "FB4A_TEST_EXPERIMENT3", "fb4a_test_experiment_3", AbstractC44812L6r.A1B(2021, 0, 18), AbstractC44812L6r.A1B(2021, 0, 29), new String[]{"control", "test"}, 3, 800, 2);
        A0F = new MJG(null, null, mi6, "FB4A_TEST_EXPERIMENT4", "fb4a_test_experiment_4", AbstractC44812L6r.A1B(2021, 0, 30), new GregorianCalendar(2021, 1, 1).getTime(), new String[]{"control", "test", "test2", "test3", "test4", "test5"}, 4, MapboxConstants.ANIMATION_DURATION, 6);
        A0G = new MJG(null, null, mi6, "FB4A_TEST_EXPERIMENT5", "fb4a_test_experiment_5", AbstractC44812L6r.A1B(2021, 0, 30), new GregorianCalendar(2021, 1, 1).getTime(), new String[]{"control", "test"}, 5, 100, 2);
        Date dateA1B2 = AbstractC44812L6r.A1B(2021, 0, 22);
        Date dateA1B3 = AbstractC44812L6r.A1B(2021, 3, 22);
        A0Y = new MJG(AbstractC47636Mlf.A0R, AbstractC47636Mlf.A0S, null, "MSGR_SESSION_EXPIRED_AUTO_LOGIN_V3", "msgr_session_expired_auto_login_v3", dateA1B2, dateA1B3, new String[]{"control", "test"}, 6, 2000, 2);
        Date dateA1B4 = AbstractC44812L6r.A1B(2022, 3, 12);
        Date dateA1B5 = AbstractC44812L6r.A1B(2022, 6, 30);
        A0W = new MJG(AbstractC47636Mlf.A0P, AbstractC47636Mlf.A0Q, null, "MSGR_NUX_PNA", "msgr_nux_pna_v4", dateA1B4, dateA1B5, new String[]{"control", "test"}, 7, ProcessErrorMonitorANRDetector.START_DELAY_MS, 2);
        Date dateA1B6 = AbstractC44812L6r.A1B(2021, 6, 14);
        Date dateA1B7 = AbstractC44812L6r.A1B(2021, 10, 14);
        A0Z = new MJG(AbstractC47636Mlf.A0U, null, null, "MSGR_SSO_COMPONENT_MIGRATION_ONE_CLICK_OAUTH", "msgr_sso_component_migration_one_click_oauth_v2", dateA1B6, dateA1B7, new String[]{"control", "test"}, 8, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 2);
        Date dateA1B8 = AbstractC44812L6r.A1B(2021, 4, 31);
        Date dateA1B9 = AbstractC44812L6r.A1B(2021, 6, 15);
        A02 = new MJG(AbstractC47636Mlf.A01, null, null, "FB4A_ACCOUNT_SWITCHER_MORE_TAPPABLE_TEST", "fb4a_account_switcher_more_tappable_test_v3", dateA1B8, dateA1B9, new String[]{"control", "menu_fix", "card_border", "card_border_with_tooltip", "card_border_with_header"}, 9, 200, 5);
        Date dateA1B10 = AbstractC44812L6r.A1B(2022, 10, 20);
        Date dateA1B11 = AbstractC44812L6r.A1B(2023, 0, 20);
        A04 = new MJG(AbstractC47636Mlf.A05, null, null, "FB4A_FOS_HEADERS_LOGIN_PREFILL_ASYNC_TEST", "fb4a_fos_headers_login_async_test", dateA1B10, dateA1B11, new String[]{"control", "async"}, 10, 3333, 2);
        Date dateA1B12 = AbstractC44812L6r.A1B(2022, 10, 30);
        Date dateA1B13 = AbstractC44812L6r.A1B(2023, 0, 31);
        A05 = new MJG(AbstractC47636Mlf.A06, null, null, "FB4A_FOS_HEADERS_REG_MASKED_PREFILL_TEST", "fb4a_fos_headers_reg_masked_prefill_test", dateA1B12, dateA1B13, new String[]{"control", "prefill", "prefill_only_vetted"}, 11, 3333, 3);
        Date dateA1B14 = AbstractC44812L6r.A1B(2021, 2, 15);
        Date dateA1B15 = AbstractC44812L6r.A1B(2021, 4, 15);
        A0V = new MJG(AbstractC47636Mlf.A0O, null, null, "MSGR_HEADER_TRANSPARENCY_AND_SOFTMATCH_EXCLUDE_SSO", "msgr_header_transparency_and_softmatch_exclude_sso", dateA1B14, dateA1B15, new String[]{"control", "ui_only", "ui_and_softmatch"}, 12, 3333, 3);
        Date dateA1B16 = AbstractC44812L6r.A1B(2021, 6, 15);
        Date dateA1B17 = AbstractC44812L6r.A1B(2021, 10, 15);
        A0X = new MJG(AbstractC47636Mlf.A0T, null, null, "MSGR_SESSIONLESS_MOBILE_CONTROL_UNDERSTAND", "msgr_sessionless_mobile_control_understand", dateA1B16, dateA1B17, new String[]{"control", "test"}, 13, 500, 2);
        Date dateA1B18 = AbstractC44812L6r.A1B(2021, 9, 22);
        Date dateA1B19 = AbstractC44812L6r.A1B(2022, 0, 22);
        A09 = new MJG(AbstractC47636Mlf.A0A, null, null, "FB4A_REG_DISABLE_EDITABLE_DATE_PICKER_V2", "fb4a_reg_disable_editable_date_picker_v2", dateA1B18, dateA1B19, new String[]{"control", "disable_editable"}, 14, 2000, 2);
        Date dateA1B20 = AbstractC44812L6r.A1B(2025, 8, 30);
        Date dateA1B21 = AbstractC44812L6r.A1B(2025, 10, 12);
        A0N = new MJG(AbstractC47636Mlf.A0I, null, MI6.MAA_FB4A_LAYERED_HOMEPAGE_UNIVERSE, "MAA_FB4A_LAYERED_HOMEPAGE_EXPERIMENT_V9", "maa_fb4a_layered_homepage_experiment_v9", dateA1B20, dateA1B21, new String[]{"fb4a_production_with_fallback", "fb4a_layered_design_prod_fallback", "fb4a_layered_design_ld_fallback", "fb4a_layered_design_ld_fallback_with_smartlock", "fb4a_layered_design_ld_fallback_with_redirection_fix", "fb4a_layered_design_ld_fallback_with_fallback_fix"}, 15, 500, 6);
        Date dateA1B22 = AbstractC44812L6r.A1B(2025, 9, 6);
        Date dateA1B23 = AbstractC44812L6r.A1B(2025, 10, 19);
        A0T = new MJG(AbstractC47636Mlf.A0N, null, MI6.MAA_M4A_LAYERED_HOMEPAGE_UNIVERSE, "MAA_M4A_LAYERED_HOMEPAGE_EXPERIMENT_V4", "maa_m4a_layered_homepage_experiment_v4", dateA1B22, dateA1B23, new String[]{"m4a_production_control", "m4a_layered_design_fallback", "m4a_layered_design_bugfix", "m4a_layered_design_credential_manager", "m4a_layered_design_bugfix_and_cred_mgr"}, 16, 500, 5);
        Date dateA1B24 = AbstractC44812L6r.A1B(2021, 3, 16);
        Date dateA1B25 = AbstractC44812L6r.A1B(2021, 5, 9);
        A06 = new MJG(AbstractC47636Mlf.A07, null, null, "FB4A_LOGIN_OPS_THREAD_PRIORITY", "fb4a_login_ops_thread_priority", dateA1B24, dateA1B25, new String[]{"control", "test"}, 17, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 2);
        Date dateA1B26 = AbstractC44812L6r.A1B(2021, 4, 25);
        Date dateA1B27 = AbstractC44812L6r.A1B(2021, 7, 1);
        A08 = new MJG(AbstractC47636Mlf.A09, null, null, "FB4A_REG_AGE_TOOLTIP_BUGFIX_V2", "fb4a_reg_age_tooltip_bugfix", dateA1B26, dateA1B27, new String[]{"control", "age_tooltip_bug"}, 18, 2000, 2);
        Date dateA1B28 = AbstractC44812L6r.A1B(2021, 9, 10);
        Date dateA1B29 = AbstractC44812L6r.A1B(2022, 0, 30);
        A0A = new MJG(AbstractC47636Mlf.A0B, null, null, "FB4A_REG_PW_WITH_TOGGLE", "fb4a_reg_pw_with_toggle", dateA1B28, dateA1B29, new String[]{"control", "hide_input", "hide_input_with_toggle", "hide_input_no_dialog", "hide_input_with_toggle_no_dialog"}, 19, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 5);
        Date dateA1B30 = AbstractC44812L6r.A1B(2021, 5, 8);
        Date dateA1B31 = AbstractC44812L6r.A1B(2021, 6, 21);
        A07 = new MJG(AbstractC47636Mlf.A08, null, null, "FB4A_LOGIN_PASSWORD_ANIMATION_FIX", "fb4a_login_password_animation_fix", dateA1B30, dateA1B31, new String[]{"control", "without_fix"}, 20, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 2);
        Date dateA1B32 = AbstractC44812L6r.A1B(2021, 6, 15);
        Date dateA1B33 = AbstractC44812L6r.A1B(2021, 8, 15);
        A03 = new MJG(AbstractC47636Mlf.A03, null, null, "FB4A_AYMH_BOUNDARY", "fb4a_aymh_boundary", dateA1B32, dateA1B33, new String[]{"control", "remove_ar", "stacked_buttons", "consolidated_buttons", "remove_ig_sso", "single_user_prominence_no_ig_sso"}, 21, 500, 6);
        Date dateA1B34 = AbstractC44812L6r.A1B(2024, 5, 24);
        Date dateA1B35 = AbstractC44812L6r.A1B(2024, 7, 30);
        A0O = new MJG(AbstractC47636Mlf.A0J, null, MI6.MAA_FB4A_NATIVE_LOCAL_AUTH_TEST_UNIVERSE, "MAA_FB4A_NATIVE_LOCAL_AUTH_V3", "maa_fb4a_native_local_auth_v3", dateA1B34, dateA1B35, new String[]{"control", "test"}, 22, 500, 2);
        Date dateA1B36 = AbstractC44812L6r.A1B(2024, 9, 4);
        Date dateA1B37 = AbstractC44812L6r.A1B(2024, 11, 20);
        A0J = new MJG(AbstractC47636Mlf.A0F, null, MI6.MAA_M4A_LOGIN_TTI_PERF_UNIVERSE, "M4A_LOGIN_TTI_PERF_TEST", "maa_login_tti_perf_test", dateA1B36, dateA1B37, new String[]{"control", "test_using_persistent_component_manager", "test_parallelize_auth_complete_operations", "test_all_optimizations"}, 23, 500, 4);
        Date dateA1B38 = AbstractC44812L6r.A1B(2024, 5, 24);
        Date dateA1B39 = AbstractC44812L6r.A1B(2024, 11, 15);
        A0L = new MJG(AbstractC47636Mlf.A0H, null, MI6.MAA_FB4A_CREDENTIAL_MANAGER_HOLDOUT_UNIVERSE, "MAA_FB4A_CREDENTIAL_MANAGER_HOLDOUT", "maa_fb4a_credential_manager_holdout", dateA1B38, dateA1B39, new String[]{"control", "holdout"}, 24, 100, 2);
        Date dateA1B40 = AbstractC44812L6r.A1B(2025, 7, 20);
        Date dateA1B41 = AbstractC44812L6r.A1B(2025, 8, 30);
        A0Q = new MJG(AbstractC47636Mlf.A0L, null, null, "MAA_M4A_CLOUD_NONCE_TIMEOUT_FIX_HOLDOUT", "maa_m4a_cloud_nonce_timeout_fix_holdout", dateA1B40, dateA1B41, new String[]{"control", "holdout"}, 25, MapboxConstants.ANIMATION_DURATION, 2);
        Date dateA1B42 = AbstractC44812L6r.A1B(2024, 7, 5);
        Date dateA1B43 = AbstractC44812L6r.A1B(2024, 11, 15);
        A0R = new MJG(AbstractC47636Mlf.A0M, null, MI6.MAA_M4A_CREDENTIAL_MANAGER_HOLDOUT_UNIVERSE, "MAA_M4A_CREDENTIAL_MANAGER_HOLDOUT", "maa_m4a_credential_manager_holdout", dateA1B42, dateA1B43, new String[]{"control", "holdout"}, 26, 100, 2);
        Date dateA1B44 = AbstractC44812L6r.A1B(2025, 7, 25);
        Date dateA1B45 = AbstractC44812L6r.A1B(2025, 8, 25);
        A01 = new MJG(AbstractC47636Mlf.A00, null, MI6.CATS_FB4A_MACHINE_ID_UNIVERSE_V3, "CATS_FB4A_ENABLE_MACHINE_ID_RESTORE_FROM_BLOCK_STORE_V3", "cats_fb4a_enable_machine_id_restore_from_block_store_v3", dateA1B44, dateA1B45, new String[]{"control", "test"}, 27, 500, 2);
        Date dateA1B46 = AbstractC44812L6r.A1B(2025, 7, 20);
        Date dateA1B47 = AbstractC44812L6r.A1B(2025, 9, 29);
        A0H = new MJG(AbstractC47636Mlf.A0C, null, MI6.FB4A_ZERO_CLIENT_ID_UNIVERSE, "FB4A_ZERO_NATIVE_LOGGED_OUT_GATEWAY_REWRITE_RULES_V2", "fb4a_zero_native_logged_out_gateway_rewrite_rules_v2", dateA1B46, dateA1B47, new String[]{"control", "gateway_fix"}, 28, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS, 2);
        Date dateA1B48 = AbstractC44812L6r.A1B(2025, 9, 12);
        Date dateA1B49 = AbstractC44812L6r.A1B(2025, 11, 25);
        A0I = new MJG(AbstractC47636Mlf.A0D, null, MI6.FB4A_ZERO_REWRITE_RULE_TRIGER_CLIENT_ID_UNIVERSE_V1, "FB4A_ZERO_NATIVE_LOGGED_OUT_REWRITE_RULES_TRIGGER_SETTINGS_EXPOSURE_POINT_V1", "fb4a_zero_native_logged_out_rewrite_rules_trigger_settings_exposure_point_v1", dateA1B48, dateA1B49, new String[]{"control", "logout_complete_trigger", "logout_complete_trigger_fix", "logout_complete_trigger_fix_exclude_switcher"}, 29, 2000, 4);
        Date dateA1B50 = AbstractC44812L6r.A1B(2025, 9, 1);
        Date dateA1B51 = AbstractC44812L6r.A1B(2025, 11, 1);
        A0K = new MJG(AbstractC47636Mlf.A02, null, MI6.MAA_FB4A_AUTO_LOGIN_INTERSTITIAL_UNIVERSE, "MAA_FB4A_AUTO_LOGIN_INTERSTITIAL_V1", "fb_android_auto_login_interstitial_experiment_v4", dateA1B50, dateA1B51, new String[]{"fb_android_auto_login_interstitial_experiment_control_v4", "fb_android_auto_login_interstitial_experiment_recursive_interstitial_v4", "fb_android_auto_login_interstitial_experiment_nonrecursive_interstitial_v4"}, 30, 500, 3);
        Date dateA1B52 = AbstractC44812L6r.A1B(2025, 9, 1);
        Date dateA1B53 = AbstractC44812L6r.A1B(2025, 11, 1);
        A0P = new MJG(AbstractC47636Mlf.A0K, null, MI6.MAA_M4A_AUTO_LOGIN_INTERSTITIAL_UNIVERSE, "MAA_M4A_AUTO_LOGIN_INTERSTITIAL_V1", "msgr_android_auto_login_interstitial_experiment_v4", dateA1B52, dateA1B53, new String[]{"msgr_android_auto_login_interstitial_experiment_control_v4", "msgr_android_auto_login_interstitial_experiment_recursive_interstitial_v4", "msgr_android_auto_login_interstitial_experiment_nonrecursive_interstitial_v4"}, 31, 500, 3);
        Date dateA1B54 = AbstractC44812L6r.A1B(2025, 8, 24);
        Date dateA1B55 = AbstractC44812L6r.A1B(2025, 11, 24);
        A0S = new MJG(AbstractC47636Mlf.A0E, null, MI6.MAA_M4A_FALLBACK_GRAPHQL_TIMEOUT_UNIVERSE, "MAA_M4A_FALLBACK_GRAPHQL_TIMEOUT_V1", "maa_m4a_fallback_graphql_timeout_v1", dateA1B54, dateA1B55, new String[]{"maa_m4a_fallback_graphql_timeout_v1_control", "maa_m4a_fallback_graphql_timeout_v1_test"}, 32, 500, 2);
        Date dateA1B56 = AbstractC44812L6r.A1B(2025, 9, 7);
        Date dateA1B57 = AbstractC44812L6r.A1B(2025, 11, 24);
        A0M = new MJG(AbstractC47636Mlf.A04, null, MI6.MAA_FB4A_FALLBACK_GRAPHQL_TIMEOUT_UNIVERSE, "MAA_FB4A_FALLBACK_GRAPHQL_TIMEOUT_V1", "maa_fb4a_fallback_graphql_timeout_v1", dateA1B56, dateA1B57, new String[]{"maa_fb4a_fallback_graphql_timeout_v1_control", "maa_fb4a_fallback_graphql_timeout_v1_test"}, 33, 500, 2);
        Date dateA1B58 = AbstractC44812L6r.A1B(2025, 9, 22);
        Date dateA1B59 = AbstractC44812L6r.A1B(2025, 11, 30);
        MJG mjg = new MJG(AbstractC47636Mlf.A0G, null, MI6.MAA_M4A_SWITCHER_REMOVE_ONE_TAP_DIALOG_UNIVERSE, "MAA_M4A_SWITCHER_REMOVE_ONE_TAP_DIALOG", "maa_m4a_switcher_remove_one_tap_dialog", dateA1B58, dateA1B59, new String[]{"maa_m4a_switcher_remove_one_tap_dialog_control", "maa_m4a_switcher_remove_one_tap_dialog_test"}, 34, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 2);
        A0U = mjg;
        MJG[] mjgArr = new MJG[35];
        System.arraycopy(new MJG[]{A0B, A0C, A0D, A0E, A0F, A0G, A0Y, A0W, A0Z, A02, A04, A05, A0V, A0X, A09, A0N, A0T, A06, A08, A0A, A07, A03, A0O, A0J, A0L, A0Q, A0R}, 0, mjgArr, 0, 27);
        System.arraycopy(new MJG[]{A01, A0H, A0I, A0K, A0P, A0S, A0M, mjg}, 0, mjgArr, 27, 8);
        A00 = mjgArr;
    }

    public MJG(C28471Ev c28471Ev, C28471Ev c28471Ev2, MI6 mi6, String str, String str2, Date date, Date date2, String[] strArr, int i, int i2, int i3) {
        super(str, i);
        if (i3 * i2 > 10000) {
            throw AnonymousClass001.A0L("Too many segment allocated in experiment");
        }
        if (strArr.length != i3) {
            throw AnonymousClass001.A0L("Group names/count mismatched");
        }
        this.name = str2;
        this.startDate = date;
        this.endDate = date2;
        this.mConditionalFilter = null;
        this.killSwitchMC = c28471Ev;
        this.launchSwitchMC = c28471Ev2;
        this.universe = mi6;
        this.groupSize = (date == null || date2 == null) ? 0 : i2;
        this.groupCount = i3;
        this.groupNames = strArr;
    }

    public static MJG valueOf(String str) {
        return (MJG) Enum.valueOf(MJG.class, str);
    }

    @NeverInline
    public static MJG[] values() {
        return (MJG[]) A00.clone();
    }

    @NeverInline
    public String A00(int i) {
        return (i < 0 || i >= this.groupCount) ? "not_in_experiment" : this.groupNames[i];
    }
}
