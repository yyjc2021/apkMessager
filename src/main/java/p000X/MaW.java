package p000X;

/* loaded from: classes9.dex */
public abstract class MaW {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "password";
            case 2:
                return "transient_token";
            case 3:
                return "work_account_password";
            case 4:
                return "work_sso_nonce";
            case 5:
                return "personal_account_password_with_work_username";
            case 6:
                return "work_registration_autologin_nonce";
            case 7:
                return "work_frontline_handshake_nonce";
            case 8:
                return "device_based_login_password";
            case 9:
                return "instagram_account_based_messenger_login";
            case 10:
                return "instagram_password_messenger_login";
            case 11:
                return "instagram_account_based_facebook_login";
            case 12:
                return "bonfire_account_switch";
            case 13:
                return "bonfire_only_username_password";
            case 14:
                return "bonfire_instagram_token";
            case 15:
                return "bonfire_instagram_username_password";
            case 16:
                return "kototoro_fb_token";
            case 17:
                return "kototoro_ig_token";
            case 18:
                return "kototoro_fb_username_password";
            case 19:
                return "fb4a_login_via_browser_upsell_nonce";
            case 20:
                return "recover_skip_password_nonce_login";
            case 21:
                return "ar_cuid_password_login";
            case 22:
                return "assistive_login";
            case 23:
                return "password_identifier";
            case 24:
                return "appmanager_stub_login";
            case 25:
                return "two_factor";
            case 26:
                return "browser_to_native_app_sso";
            case 27:
                return "rooms_guest";
            case 28:
                return "aloha_fb_password_login";
            case 29:
                return "aloha_two_factor";
            case 30:
                return "aloha_transient_token";
            case 31:
                return null;
            default:
                return "app_registration_login_nonce";
        }
    }
}
