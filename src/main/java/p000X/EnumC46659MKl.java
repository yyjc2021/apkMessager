package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.MKl */
/* loaded from: classes9.dex */
public final class EnumC46659MKl extends Enum implements AnonymousClass088 {
    public static final /* synthetic */ EnumC46659MKl[] A00;
    public static final EnumC46659MKl A01;
    public static final EnumC46659MKl A02;
    public final String mValue;

    static {
        EnumC46659MKl enumC46659MKlA00 = A00("ACCOUNT_RECOVERY", "account_recovery", 0);
        EnumC46659MKl enumC46659MKlA002 = A00("ACTIVITY_FEED", "activity_feed", 1);
        EnumC46659MKl enumC46659MKlA003 = A00("APP_SHORTCUT", "app_shortcut", 2);
        EnumC46659MKl enumC46659MKlA004 = A00("AUTO_LOGIN_TOAST", "auto_login_toast", 3);
        EnumC46659MKl enumC46659MKlA005 = A00("BOOKMARK", "bookmark", 4);
        EnumC46659MKl enumC46659MKlA006 = A00("BUSINESS_INBOX_IN_MESSENGER", "business_inbox_in_messenger", 5);
        EnumC46659MKl enumC46659MKlA007 = A00("DIRECT_INBOX", "direct_inbox", 6);
        EnumC46659MKl enumC46659MKlA008 = A00("EDITS_COMPOSER_SELECTOR", "edits_composer_selector", 7);
        EnumC46659MKl enumC46659MKlA009 = A00("GROUP", "group", 8);
        EnumC46659MKl enumC46659MKlA0010 = A00("GROUP_FLYOUT", "group_flyout", 9);
        EnumC46659MKl enumC46659MKlA0011 = A00("GROUP_FULL_SCREEN_COMPOSER", "group_full_screen_composer", 10);
        EnumC46659MKl enumC46659MKlA0012 = A00("GROUP_GYSJ", "group_gysj", 11);
        EnumC46659MKl enumC46659MKlA0013 = A00("GROUP_INLINE_COMMENT_COMPOSER", "group_inline_comment_composer", 12);
        EnumC46659MKl enumC46659MKlA0014 = A00("GROUP_JOIN_BUTTON", "group_join_button", 13);
        EnumC46659MKl enumC46659MKlA0015 = A00("GROUP_JOINED_BS", "group_joined_bs", 14);
        EnumC46659MKl enumC46659MKlA0016 = A00("GROUP_MALL_INLINE_COMPOSER", "group_mall_inline_composer", 15);
        EnumC46659MKl enumC46659MKlA0017 = A00("GROUP_MALL_TERTIARY_CTA", "group_mall_tertiary_cta", 16);
        EnumC46659MKl enumC46659MKlA0018 = A00("GROUP_SEARCH", "group_search", 17);
        EnumC46659MKl enumC46659MKlA0019 = A00("HAMBURGER_MENU", "hamburger_menu", 18);
        EnumC46659MKl enumC46659MKlA0020 = A00("HORIZONTAL_SWITCH", "horizontal_switch", 19);
        EnumC46659MKl enumC46659MKlA0021 = A00("IA_DRAWER", "ia_drawer", 20);
        A01 = enumC46659MKlA0021;
        EnumC46659MKl enumC46659MKlA0022 = A00("IA_DRAWER_BUTTON_LONG_PRESS", "ia_drawer_button_long_press", 21);
        EnumC46659MKl enumC46659MKlA0023 = A00("LOGOUT", "logout", 22);
        EnumC46659MKl enumC46659MKlA0024 = A00("LOGOUT_ALL_ACCOUNTS", "logout_all_accounts", 23);
        EnumC46659MKl enumC46659MKlA0025 = A00("MINI_SWITCHER_SELECT", "mini_switcher_select", 24);
        EnumC46659MKl enumC46659MKlA0026 = A00("NAVBAR", "navbar", 25);
        EnumC46659MKl enumC46659MKlA0027 = A00("NEW_ACCOUNT_CREATED", "new_account_created", 26);
        EnumC46659MKl enumC46659MKlA0028 = A00("NOTIFICATION_FEED", "notification_feed", 27);
        EnumC46659MKl enumC46659MKlA0029 = A00("NT_FAST_SWITCH", "nt_fast_switch", 28);
        EnumC46659MKl enumC46659MKlA0030 = A00("NT_FBLITE_FAST_SWITCH", "nt_fblite_fast_switch", 29);
        EnumC46659MKl enumC46659MKlA0031 = A00("PERMISSIONS_ACCEPT_INVITE", "permissions_accept_invite", 30);
        EnumC46659MKl enumC46659MKlA0032 = A00("POST_PERMALINK_COMMENT_COMPOSER", "post_permalink_comment_composer", 31);
        EnumC46659MKl enumC46659MKlA0033 = A00("PROFESSIONAL_ACCOUNT_ONBOARDING_CHECKLIST", "professional_account_onboarding_checklist", 32);
        EnumC46659MKl enumC46659MKlA0034 = A00("PROFILE", "profile", 33);
        EnumC46659MKl enumC46659MKlA0035 = A00("PROFILE_HEADER", "profile_header", 34);
        EnumC46659MKl enumC46659MKlA0036 = A00("PROFILE_TITLE", "profile_title", 35);
        EnumC46659MKl enumC46659MKlA0037 = A00("PROFILE_TITLE_AP", "profile_title_ap", 36);
        EnumC46659MKl enumC46659MKlA0038 = A00("PROFILE_TITLE_SELF", "profile_title_self", 37);
        EnumC46659MKl enumC46659MKlA0039 = A00("SETTINGS", "settings", 38);
        A02 = enumC46659MKlA0039;
        EnumC46659MKl[] enumC46659MKlArr = new EnumC46659MKl[51];
        System.arraycopy(new EnumC46659MKl[]{enumC46659MKlA0028, enumC46659MKlA0029, enumC46659MKlA0030, enumC46659MKlA0031, enumC46659MKlA0032, enumC46659MKlA0033, enumC46659MKlA0034, enumC46659MKlA0035, enumC46659MKlA0036, enumC46659MKlA0037, enumC46659MKlA0038, enumC46659MKlA0039, A00("SHORTCUT", "shortcut", 39), A00("SHOUTOUT_TO_BUSINESS", "shoutout_to_business", 40), A00("SNACK_BAR", "snack_bar", 41), A00("TAB_BAR_DOUBLE_TAP", "tab_bar_double_tap", 42), A00("TAB_BAR_DOUBLE_TAP_NO_ACCOUNT_SWITCH", "tab_bar_double_tap_no_account_switch", 43), A00("TAB_BAR_LONG_PRESS", "tab_bar_long_press", 44), A00("TOAST", "toast", 45), A00("TOAST_ACTIVE_PROFILE", "toast_active_profile", 46), A00("TOAST_UNDO_SWITCH", "toast_undo_switch", 47), A00("TOP_RIGHT_CORNER_PROFILE_LONG_PRESS", "top_right_corner_profile_long_press", 48), A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 49), A00("UNKNOWN_NT_ACTION", "unknown_nt_action", 50)}, C18O.A1X(new EnumC46659MKl[]{enumC46659MKlA00, enumC46659MKlA002, enumC46659MKlA003, enumC46659MKlA004, enumC46659MKlA005, enumC46659MKlA006, enumC46659MKlA007, enumC46659MKlA008, enumC46659MKlA009, enumC46659MKlA0010, enumC46659MKlA0011, enumC46659MKlA0012, enumC46659MKlA0013, enumC46659MKlA0014, enumC46659MKlA0015, enumC46659MKlA0016, enumC46659MKlA0017, enumC46659MKlA0018, enumC46659MKlA0019, enumC46659MKlA0020, enumC46659MKlA0021, enumC46659MKlA0022, enumC46659MKlA0023, enumC46659MKlA0024, enumC46659MKlA0025, enumC46659MKlA0026, enumC46659MKlA0027}, enumC46659MKlArr) ? 1 : 0, enumC46659MKlArr, 27, 24);
        A00 = enumC46659MKlArr;
    }

    public EnumC46659MKl(String str, int i, String str2) {
        super(str, i);
        this.mValue = str2;
    }

    public static EnumC46659MKl A00(String str, String str2, int i) {
        return new EnumC46659MKl(str, i, str2);
    }

    public static EnumC46659MKl valueOf(String str) {
        return (EnumC46659MKl) Enum.valueOf(EnumC46659MKl.class, str);
    }

    public static EnumC46659MKl[] values() {
        return (EnumC46659MKl[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
