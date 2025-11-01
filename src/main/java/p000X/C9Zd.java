package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Zd, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Zd implements AnonymousClass088 {
    public static final /* synthetic */ C9Zd[] A00;
    public static final C9Zd A01;
    public static final C9Zd A02;
    public static final C9Zd A03;
    public static final C9Zd A04;
    public static final C9Zd A05;
    public final String mValue;

    static {
        C9Zd c9ZdA00 = A00("ACCOUNT_VIEW_CLOSED", "account_view_closed", 0);
        C9Zd c9ZdA002 = A00("ACCOUNTS_ADDED", "accounts_added", 1);
        C9Zd c9ZdA003 = A00("DISABLE_SSO_CONNECTION_ATTEMPTED", "disable_sso_connection_attempted", 2);
        C9Zd c9ZdA004 = A00("DISABLE_SSO_CONNECTION_FAILURE", "disable_sso_connection_failure", 3);
        C9Zd c9ZdA005 = A00("DISABLE_SSO_CONNECTION_SUCCESS", "disable_sso_connection_success", 4);
        C9Zd c9ZdA006 = A00("ENABLE_ALL_SSO_CONNECTIONS_OFF_FAILURE", "enable_all_sso_connections_off_failure", 5);
        C9Zd c9ZdA007 = A00("ENABLE_ALL_SSO_CONNECTIONS_OFF_SUCCESS", "enable_all_sso_connections_off_success", 6);
        C9Zd c9ZdA008 = A00("ENABLE_ALL_SSO_CONNECTIONS_ON_FAILURE", "enable_all_sso_connections_on_failure", 7);
        C9Zd c9ZdA009 = A00("ENABLE_ALL_SSO_CONNECTIONS_ON_SUCCESS", "enable_all_sso_connections_on_success", 8);
        C9Zd c9ZdA0010 = A00("ENABLE_SSO_CONNECTION_ATTEMPTED", "enable_sso_connection_attempted", 9);
        C9Zd c9ZdA0011 = A00("ENABLE_SSO_CONNECTION_FAILURE", "enable_sso_connection_failure", 10);
        C9Zd c9ZdA0012 = A00("ENABLE_SSO_CONNECTION_SUCCESS", "enable_sso_connection_success", 11);
        C9Zd c9ZdA0013 = A00("FILTERED_ACCOUNTS_FLOW_NUX_VIEW", "filtered_accounts_flow_nux_view", 12);
        C9Zd c9ZdA0014 = A00("FILTERED_ACCOUNTS_FLOW_SSO_OFF_BUTTON_TAPPED", "filtered_accounts_flow_sso_off_button_tapped", 13);
        C9Zd c9ZdA0015 = A00("FILTERED_ACCOUNTS_FLOW_SSO_ON_BUTTON_TAPPED", "filtered_accounts_flow_sso_on_button_tapped", 14);
        C9Zd c9ZdA0016 = A00("MANAGE_LOGINS_CLICK_ATTEMPTED", "manage_logins_click_attempted", 15);
        C9Zd c9ZdA0017 = A00("SEE_LOGGED_IN_SESSIONS_TAPPED", "see_logged_in_sessions_tapped", 16);
        C9Zd c9ZdA0018 = A00("SET_STATE_ENABLE_ALL_SSO_CONNECTIONS_OFF_FAILURE", "set_state_enable_all_sso_connections_off_failure", 17);
        C9Zd c9ZdA0019 = A00("SET_STATE_ENABLE_ALL_SSO_CONNECTIONS_OFF_SUCCESS", "set_state_enable_all_sso_connections_off_success", 18);
        C9Zd c9ZdA0020 = A00("SET_STATE_ENABLE_ALL_SSO_CONNECTIONS_ON_FAILURE", "set_state_enable_all_sso_connections_on_failure", 19);
        C9Zd c9ZdA0021 = A00("SET_STATE_ENABLE_ALL_SSO_CONNECTIONS_ON_SUCCESS", "set_state_enable_all_sso_connections_on_success", 20);
        C9Zd c9ZdA0022 = A00("SETTINGS_ACTIVITY_CLICK", "settings_activity_click", 21);
        C9Zd c9ZdA0023 = A00("SETTINGS_ACTIVITY_VIEW", "settings_activity_view", 22);
        C9Zd c9ZdA0024 = A00("SHARE_ALL_LOGINS_CLICK_ATTEMPTED", "share_all_logins_click_attempted", 23);
        C9Zd c9ZdA0025 = A00("SSO_HOME_SCREEN", "sso_home_screen", 24);
        C9Zd c9ZdA0026 = A00("TOGGLE_SSO_ACCOUNT_PAIRS_SCREEN", "toggle_sso_account_pairs_screen", 25);
        C9Zd c9ZdA0027 = A00("WAFFLE_NTA_ELIGIBLE_SSO_INELIGIBLE", "waffle_nta_eligible_sso_ineligible", 26);
        C9Zd c9ZdA0028 = A00("WAFFLE_NTA_INELIGIBLE_SSO_ELIGIBLE", "waffle_nta_ineligible_sso_eligible", 27);
        C9Zd c9ZdA0029 = A00("WAFFLE_NTA_INELIGIBLE_SSO_INELIGIBLE", "waffle_nta_ineligible_sso_ineligible", 28);
        C9Zd c9ZdA0030 = A00("WAFFLE_NTA_SSO_ELIGIBILITY_ERROR", "waffle_nta_sso_eligibility_error", 29);
        C9Zd c9ZdA0031 = A00("WAFFLE_PROFILE_FETCH_ATTEMPT", "waffle_profile_fetch_attempt", 30);
        C9Zd c9ZdA0032 = A00("WAFFLE_PROFILE_FETCH_FAILURE", "waffle_profile_fetch_failure", 31);
        C9Zd c9ZdA0033 = A00("WAFFLE_PROFILE_FETCH_INTEGRITY_CHECK_ATTEMPT", "waffle_profile_fetch_integrity_check_attempt", 32);
        C9Zd c9ZdA0034 = A00("WAFFLE_PROFILE_FETCH_INTEGRITY_CHECK_PASS", "waffle_profile_fetch_integrity_check_pass", 33);
        C9Zd c9ZdA0035 = A00("WAFFLE_PROFILE_FETCH_SUCCESS", "waffle_profile_fetch_success", 34);
        C9Zd c9ZdA0036 = A00("WAFFLE_SSO_NTA_ELIGIBILITY_FETCH_ATTEMPT", "waffle_sso_nta_eligibility_fetch_attempt", 35);
        A01 = c9ZdA0036;
        C9Zd c9ZdA0037 = A00("WAFFLE_SSO_NTA_ELIGIBILITY_FETCH_ERROR", "waffle_sso_nta_eligibility_fetch_error", 36);
        C9Zd c9ZdA0038 = A00("WAFFLE_SSO_NTA_ELIGIBILITY_FETCH_SUCCESS", "waffle_sso_nta_eligibility_fetch_success", 37);
        A02 = c9ZdA0038;
        C9Zd c9ZdA0039 = A00("WAFFLE_SSO_NTA_ELIGIBILITY_WRITE_ATTEMPT", "waffle_sso_nta_eligibility_write_attempt", 38);
        A03 = c9ZdA0039;
        C9Zd c9ZdA0040 = A00("WAFFLE_SSO_NTA_ELIGIBILITY_WRITE_ERROR", "waffle_sso_nta_eligibility_write_error", 39);
        A04 = c9ZdA0040;
        C9Zd c9ZdA0041 = A00("WAFFLE_SSO_NTA_ELIGIBILITY_WRITE_SUCCESS", "waffle_sso_nta_eligibility_write_success", 40);
        A05 = c9ZdA0041;
        C9Zd[] c9ZdArr = new C9Zd[41];
        System.arraycopy(new C9Zd[]{c9ZdA0028, c9ZdA0029, c9ZdA0030, c9ZdA0031, c9ZdA0032, c9ZdA0033, c9ZdA0034, c9ZdA0035, c9ZdA0036, c9ZdA0037, c9ZdA0038, c9ZdA0039, c9ZdA0040, c9ZdA0041}, C18O.A1X(new C9Zd[]{c9ZdA00, c9ZdA002, c9ZdA003, c9ZdA004, c9ZdA005, c9ZdA006, c9ZdA007, c9ZdA008, c9ZdA009, c9ZdA0010, c9ZdA0011, c9ZdA0012, c9ZdA0013, c9ZdA0014, c9ZdA0015, c9ZdA0016, c9ZdA0017, c9ZdA0018, c9ZdA0019, c9ZdA0020, c9ZdA0021, c9ZdA0022, c9ZdA0023, c9ZdA0024, c9ZdA0025, c9ZdA0026, c9ZdA0027}, c9ZdArr) ? 1 : 0, c9ZdArr, 27, 14);
        A00 = c9ZdArr;
    }

    public C9Zd(String str, int i, String str2) {
        this.mValue = str2;
    }

    public static C9Zd A00(String str, String str2, int i) {
        return new C9Zd(str, i, str2);
    }

    public static C9Zd valueOf(String str) {
        return (C9Zd) Enum.valueOf(C9Zd.class, str);
    }

    public static C9Zd[] values() {
        return (C9Zd[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
