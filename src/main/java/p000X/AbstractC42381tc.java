package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42381tc {
    public static final Set A00;

    static {
        String[] strArr = new String[206];
        System.arraycopy(new String[]{"", "auto_messenger_banner", "auto_messenger_block_tabs", "auto_messenger_do_not_bypass_interstitial", "auto_messenger_switch_to_paid_dialog", "auto_messenger_nux", "auto_messenger_setting", "auto_messenger_placeholders_texts", "semi_auto_messenger_nux_content", "semi_auto_messenger_bottomsheet_content", "semi_auto_messenger_setting", "promo_banner", "zero_state", "url_interstitial", "image_search_interstitial", "timeline_interstitial", "map_interstitial", "voip_interstitial", "location_interstitial", "native_optin_interstitial", "native_url_interstitial", "ussd_upsell", "dialog_when_leaving_app", "checkin_interstitial", "buy_confirm_interstitial", "optin_group_interstitial", "upsell_use_data_or_stay_free_screen"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"optout_upgrade_dialog_interstitial", "disable_dialtone_on_confirm", "upload_video_interstitial", "play_video_interstitial", "disable_video_autoplay", "disable_video_player_scrubber", "save_video_interstitial", "upload_audio_interstitial", "play_audio_interstitial", "upload_attachment_interstitial", "download_attachment_interstitial", "download_mms_interstitial", "send_sticker_interstitial", "send_media_file_interstitial", "send_message_interstitial", "go_live_video_interstitial", "zero_rated_interstitial", "sms_thread_interstitial", "dialtone_optin", "blurred_photos", "photo_dialtone", "dialtone_faceweb_interstitial", "manual_switcher_mode", "dialtone_sticky_mode", "dialtone_toggle_nux", "dialtone_optout_reminder", "switch_to_dialtone_mode"}, 0, strArr, 27, 27);
        System.arraycopy(new String[]{"dialtone_toggle_bookmark", "flex_plus", "video_screencap", "data_saving_mode", "dialtone_photo_interstitial", "dialtone_video_interstitial", "dialtone_toggle_interstitial", "dialtone_show_interstitial_with_cap", "instant_article_setting", "loyalty_topup", "paid_video_preview", "free_messenger_setting", "free_messenger_admin_message", "free_messenger_gif_interstitial", "free_messenger_nux", "free_messenger_nux_optin", "messenger_photo_size_limit", "free_messenger_my_day_interstitial", "free_messenger_sending_free_tooltip", "free_messenger_rtc_interstitial", "free_messenger_features_banner", "free_messenger_gif_placeholder", "free_messenger_video_placeholder", "free_messenger_paid_photo", "free_messenger_open_camera_interstitial", "free_messenger_send_video_interstitial", "messenger_meta_ai_voice_interstitial"}, 0, strArr, 54, 27);
        System.arraycopy(new String[]{"messenger_ugc_ai_voice_interstitial", "semi_free_messenger_nux", "semi_free_messenger_nux_optin", "semi_free_messenger_setting", "semi_free_messenger_placeholder", "semi_free_messenger_admin_text", "semi_free_messenger_received_interstitial", "semi_free_messenger_send_gifs_interstitial", "semi_free_messenger_open_camera_interstitial", "messenger_dialtone_payments_interstitial", "messenger_dialtone_location_interstitial", "messenger_enable_dialtone_on_cold_start", "upsell_dont_warn_again", "upsell_dont_warn_again_checkbox_checked", "open_carrier_portal_from_placeholder", "free_data_persistent_notification", "iorg_external_url", "fbs_open_platform", "fbs_system_notifications", "fbs_content-notifications", "zero_balance_detection", "zero_balance_auto_switch", "autoflex_placeholder", "carrier_signal_ping", "autoflex_enable_upsell", "autoflex_free_to_paid_interstitial", "autoflex_banner"}, 0, strArr, 81, 27);
        System.arraycopy(new String[]{"autoflex_paid_to_free_interstitial", "autoflex_upgrade_disable_detection", "autoflex_new_res_optin", "external_zbd", "open_monetization_banner", "enable_timeout_detection", "enable_redirect_detection", "flex_to_autoflex_transition_nux", "autoflex_jumpstart_nux", "product_flex", "product_autoflex", "new_res_expiration_notice", "messenger_hide_ads", "zero_cms_read_for_fb4a", "zero_camera_stories_block_prefetch", "stories_interstitial", "reels_interstitial", "block_camera_effect", "zero_whitelist_story_rectangular_thumbnail", "block_rtc_live", "instant_games_interstitial", "zero_gql_rewrite_whitelist", "zero_fup_interstitial", "native_template_upgrade_dialog", "native_template_dialtone_nux", "enable_logged_in_headers", "zero_carrier_page"}, 0, strArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new String[]{"zero_carrier_page_by_screen_resolver", "zero_carrier_page_hide_banner", "carrier_page_upsell", "check_status_update_content", "special_pricing_free_photo_banner", "special_pricing_free_photo_video_banner", "free_messenger_rooms_interstitial", "special_pricing_interstitial_suppression", "messenger_zero_balance_detection_upsell", "flex_zero_balance_detection_interstitial", "freemium_models_banner", "freemium_models_fup_banner", "zorp_paid_mode_banner", "freemium_fup_interstitial", "freemium_non_dismissible_fup_interstitial", "freemium_models_banner_tooltip", "freemium_models_at_zero_upsell_interstitial_text", "freemium_models", "freemium_models_at_zero", "freemium_models_out_of_data_bonus", "freemium_models_free_to_paid_transition_interstitial", "zorp_new_res_banner_bottom_sheet", "block_all_ads", "rewrite_all_photos", "messenger_photo_placeholder", "messenger_video_placeholder", "messenger_gif_placeholder"}, 0, strArr, 135, 27);
        System.arraycopy(new String[]{"messenger_novi_interstitial", "zero_messaging_stickers_placeholder", "messenger_reels_video_preview_placeholder", "product_auto_messenger", "product_semi_auto_messenger", "product_free_messenger", "product_semi_free_messenger", "autoflex_to_olympus_transition_nux", "flex_to_olympus_transition_nux", "transition_to_zorp_flex_nux", "zorp_flex_to_flex_transition_nux", "zorp_res_user", "wifi_banner", "stories_video_preview", "reels_video_preview", "show_transition_intersitial", "transition_out_from_olympus_nux_to_flex", "transition_out_from_olympus_nux_to_auto_flex", "zorp_to_new_res_transition", "new_res_to_zorp_transition", "show_transition_screen", "low_res_photos_on_zb", "fup_traffic_light", "autoflex_paid_mode_banner", "autoflex_paid_mode_banner_b4o", "monetization_promotion_new_loans", "flex_optout_nux"}, 0, strArr, 162, 27);
        System.arraycopy(new String[]{"free_messenger_optout_nux", "ppu_upgrade", "ppu_upgrade_banner", "prepaid_to_postpaid_upgrade_banner", "carrier_notification", "carrier_notification_low_balance", "carrier_notification_near_expiry", "carrier_notification_sim_topup", "zero_balance_detection_reminder", "lazy_exposure_test_with_feature_check", "messenger_settings_screen", "banner_notifications", "banner_touch_target_expansion", "block_photos_download_from_album", "transition_from_f_af_to_videos_in_zorp", "show_videos_in_basic_mode", "freels_lowest_video_quality"}, 0, strArr, 189, 17);
        A00 = new HashSet(Arrays.asList(strArr));
    }

    public static ImmutableSet A00(Iterable iterable) {
        if (iterable == null) {
            return RegularImmutableSet.A05;
        }
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            hashSet.add(A01((String) it.next()));
        }
        return ImmutableSet.A08(hashSet);
    }

    public static String A01(String str) {
        return (str == null || !A00.contains(str)) ? "" : str;
    }
}
