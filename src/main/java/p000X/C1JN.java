package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;

/* renamed from: X.1JN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1JN {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0397 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03d6 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03d9 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009 A[PHI: r1
      0x0009: PHI (r1v2 int) = (r1v0 int), (r1v0 int), (r1v0 int), (r1v0 int), (r1v0 int), (r1v1 int), (r1v0 int) binds: [B:3:0x0006, B:239:0x039e, B:198:0x0323, B:160:0x028f, B:149:0x0263, B:242:0x03a4, B:6:0x0010] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(String str) {
        String strA00;
        String str2;
        char c;
        String strA002;
        int i = -1;
        switch (str.hashCode()) {
            case -2130627552:
                strA002 = "avatars_core_experience_avatar_switch";
                return str.equals(strA002) ? -1 : 1;
            case -2130255657:
                strA002 = "ai_image_interaction";
                if (str.equals(strA002)) {
                }
                break;
            case -2105447083:
                strA002 = "avatars_core_experience_delete_dialog_submit";
                if (str.equals(strA002)) {
                }
                break;
            case -2080000587:
                strA002 = "avatars_core_experience_avatar_update";
                if (str.equals(strA002)) {
                }
                break;
            case -2075801065:
                strA002 = "android_deepdata_collection";
                if (str.equals(strA002)) {
                }
                break;
            case -2060635925:
                strA002 = "audio_pipeline";
                if (str.equals(strA002)) {
                }
                break;
            case -2057673459:
                if (str.equals("android_mgeoapi_module_use")) {
                    c = 6;
                    i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    switch (c) {
                        case 6:
                        case '\u0092':
                        case '\u00dc':
                            break;
                        case 14:
                        case '\u00d6':
                            return 100;
                        case '\u00c2':
                        case '\u00ce':
                            return 2000;
                    }
                }
                return i;
            case -2056722915:
                strA002 = "audio_clips_show_composer";
                if (str.equals(strA002)) {
                }
                break;
            case -2030842952:
                strA002 = "avatars_core_experience_unlockables_collection_quest_exit";
                if (str.equals(strA002)) {
                }
                break;
            case -1984215440:
                strA002 = "ai_agent_link_posted_on_fb";
                if (str.equals(strA002)) {
                }
                break;
            case -1914093209:
                strA002 = "avatar_stickers_measurement_e2ee_suggested_sticker_tray_send";
                if (str.equals(strA002)) {
                }
                break;
            case -1897540195:
                strA002 = "avatars_core_experience_sticker_tray_view_avatar_button_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1896061775:
                strA002 = "avatar_stickers_measurement_e2ee_star_tab_tray_launch";
                if (str.equals(strA002)) {
                }
                break;
            case -1879266350:
                strA002 = "avatars_core_experience_tab_view_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1874842680:
                strA00 = "armadillo_client_agg_metric";
                return str.equals(strA00) ? -1 : 100;
            case -1873434556:
                strA002 = "avatars_core_experience_color_picker_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1849505356:
                strA002 = AbstractC50862Ofx.A00(194);
                if (str.equals(strA002)) {
                }
                break;
            case -1836532722:
                strA002 = "audio_pipeline_start";
                if (str.equals(strA002)) {
                }
                break;
            case -1830047978:
                strA002 = "android_cold_start_experiments_writer_sync";
                if (str.equals(strA002)) {
                }
                break;
            case -1808180243:
                strA002 = "avatar_stickers_measurement_e2ee_typeahead_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1806943148:
                strA002 = "audio_clips_recording_preview_open";
                if (str.equals(strA002)) {
                }
                break;
            case -1806917314:
                strA002 = "audio_clips_recording_preview_play";
                if (str.equals(strA002)) {
                }
                break;
            case -1767084499:
                strA002 = "avatar_stickers_measurement_see_all_unlockables_avatar_sticker_tray_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1753243730:
                strA002 = "armadillo_cutover_client";
                if (str.equals(strA002)) {
                }
                break;
            case -1701924391:
                strA002 = "android_threads";
                if (str.equals(strA002)) {
                }
                break;
            case -1700077524:
                strA002 = "avatars_core_experience_exit_confirmation_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1699467401:
                strA002 = "avatars_core_experience_avatar_look_viewer_exit";
                if (str.equals(strA002)) {
                }
                break;
            case -1699177309:
                strA002 = "avatars_core_experience_avatar_look_viewer_open";
                if (str.equals(strA002)) {
                }
                break;
            case -1632658816:
                strA002 = "android_messenger_ranking_sync";
                if (str.equals(strA002)) {
                }
                break;
            case -1618157062:
                strA002 = "avatar_stickers_measurement_avatar_sticker_tray_launch";
                if (str.equals(strA002)) {
                }
                break;
            case -1609314137:
                strA002 = "avatars_core_experience_avatar_viewer_unlockables_item_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1575525295:
                strA002 = "avatars_core_experience_category_choice_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1543214698:
                strA002 = "avatars_core_experience_avatar_look_viewer_exception";
                if (str.equals(strA002)) {
                }
                break;
            case -1534527919:
                strA002 = AbstractC50862Ofx.A00(183);
                if (str.equals(strA002)) {
                }
                break;
            case -1525007253:
                strA002 = "avatars_core_experience_avatar_viewer_emotes_menu_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1523592382:
                strA002 = "android_image_fetch_efficiency";
                if (str.equals(strA002)) {
                }
                break;
            case -1488010282:
                strA002 = "audio_library_usage_root_query";
                if (str.equals(strA002)) {
                }
                break;
            case -1468501781:
                strA002 = AbstractC93724aA.A00(936);
                if (str.equals(strA002)) {
                }
                break;
            case -1448343872:
                strA002 = "avatars_core_experience_save_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1433336422:
                strA002 = "avatars_core_experience_save_start";
                if (str.equals(strA002)) {
                }
                break;
            case -1418484528:
                strA002 = "avatars_core_experience_nux_intro_screen_submit";
                if (str.equals(strA002)) {
                }
                break;
            case -1352273344:
                strA002 = "audio_clips_cancelled_by_user";
                if (str.equals(strA002)) {
                }
                break;
            case -1323898107:
                strA002 = "avatars_core_experience_category_exit";
                if (str.equals(strA002)) {
                }
                break;
            case -1314231772:
                strA002 = "accounts_center_ddru_events";
                if (str.equals(strA002)) {
                }
                break;
            case -1297322224:
                strA002 = "avatars_core_experience_home_feed_module_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1228612554:
                strA002 = "avatar_stickers_measurement_star_tab_tray_exit";
                if (str.equals(strA002)) {
                }
                break;
            case -1228213600:
                strA002 = "avatar_stickers_measurement_star_tab_tray_send";
                if (str.equals(strA002)) {
                }
                break;
            case -1162766988:
                strA002 = "avatars_core_experience_sticker_tray_view_avatar_button_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1155046388:
                strA002 = "audio_clips_playback_completed";
                if (str.equals(strA002)) {
                }
                break;
            case -1146658237:
                strA002 = "avatars_core_experience_discard_back_dialog_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1145593270:
                strA002 = "avatars_core_experience_avatar_viewer_unlockables_item_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1116641136:
                strA002 = "avatars_core_experience_choice_pagination_spinner_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -1109731539:
                strA002 = "audio_clips_send";
                if (str.equals(strA002)) {
                }
                break;
            case -1053336284:
                strA002 = "avatar_stickers_measurement_e2ee_typeahead_click";
                if (str.equals(strA002)) {
                }
                break;
            case -1052575929:
                strA002 = "ad_profile_center";
                if (str.equals(strA002)) {
                }
                break;
            case -1045595558:
                strA002 = "arfx_render_time";
                if (str.equals(strA002)) {
                }
                break;
            case -1035708134:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -985725127:
                strA002 = "avatars_core_experience_closet_category_entitlements_fetch";
                if (str.equals(strA002)) {
                }
                break;
            case -983571277:
                strA002 = "audio_pipeline_release";
                if (str.equals(strA002)) {
                }
                break;
            case -976938172:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_launch";
                if (str.equals(strA002)) {
                }
                break;
            case -931440629:
                strA002 = "ai_agent_embodiment_transition";
                if (str.equals(strA002)) {
                }
                break;
            case -869456376:
                strA002 = "avatars_marketplace_health_navigation_landing_tab_enter_flow";
                if (str.equals(strA002)) {
                }
                break;
            case -837572392:
                strA002 = "audio_clips_creation_failed";
                if (str.equals(strA002)) {
                }
                break;
            case -814616314:
                strA002 = "avatars_core_experience_avatar_viewer_emotes_menu_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -798804920:
                strA002 = "avatars_core_experience_category_choice_load_failure";
                if (str.equals(strA002)) {
                }
                break;
            case -773432007:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_search";
                if (str.equals(strA002)) {
                }
                break;
            case -720093734:
                strA002 = "avatars_core_experience_nux_body_shape_continue";
                if (str.equals(strA002)) {
                }
                break;
            case -699501648:
                strA002 = "avatars_core_experience_design_client_sparks_platform_event_broadcast_success";
                if (str.equals(strA002)) {
                }
                break;
            case -669199971:
                strA002 = "avatars_core_experience_options_menu_submit";
                if (str.equals(strA002)) {
                }
                break;
            case -654402175:
                strA002 = "avatars_core_experience_home_feed_module_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -630371856:
                strA002 = "android_messenger_switch_account_auth_successful";
                if (str.equals(strA002)) {
                }
                break;
            case -584400094:
                strA002 = AbstractC76793hO.A00(138);
                if (str.equals(strA002)) {
                }
                break;
            case -567739341:
                strA002 = "armadillo_messenger_admin_model";
                if (str.equals(strA002)) {
                }
                break;
            case -562272963:
                strA002 = "avatars_core_experience_bulk_preview_async_controller_debug";
                if (str.equals(strA002)) {
                }
                break;
            case -518055412:
                strA002 = "audio_clips_playback_resume";
                if (str.equals(strA002)) {
                }
                break;
            case -506275642:
                strA002 = "avatars_core_experience_delete_dialog_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -504508683:
                strA002 = "audio_clips_recording_stop";
                if (str.equals(strA002)) {
                }
                break;
            case -493101481:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_preview";
                if (str.equals(strA002)) {
                }
                break;
            case -419180290:
                strA002 = "avatars_core_experience_templates_async_component_success";
                if (str.equals(strA002)) {
                }
                break;
            case -393896155:
                strA002 = "avatars_core_experience_avatar_bridges_viewer_sticker_menu_launch";
                if (str.equals(strA002)) {
                }
                break;
            case -354700264:
                strA002 = "avatars_core_experience_avatar_look_viewer_preview_click";
                if (str.equals(strA002)) {
                }
                break;
            case -349806353:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_exit";
                if (str.equals(strA002)) {
                }
                break;
            case -349407399:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_send";
                if (str.equals(strA002)) {
                }
                break;
            case -343456485:
                strA002 = "avatars_core_experience_start_from_scratch_submit";
                if (str.equals(strA002)) {
                }
                break;
            case -322174575:
                strA002 = "applock_set_timeout";
                if (str.equals(strA002)) {
                }
                break;
            case -317511319:
                strA002 = "armadillo_act_employee_debug";
                if (str.equals(strA002)) {
                }
                break;
            case -278659399:
                strA002 = "avatars_core_experience_unlockables_collection_item_click";
                if (str.equals(strA002)) {
                }
                break;
            case -255504048:
                strA002 = "ac_ofa_client_interaction";
                if (str.equals(strA002)) {
                }
                break;
            case -241006460:
                strA002 = "avatar_stickers_measurement_see_all_unlockables_avatar_sticker_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -238834682:
                strA002 = "avatars_core_experience_avatar_viewer_emotes_selector_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -214843256:
                strA002 = "android_security_fb4a_intent_logging_outgoing";
                if (str.equals(strA002)) {
                }
                break;
            case -207938559:
                strA002 = "avatars_core_experience_step_journey_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -180170452:
                strA002 = "audio_clips_recording_preview_pause";
                if (str.equals(strA002)) {
                }
                break;
            case -164698516:
                strA002 = "avatars_core_experience_autogen_skin_tone_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -156437523:
                strA002 = "ar_calling_infra_call_session";
                if (str.equals(strA002)) {
                }
                break;
            case -145170264:
                strA00 = "avatar_stickers_measurement_e2ee_suggested_sticker_tray_impression";
                if (str.equals(strA00)) {
                }
                break;
            case -139065110:
                strA002 = "avatars_core_experience_closet_category_entitlements_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -97904174:
                strA002 = "avatars_core_experience_store_category_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -91146234:
                strA002 = "avatar_stickers_measurement_e2ee_star_tab_tray_send";
                if (str.equals(strA002)) {
                }
                break;
            case -68257104:
                strA002 = "avatars_core_experience_category_impression";
                if (str.equals(strA002)) {
                }
                break;
            case -52671811:
                strA002 = "avatars_core_experience_skin_tone_submit";
                if (str.equals(strA002)) {
                }
                break;
            case -18224236:
                strA002 = "audio_clips_unanswered_call_nux";
                if (str.equals(strA002)) {
                }
                break;
            case 48181537:
                strA002 = "avatars_core_experience_delegation_redirect_marketplace_exposure";
                if (str.equals(strA002)) {
                }
                break;
            case 50038732:
                str2 = "appjobs_android_job_finished";
                return str.equals(str2) ? -1 : 2000;
            case 51119279:
                strA002 = "avatar_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 66738364:
                strA00 = AbstractC44809L6o.A00(323);
                if (str.equals(strA00)) {
                }
                break;
            case 74286879:
                strA002 = "avatars_core_experience_exit_submit";
                if (str.equals(strA002)) {
                }
                break;
            case 105355537:
                strA002 = "audio_clips_playback_speed_click";
                if (str.equals(strA002)) {
                }
                break;
            case 105689468:
                strA002 = "avatars_core_experience_autogen_selfie_share_consent_submit";
                if (str.equals(strA002)) {
                }
                break;
            case 129914011:
                strA002 = "avatars_core_experience_unlockables_collection_quest_horizon_cta_click";
                if (str.equals(strA002)) {
                }
                break;
            case 151106400:
                strA002 = "android_msgr_notif_sys";
                if (str.equals(strA002)) {
                }
                break;
            case 164236884:
                strA002 = "avatar_sticker_attachment_click";
                if (str.equals(strA002)) {
                }
                break;
            case 167092291:
                strA002 = "avatars_core_experience_acquisition_free_create";
                if (str.equals(strA002)) {
                }
                break;
            case 219174224:
                strA002 = "ad_context_banner_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 219472787:
                strA002 = "avatar_stickers_measurement_avatar_sticker_tray_fetch";
                if (str.equals(strA002)) {
                }
                break;
            case 334335519:
                strA002 = "armadillo_receive_write_db_failure";
                if (str.equals(strA002)) {
                }
                break;
            case 354211345:
                strA002 = "avatars_core_experience_color_slider_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 355116562:
                strA002 = "account_linking_horizon_welcome_screen_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 364439515:
                strA002 = "app_installations";
                if (str.equals(strA002)) {
                }
                break;
            case 419294736:
                strA002 = "avatars_core_experience_manage_avatar_open";
                if (str.equals(strA002)) {
                }
                break;
            case 426107716:
                strA002 = "app_deeplink";
                if (str.equals(strA002)) {
                }
                break;
            case 470511480:
                strA002 = "avatars_core_experience_unlockables_collection_item_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 478320980:
                strA002 = "avatars_core_experience_avatar_viewer_unlockables_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 503371538:
                strA002 = "avatar_has_avatar_client_backend_mismatch";
                if (str.equals(strA002)) {
                }
                break;
            case 506154045:
                strA002 = "avatar_retexture_event";
                if (str.equals(strA002)) {
                }
                break;
            case 542593989:
                strA002 = "audio_clips_recording_preview_restart";
                if (str.equals(strA002)) {
                }
                break;
            case 556744005:
                strA002 = "audio_clips_recording_preview_recording_resume";
                if (str.equals(strA002)) {
                }
                break;
            case 573197707:
                strA002 = "avatars_core_experience_editor_screen_change";
                if (str.equals(strA002)) {
                }
                break;
            case 581903367:
                strA002 = "avatar_stickers_measurement_e2ee_star_tab_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 598859979:
                strA002 = "avatar_stickers_measurement_star_tab_tray_launch";
                if (str.equals(strA002)) {
                }
                break;
            case 620016903:
                strA002 = "avatars_core_experience_tab_view_click_system_back_button";
                if (str.equals(strA002)) {
                }
                break;
            case 633664758:
                strA002 = "audio_clips_download_error";
                if (str.equals(strA002)) {
                }
                break;
            case 686741511:
                strA002 = "avatar_stickers_measurement_typeahead_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 699728673:
                strA002 = "avatar_stickers_measurement_star_tab_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 732452007:
                strA002 = "account_linking_initiated_flow_launch";
                if (str.equals(strA002)) {
                }
                break;
            case 737239151:
                strA002 = AbstractC93724aA.A00(304);
                if (str.equals(strA002)) {
                }
                break;
            case 746010826:
                strA002 = "avatar_stickers_measurement_typeahead_click";
                if (str.equals(strA002)) {
                }
                break;
            case 753636883:
                strA002 = "avatars_core_experience_closet_choice_click";
                if (str.equals(strA002)) {
                }
                break;
            case 772026700:
                strA002 = AbstractC50862Ofx.A00(196);
                if (str.equals(strA002)) {
                }
                break;
            case 772532291:
                strA002 = "android_memory_instance";
                if (str.equals(strA002)) {
                }
                break;
            case 790448612:
                strA002 = "avatar_stickers_measurement_unlockables_avatar_sticker_tray_launch";
                if (str.equals(strA002)) {
                }
                break;
            case 801551759:
                str2 = "appjobs_android_trigger_fired";
                if (str.equals(str2)) {
                }
                break;
            case 839852450:
                strA002 = "avatars_core_experience_avatar_look_viewer_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 901431472:
                strA002 = "avatars_core_experience_editor_bloks_reduce";
                if (str.equals(strA002)) {
                }
                break;
            case 922896903:
                strA002 = "avatar_privacy_settings_screen_launch";
                if (str.equals(strA002)) {
                }
                break;
            case 933983271:
                strA002 = "applock_toggle";
                if (str.equals(strA002)) {
                }
                break;
            case 942601573:
                if (str.equals("android_session_management_error")) {
                    c = '\u0092';
                    i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    switch (c) {
                        case 6:
                        case '\u0092':
                        case '\u00dc':
                            break;
                        case 14:
                        case '\u00d6':
                            break;
                        case '\u00c2':
                        case '\u00ce':
                            break;
                    }
                }
                return i;
            case 955545197:
                strA002 = "avatars_core_experience_color_picker_click";
                if (str.equals(strA002)) {
                }
                break;
            case 959691063:
                strA002 = "android_restricted_mode";
                if (str.equals(strA002)) {
                }
                break;
            case 961845271:
                strA002 = "applock_unlock";
                if (str.equals(strA002)) {
                }
                break;
            case 998020213:
                strA002 = "avatar_stickers_measurement_e2ee_avatar_sticker_tray_send";
                if (str.equals(strA002)) {
                }
                break;
            case 1058462085:
                strA002 = "avatars_core_experience_customize_screen_color_swatches_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1097932002:
                strA002 = "assistant_latency_federated";
                if (str.equals(strA002)) {
                }
                break;
            case 1102748693:
                strA002 = "avatars_core_experience_avatar_config_trigger_save";
                if (str.equals(strA002)) {
                }
                break;
            case 1105407126:
                strA002 = "arfx_waterfall";
                if (str.equals(strA002)) {
                }
                break;
            case 1109422492:
                if (str.equals("android_job_orchestrator")) {
                    return 1000000;
                }
                return i;
            case 1112000944:
                strA002 = "avatar_stickers_measurement_star_tab_tray_preview";
                if (str.equals(strA002)) {
                }
                break;
            case 1115446565:
                strA002 = "avatar_stickers_measurement_avatar_sticker_tray_exit";
                if (str.equals(strA002)) {
                }
                break;
            case 1115840864:
                strA002 = "avatar_stickers_measurement_e2ee_avatar_sticker_tray_launch";
                if (str.equals(strA002)) {
                }
                break;
            case 1115845519:
                strA002 = "avatar_stickers_measurement_avatar_sticker_tray_send";
                if (str.equals(strA002)) {
                }
                break;
            case 1116760128:
                strA002 = "audio_clips_recording_preview_dismiss";
                if (str.equals(strA002)) {
                }
                break;
            case 1117610459:
                strA002 = "avatars_core_experience_templates_async_component_action";
                if (str.equals(strA002)) {
                }
                break;
            case 1122608202:
                strA002 = "app_net_session_network_id_changed";
                if (str.equals(strA002)) {
                }
                break;
            case 1125881143:
                strA002 = "avatar_stickers_measurement_unlockables_avatar_sticker_tray_click";
                if (str.equals(strA002)) {
                }
                break;
            case 1139002084:
                strA002 = "app_theme_preferences";
                if (str.equals(strA002)) {
                }
                break;
            case 1145734672:
                strA002 = "avatars_core_experience_step_journey_submit";
                if (str.equals(strA002)) {
                }
                break;
            case 1147014858:
                strA002 = AbstractC36434HSp.A00(281);
                if (str.equals(strA002)) {
                }
                break;
            case 1147304950:
                strA002 = "avatar_editor_open";
                if (str.equals(strA002)) {
                }
                break;
            case 1167345257:
                strA002 = "avatars_core_experience_store_category_offers_click";
                if (str.equals(strA002)) {
                }
                break;
            case 1169917851:
                strA002 = "avatars_core_experience_store_category_offers_fetch";
                if (str.equals(strA002)) {
                }
                break;
            case 1185102681:
                strA002 = "avatars_core_experience_autogen_camera_manual_capture_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1209689885:
                strA002 = "ai_agent_embodiment_status_changed";
                if (str.equals(strA002)) {
                }
                break;
            case 1210810524:
                strA00 = "avatar_stickers_measurement_typeahead_recommendations";
                if (str.equals(strA00)) {
                }
                break;
            case 1213433768:
                strA002 = "armadillo_client_missing_message_debug";
                if (str.equals(strA002)) {
                }
                break;
            case 1218594889:
                strA002 = "audio_clips_playback_error";
                if (str.equals(strA002)) {
                }
                break;
            case 1228250167:
                strA002 = "audio_clips_playback_pause";
                if (str.equals(strA002)) {
                }
                break;
            case 1229899665:
                strA002 = "avatars_core_experience_manage_avatar_click_switch";
                if (str.equals(strA002)) {
                }
                break;
            case 1231077488:
                strA002 = "audio_clips_playback_scrub";
                if (str.equals(strA002)) {
                }
                break;
            case 1231567523:
                strA002 = "audio_clips_playback_start";
                if (str.equals(strA002)) {
                }
                break;
            case 1233116956:
                strA002 = "account_linking_b2mv_loading_screen_exit_flow";
                if (str.equals(strA002)) {
                }
                break;
            case 1255366508:
                strA002 = "avatars_core_experience_autogen_ml_model_info";
                if (str.equals(strA002)) {
                }
                break;
            case 1278219067:
                strA002 = "avatars_core_experience_save_success";
                if (str.equals(strA002)) {
                }
                break;
            case 1281899858:
                strA002 = "avatars_core_experience_discard_back_dialog_submit";
                if (str.equals(strA002)) {
                }
                break;
            case 1307208256:
                strA002 = "avatars_core_experience_save_choice_key_update_async_success";
                if (str.equals(strA002)) {
                }
                break;
            case 1311560161:
                strA002 = "ad_context_banner_click";
                if (str.equals(strA002)) {
                }
                break;
            case 1313929745:
                strA002 = "android_memory_leak";
                if (str.equals(strA002)) {
                }
                break;
            case 1316257719:
                strA002 = "avatars_core_experience_choice_preview_uri_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1335286465:
                strA002 = "avatars_core_experience_nux_intro_screen_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1351391963:
                strA002 = "android_messenger_switch_account_session_expired";
                if (str.equals(strA002)) {
                }
                break;
            case 1352939450:
                strA002 = "avatar_stickers_measurement_unlockables_avatar_sticker_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1354618064:
                strA002 = "avatar_stickers_measurement_avatar_sticker_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1396799374:
                if (str.equals("android_messenger_db_delta_event")) {
                    return 50;
                }
                break;
            case 1399029172:
                strA002 = "android_messenger_failed_fetch";
                if (str.equals(strA002)) {
                }
                break;
            case 1400980577:
                strA002 = "avatars_core_experience_editor_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1478053014:
                str2 = "appjobs_android_job_skipped";
                if (str.equals(str2)) {
                }
                break;
            case 1480993990:
                strA002 = "avatars_core_experience_autogen_service_error";
                if (str.equals(strA002)) {
                }
                break;
            case 1484786595:
                strA002 = "android_security_fb4a_intent_logging";
                if (str.equals(strA002)) {
                }
                break;
            case 1494433218:
                strA00 = "android_asset_usage";
                if (str.equals(strA00)) {
                }
                break;
            case 1533921319:
                strA002 = "avatars_core_experience_save_dialog_submit";
                if (str.equals(strA002)) {
                }
                break;
            case 1553433587:
                strA002 = "avatars_core_experience_exit_confirmation_click_save_then_close_button";
                if (str.equals(strA002)) {
                }
                break;
            case 1557209183:
                strA002 = "ai_agent_embodiment_failures";
                if (str.equals(strA002)) {
                }
                break;
            case 1581326520:
                strA002 = "avatar_stickers_measurement_more_options_unlockables_avatar_sticker_tray_click";
                if (str.equals(strA002)) {
                }
                break;
            case 1581591995:
                strA002 = "avatars_core_experience_templates_fetch_async_success";
                if (str.equals(strA002)) {
                }
                break;
            case 1653864311:
                strA002 = "avatar_stickers_measurement_tray_ranking_success";
                if (str.equals(strA002)) {
                }
                break;
            case 1719909989:
                strA002 = "armadillo_mcc_client_v3";
                if (str.equals(strA002)) {
                }
                break;
            case 1721124081:
                strA002 = "authenticity";
                if (str.equals(strA002)) {
                }
                break;
            case 1728390631:
                str2 = "appjobs_android_job_started";
                if (str.equals(str2)) {
                }
                break;
            case 1748631868:
                strA002 = "armadillo_save_media";
                if (str.equals(strA002)) {
                }
                break;
            case 1799700969:
                strA002 = "android_apk_testing_exposure";
                if (str.equals(strA002)) {
                }
                break;
            case 1808975718:
                strA002 = "avatars_core_experience_unlockables_collection_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1820363504:
                strA002 = "avatars_core_experience_delegation_launch";
                if (str.equals(strA002)) {
                }
                break;
            case 1829439700:
                strA002 = "app_entry";
                if (str.equals(strA002)) {
                }
                break;
            case 1839122723:
                strA002 = "avatars_core_experience_unlockables_collection_quest_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1842529523:
                strA002 = "app_state";
                if (str.equals(strA002)) {
                }
                break;
            case 1853193334:
                strA00 = "avatar_stickers_measurement_e2ee_typeahead_recommendations";
                if (str.equals(strA00)) {
                }
                break;
            case 1873378259:
                strA002 = "avatars_core_experience_exit_confirmation_click_close_button";
                if (str.equals(strA002)) {
                }
                break;
            case 1902430643:
                strA002 = AbstractC50862Ofx.A00(195);
                if (str.equals(strA002)) {
                }
                break;
            case 1918809305:
                strA002 = "avatar_stickers_measurement_more_options_unlockables_avatar_sticker_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1948746713:
                strA002 = "avatars_core_experience_delegation_redirect";
                if (str.equals(strA002)) {
                }
                break;
            case 1954099510:
                strA002 = "avatar_stickers_measurement_e2ee_avatar_sticker_tray_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 1956416575:
                if (str.equals("android_mgeoapi_module_internal_use")) {
                    c = '\u00dc';
                    i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    switch (c) {
                        case 6:
                        case '\u0092':
                        case '\u00dc':
                            break;
                        case 14:
                        case '\u00d6':
                            break;
                        case '\u00c2':
                        case '\u00ce':
                            break;
                    }
                }
                return i;
            case 1963704481:
                strA002 = "account_linking_horizon_welcome_screen_submit";
                if (str.equals(strA002)) {
                }
                break;
            case 1987991030:
                strA002 = "armadillo_presence_setting_reset";
                if (str.equals(strA002)) {
                }
                break;
            case 1997723918:
                strA002 = "avatars_core_experience_options_menu_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 2005031640:
                strA002 = "audio_clips_start_recording_click";
                if (str.equals(strA002)) {
                }
                break;
            case 2017752520:
                strA002 = "avatars_core_experience_store_category_offers_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 2041272585:
                strA002 = "avatar_stickers_measurement_global_sticker_tray_fetch";
                if (str.equals(strA002)) {
                }
                break;
            case 2071988735:
                strA002 = "avatars_core_experience_tab_view_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 2114963680:
                strA002 = "avatars_core_experience_category_choice_impression";
                if (str.equals(strA002)) {
                }
                break;
            case 2130353124:
                strA002 = "armadillo_tam_client";
                if (str.equals(strA002)) {
                }
                break;
            case 2143131737:
                strA002 = "avatars_core_experience_save_choice_key_update_async_action";
                if (str.equals(strA002)) {
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03d2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0411 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0423 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0424 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:286:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(String str, char c) {
        String strA00;
        int i;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        String strA002;
        switch (c) {
            case 'r':
                i2 = 1;
                switch (str.hashCode()) {
                    case -2138518353:
                        strA002 = "render_search_result_selected";
                        if (str.equals(strA002)) {
                            return i2;
                        }
                        return -1;
                    case -2074629418:
                        strA002 = "rti_request_stream_pulsar_client";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1889419171:
                        strA002 = AbstractC50862Ofx.A00(116);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1885935900:
                        strA002 = "received_visual_forward";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1820428745:
                        strA002 = "rtc_summary_feature_nux_impression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1632641297:
                        strA002 = "render_search_query_changed";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1560470889:
                        strA002 = "render_search_impression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1445849114:
                        strA002 = "runtime_permission_request";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1430100199:
                        strA002 = "rtc_effect_impression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1392714548:
                        strA002 = "render_search_error_state";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1378336940:
                        strA002 = "received_visual_open_error";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1369003861:
                        strA002 = AbstractC22351AkC.A00(712);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1355136813:
                        strA002 = "rtc_screen_share_app_content_type";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1310343709:
                        strA002 = "received_visual_opened_close";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1295245531:
                        strA002 = "received_visual_opened_swipe";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1263432295:
                        strA002 = "rtc_product_connect_funnel";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1082319212:
                        strA002 = "regular_pymk_profile";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -984113016:
                        strA002 = "rai_ux_messenger_view";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -934610812:
                        strA002 = "remove";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -919789634:
                        strA002 = "received_visual_share";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -694507238:
                        str5 = "rp_client_reliability_normal_event";
                        return str.equals(str5) ? 100 : -1;
                    case -463098573:
                        strA002 = "read_receipt_control_setting_changed";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -445733301:
                        strA002 = "received_visual_edit";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -445604625:
                        strA002 = "received_visual_info";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -445423989:
                        strA002 = AbstractC36434HSp.A00(391);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -445318722:
                        strA002 = "received_visual_save";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -405810073:
                        strA002 = "reaction_sticker_react";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -376741634:
                        strA002 = AbstractC165597oP.A00(716);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -22763244:
                        strA002 = "rtc_summary_feature_toggle_impression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 10156232:
                        strA002 = "representation_ended";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 62160169:
                        strA002 = "rtc_call_attempted";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 66373323:
                        strA002 = "regular_pymk_xout";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 69576528:
                        strA002 = "received_visual_add_to_story";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 88990674:
                        strA002 = "rp_client_reliability_critical_event";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 555432036:
                        strA002 = "rti_request_stream_e2e_client_batch";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 666772229:
                        strA002 = AbstractC165597oP.A00(715);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 916498665:
                        strA002 = "rtc_call_intention";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 993558001:
                        strA002 = AbstractC50862Ofx.A00(114);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1017961010:
                        strA002 = "reshared_story_tap";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1018299773:
                        strA002 = "reverb_write_failure";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1150208601:
                        strA002 = "rtc_call_action";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1204957706:
                        strA002 = "received_visual_opened_more";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1263754252:
                        strA002 = "rtc_call_aborted";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1584620557:
                        strA002 = "render_search_end";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1713925388:
                        strA002 = "request_first_qr_code";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1769125891:
                        strA002 = "retry_tapped";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1850642693:
                        strA002 = "rtc_callsite_impression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1941781260:
                        strA002 = "regular_pymk_add";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1941789239:
                        strA002 = "regular_pymk_imp";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 2007996214:
                        strA002 = "rtc_expression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 2027697053:
                        strA002 = "rtc_summary_feature_toggle_click";
                        if (str.equals(strA002)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 's':
                i2 = 1;
                switch (str.hashCode()) {
                    case -1821443653:
                        strA002 = "scp_event";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1746452422:
                        strA002 = "safety_intervention_engagement";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1679806109:
                        strA002 = "story_interactive_item_click";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1594943930:
                        strA002 = ECE.A00(700);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1538327445:
                        strA002 = "stella_fa_interaction_event";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1518031637:
                        strA002 = "share_qr_code";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1418347090:
                        strA002 = "system_trim_memory";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1253333392:
                        strA002 = AbstractC93724aA.A00(1612);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1200415749:
                        strA002 = "sms_rate_limiting_event";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1180644916:
                        strA002 = "security_native_hook";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1131530549:
                        strA002 = "share_send_pressed";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -1075826969:
                        strA002 = "started_platform_web_share_flow";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -916839648:
                        strA002 = "story_reply";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -890575301:
                        strA002 = "start_new_poll";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -821467528:
                        strA002 = "stories_tray_query_snapshot_write";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -665386929:
                        strA002 = "sync_full_refresh";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -614116491:
                        strA002 = "switcher_debug";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -489639901:
                        strA002 = "smart_glasses_fa_heartbeat";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -476567378:
                        strA002 = ECE.A00(699);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -261202477:
                        strA002 = "search_result_page_logging_results_loaded";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -61113852:
                        strA002 = "safety_intervention_impression";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -2875904:
                        strA002 = "successful_platform_web_share_flow";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 3526264:
                        strA002 = "seek";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 56430228:
                        if (str.equals("strict_mode_violations")) {
                            return 50;
                        }
                        break;
                    case 73268942:
                        strA002 = "sfdid_sync_stats";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 621316653:
                        strA002 = "show_voters";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 655968411:
                        strA002 = "sharing_latency";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 771358160:
                        strA002 = AbstractC93724aA.A00(1610);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 811029280:
                        strA002 = ECE.A00(671);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1036833333:
                        if (str.equals("secured_action_exterior")) {
                            return 20;
                        }
                        break;
                    case 1037713542:
                        strA002 = "safety_intervention_platform_triggered";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1196046149:
                        strA002 = "submit_new_poll";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1222397841:
                        strA002 = "server_request_story_soft_deletion_success";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1313464806:
                        strA002 = "smart_glasses_fa_captures";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1396792317:
                        strA002 = "sim_carrier_info";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1439758405:
                        strA002 = "stash_keystats_event";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1543675003:
                        strA002 = "search_viewed";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1587510227:
                        strA002 = "samsung_warning_notification";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1758102783:
                        strA002 = "smart_glasses_fa_audio_playback_sessions";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1809361313:
                        strA002 = "si_native_webview_redirect";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1839307053:
                        strA002 = "safety_intervention_error";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 1888215564:
                        strA002 = "submit_existing_poll";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 2027094757:
                        strA002 = AbstractC36434HSp.A00(407);
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 2037646489:
                        strA002 = "search_result_page_logging_viewport_view";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 2046292335:
                        strA002 = "session_message_flow";
                        if (str.equals(strA002)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 't':
                switch (str.hashCode()) {
                    case -1952045718:
                        strA00 = "thread_list_loader_failure";
                        break;
                    case -1849557958:
                        strA00 = "tincan_notifications_sync";
                        break;
                    case -1384281677:
                        strA00 = "thread_created";
                        break;
                    case -1317137946:
                        strA00 = "tyi_client";
                        break;
                    case -1012857621:
                        strA00 = "thread_action_system_activity";
                        break;
                    case -712122590:
                        strA00 = "thread_warnings_logs";
                        break;
                    case -619186097:
                        strA00 = "two_measurement_debugging_signal";
                        break;
                    case -515036043:
                        strA00 = "two_step_verification_button_tap_event";
                        break;
                    case -115175570:
                        strA00 = "two_step_verification_permissions_interaction_event";
                        break;
                    case 292628553:
                        strA00 = "test_partially_federated_event_name";
                        break;
                    case 534310291:
                        strA00 = "thread_activity_banner_seen";
                        break;
                    case 795629389:
                        strA00 = "test_fully_federated_event_name";
                        break;
                    case 1032162724:
                        strA00 = "time_spent_bit_array";
                        break;
                    case 1875431208:
                        strA00 = "two_step_verification_impression_event";
                        break;
                    case 1930997648:
                        strA00 = "thread_seen";
                        break;
                    default:
                        return -1;
                }
                return !str.equals(strA00) ? -1 : 1;
            case 'u':
                switch (str.hashCode()) {
                    case -2020815448:
                        strA00 = "user_click_passkeycreation_atomic";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1930458520:
                        strA00 = "uaf_audience_options_initial_render";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1875099618:
                        strA00 = "universal_search_subfilter_click";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1842135598:
                        strA00 = "universal_search_subfilter_search";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1838501753:
                        strA00 = "user_click_modal_join";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1825262389:
                        strA00 = "ufix_ixt_schema_frx_evidence_submitted";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1699991049:
                        strA00 = "universal_search_error_state";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1404375138:
                        strA00 = "ucs_user_level_consent_is_consented";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1402887998:
                        strA00 = AbstractC44809L6o.A00(569);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1397741230:
                        strA00 = "universal_search_user_response";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1360817062:
                        strA00 = "universal_search_result_selected";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1351021702:
                        strA00 = "ufix_frx_submit_feedback";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1292526475:
                        strA00 = "ums_metadata_update";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1165527493:
                        strA00 = "user_click_modal_close";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -1154013029:
                        strA00 = "ufix_frx_guided_action";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -929467606:
                        strA00 = "upsell_interstitial_impression";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -921530597:
                        strA00 = "ucs_user_level_consent_revoke_consent";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -872878787:
                        strA00 = "ufix_ig_ixt_schema";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -872581112:
                        strA00 = "ufix_ig_ixt_screen";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -649572866:
                        strA00 = AbstractC44809L6o.A00(571);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -645053133:
                        strA00 = "universal_search_subfilter_impression";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -572615334:
                        strA00 = "universal_search_query_changed";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -570099338:
                        strA00 = "ufix_support_inbox_menu_option_click";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -375359241:
                        strA00 = AbstractC44809L6o.A00(570);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -322163518:
                        strA00 = AbstractC165597oP.A00(757);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -283877350:
                        strA00 = "ufix_ixt_schema";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -283579675:
                        strA00 = "ufix_ixt_screen";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -282781070:
                        strA00 = "unmuted";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -282423426:
                        strA00 = "universal_search_button_click";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -273954859:
                        strA00 = "uaf_editable_entry_point_clicked";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -217211991:
                        strA00 = "ufix_support_inbox_item_list_screen";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -138788680:
                        strA00 = "universal_search_mnet_score_state";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -108818169:
                        strA00 = "unpaused";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case -71985042:
                        strA00 = "ucs_data_use_consent_type_revoke_consent";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 28479900:
                        strA00 = "ufix_ig_ixt_trigger";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 217647657:
                        strA00 = "ufix_ixt_trigger_execution_done";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 246761428:
                        strA00 = "user_click_p2mfeature_atomic";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 280951810:
                        strA00 = "ucs_user_level_consent_provide_consent";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 302617043:
                        strA00 = "universal_search_button_impression";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 403826077:
                        strA00 = AbstractC44809L6o.A00(572);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 471639871:
                        strA00 = "ufix_frx_auto_submit_action";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 481909635:
                        strA00 = "uaf_editable_entry_point_initial_render";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 731844608:
                        strA00 = "ucs_data_use_consent_type_write_consent_data_internal";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 763193290:
                        strA00 = "ucs_consent_type_read_consent_data_internal";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 780647037:
                        strA00 = "ufix_frx_start_flow";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 784921612:
                        strA00 = "universal_search_impression";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 812456505:
                        strA00 = "ucs_rl_consent_type_read_consent_data_internal";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 817337104:
                        strA00 = "universal_search_downstream_action";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 847060239:
                        strA00 = "ucs_data_use_consent_type_provide_consent";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 945034296:
                        strA00 = "universal_search_end";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 996255156:
                        strA00 = "ucd_msgr_on_thread_link_impression";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1000630149:
                        strA00 = AbstractC165597oP.A00(758);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1043926194:
                        strA00 = "ufix_frx_tag_selected";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1107655263:
                        strA00 = AbstractC44809L6o.A00(565);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1139384272:
                        strA00 = "ucs_data_use_consent_type_set_consent_to_seen";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1151091734:
                        strA00 = "ucs_data_use_consent_type_is_revoked";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1212262534:
                        strA00 = "ufix_ig_ixt_schema_screen_transition";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1287008689:
                        strA00 = "ucs_data_use_consent_type_is_consented";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1354889689:
                        strA00 = "ucs_data_use_consent_type_does_consent_exist";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1471948871:
                        strA00 = "user_view_group_modal";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1563813501:
                        strA00 = "ucs_data_use_consent_type_reset_consent";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1579273299:
                        strA00 = "update_custom_notification_sound";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1616933017:
                        strA00 = "user_visitation_event";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1715142179:
                        strA00 = "ufix_ixt_schema_screen_transition";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1739204859:
                        if (str.equals("unified_security_deep_link")) {
                            return 10;
                        }
                        break;
                    case 1743293034:
                        strA00 = ECE.A00(729);
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1756939567:
                        strA00 = "ufix_support_inbox_list_item_select";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1851772945:
                        strA00 = "user_click_p2mpaymentondelivery_atomic";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1859102650:
                        strA00 = "universal_search_folder_click";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1871172918:
                        strA00 = "ucd_msgr_disclosure_impression";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1952967807:
                        strA00 = "universal_search_start";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1976669750:
                        strA00 = "ufix_frx_ixt_schema_created";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1985996785:
                        strA00 = "ucs_data_use_consent_type_read_consent_data_internal";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 1993379810:
                        strA00 = "user_visitation_event_v2";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 2007215364:
                        strA00 = "user_click_p2mconfirmpayment_atomic";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    case 2034987338:
                        strA00 = "ucs_consent_type_is_consented";
                        if (!str.equals(strA00)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 'v':
                switch (str.hashCode()) {
                    case -1514414344:
                        strA00 = "video_chat_link_action";
                        break;
                    case -1494009354:
                        strA00 = "video_daily_data_usage";
                        break;
                    case -1273073538:
                        strA00 = "video_cdn_url_refresh_error";
                        break;
                    case 3619493:
                        strA00 = "view";
                        break;
                    case 406187260:
                        strA00 = "vps_http_transfer";
                        break;
                    case 797906105:
                        strA00 = "viewport_waterfall";
                        break;
                    case 1183913078:
                        strA00 = "video_share_event";
                        break;
                    case 1319586452:
                        strA00 = "video_cdn_url_refreshed";
                        break;
                    case 1328686535:
                        strA00 = "volume_increase";
                        break;
                    case 1427917695:
                        strA00 = "video_cdn_url_expired";
                        break;
                    case 1806970915:
                        strA00 = "volume_decrease";
                        break;
                }
                if (!str.equals(strA00)) {
                }
                break;
            case 'w':
                i = -1;
                switch (str.hashCode()) {
                    case -2000660197:
                        str2 = "wearable_foa_notification_delivery";
                        if (str.equals(str2)) {
                            return i;
                        }
                        return 1;
                    case -1383057438:
                        str4 = "wameta_client_originated_rpc";
                        if (str.equals(str4)) {
                            return -1;
                        }
                        return HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                    case -578871765:
                        str2 = "wearable_growth_events";
                        if (str.equals(str2)) {
                        }
                        break;
                    case -353170647:
                        str2 = "wameta_registration";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 1244931937:
                        str4 = "wameta_chatd_connection";
                        if (str.equals(str4)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                i = -1;
                switch (str.hashCode()) {
                    case -1062613632:
                        str2 = "xma_events_e2ee";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 160790955:
                        str2 = "xav_auto_login";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 615653821:
                        str3 = "xmds_mobile_quality";
                        if (str.equals(str3)) {
                            return -1;
                        }
                        return SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    case 757964519:
                        str2 = "xmeta_manage_activity";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 1130420643:
                        str2 = "xs_support_folder_client_event";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 1206619222:
                        str2 = "xma_ui_debugging";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 1415194796:
                        str3 = "xma_events";
                        if (str.equals(str3)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 'y':
            default:
                return A02(str, c);
            case 'z':
                i2 = 1;
                switch (str.hashCode()) {
                    case -1900099661:
                        strA002 = "zero_header_transparency";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -756476729:
                        strA002 = "zero_upsell_interstitial_logging";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -750349117:
                        strA002 = "zero_feature_check_event";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case -35692635:
                        strA002 = "zero_url_rewrite";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 221955443:
                        strA002 = "zero_upsell_debugging_logging";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 511086608:
                        str5 = "zero_sdk_dispatched_event";
                        if (str.equals(str5)) {
                        }
                        break;
                    case 719079551:
                        strA002 = "zero_rating_state_change_fb4a";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 719651621:
                        if (str.equals(AbstractC36434HSp.A00(432))) {
                            return SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        }
                        return -1;
                    case 742527254:
                        str5 = "zero_sdk_generic_event";
                        if (str.equals(str5)) {
                        }
                        break;
                    case 1909100089:
                        strA002 = "zero_mode_switch";
                        if (str.equals(strA002)) {
                        }
                        break;
                    case 2039796367:
                        strA002 = AbstractC44809L6o.A00(582);
                        if (str.equals(strA002)) {
                        }
                        break;
                    default:
                        return -1;
                }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:322:0x058f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0851 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0861 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[PHI: r1
      0x0004: PHI (r1v13 int) = 
      (r1v0 int)
      (r1v0 int)
      (r1v0 int)
      (r1v0 int)
      (r1v0 int)
      (r1v3 int)
      (r1v0 int)
      (r1v0 int)
      (r1v0 int)
      (r1v0 int)
      (r1v0 int)
      (r1v9 int)
      (r1v0 int)
     binds: [B:3:0x0001, B:486:0x0858, B:450:0x07e8, B:436:0x07a4, B:384:0x06a5, B:489:0x085e, B:373:0x0665, B:316:0x0583, B:310:0x0572, B:307:0x0567, B:321:0x058d, B:313:0x0578, B:10:0x0017] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x088b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x088c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:506:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:507:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:508:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A02(String str, char c) {
        String strA00;
        String strA002;
        char c2;
        String str2;
        char c3;
        int i = -1;
        switch (c) {
            case 'm':
                int iHashCode = str.hashCode();
                switch (iHashCode) {
                    case -2146053494:
                        strA00 = "msgr_dma_interop_armadillo_mcc_client_events";
                        return str.equals(strA00) ? -1 : 1;
                    case -2143580204:
                        strA00 = "messenger_notif_tessa_survey_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2142440390:
                        strA00 = "messenger_business_biim_priority_high_intent_labeling_update";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2139019801:
                        strA00 = "messenger_business_save_reply_creation_view_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2131955288:
                        strA00 = "media_upload_flow_cancel";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2125619924:
                        strA00 = "messenger_business_faq_setting_add_edit_question_page_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2121517402:
                        strA00 = "messenger_business_tools_tab_tab_button_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2117239884:
                        strA00 = "media_playback_compound";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2102467490:
                        strA00 = "msg_mention_clicks";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2100744206:
                        strA00 = "messenger_fb4a_reg_experiment";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2097701261:
                        strA00 = ECE.A00(618);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2097156086:
                        strA00 = AbstractC56223RyW.A00(179);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2077513106:
                        strA00 = "messenger_pymk_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2060546187:
                        strA00 = AbstractC22351AkC.A00(624);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2047004961:
                        strA00 = "messenger_wellbeing_restrict_bottom_sheet_not_now";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2045982563:
                        strA00 = "media_attachment_preparation_summary";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2043841380:
                        strA00 = "message_requests_thread_open";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2033717064:
                        strA00 = "msgr_growth_chat_heads_enabled";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2028155388:
                        strA00 = "messenger_wellbeing_message_unblock_succeeded";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2021840679:
                        strA00 = "marketplace_folder_item_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1992007585:
                        strA00 = "mwb_ts_education_intervention_triggered";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1987185439:
                        strA00 = "maa_server_ar_lookup_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1964323873:
                        strA00 = "media_post_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1960629724:
                        strA00 = "messenger_business_promode_ads_creation_optin_flow_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1959478996:
                        strA00 = "mobile_power_healthstats";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1955373627:
                        strA00 = "mnet_conversion_share";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1954067526:
                        strA00 = "messaging_friend_request_push_notification";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1947725153:
                        strA00 = "messenger_search_data_source_loaded";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1915824184:
                        strA00 = "messenger_business_tools_tab_qp_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1909113271:
                        strA00 = "maa_server_ar_lookup_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1906829273:
                        strA00 = "messenger_ai_home_thread_entrypoint_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1904709218:
                        strA00 = "message_requests_delete_request";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1898235752:
                        strA00 = "messenger_wellbeing_restrict_succeeded";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1887203433:
                        strA00 = AbstractC22351AkC.A00(628);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1875335163:
                        strA00 = "msg_group_change_image_did_tap_imagine";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1873616746:
                        strA00 = "messenger_wellbeing_full_block_learn_multiple_profiles";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1864534019:
                        strA00 = "maa_server_unified_layer_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1832908393:
                        strA00 = "messenger_integrity_unblock_messages_succeeded";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1821346735:
                        strA00 = "maa_server_recovery_method_send_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1797270581:
                        strA00 = "maa_server_ar_code_validation_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1792518255:
                        strA00 = "message_requests_delete_request_multiple";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1789584522:
                        strA00 = AbstractC22351AkC.A00(626);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1775436937:
                        strA00 = "messenger_business_save_reply_persistent_create_button_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1763185498:
                        strA00 = "messenger_settings_action";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1763044245:
                        strA00 = "messenger_banner_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1752951480:
                        strA00 = "mqtt_publish_debug";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1737969890:
                        if (str.equals("mantle_ranking_debug")) {
                            c3 = '.';
                            i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            switch (c3) {
                                case '.':
                                case '\u012d':
                                case '\u0152':
                                    break;
                                case 'Q':
                                case '\u0120':
                                case '\u014e':
                                    return 100;
                                default:
                                    return 1;
                            }
                        }
                    case -1721610331:
                        strA00 = "media_player_error";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1711955053:
                        strA00 = "media_player_pause";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1706852415:
                        strA00 = "messenger_business_server_save_reply_create_success_outcome";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1706575539:
                        strA00 = AbstractC44809L6o.A00(474);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1692040653:
                        strA00 = "messenger_app_start_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1690652664:
                        strA00 = "messenger_inbox_tab_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1685463161:
                        strA00 = "messenger_profile_picture_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1683943673:
                        strA00 = "media_upload_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1667183145:
                        strA00 = "message_sends_client";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1654080696:
                        strA00 = "messenger_reels_recap_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1650574903:
                        strA00 = AbstractC22351AkC.A00(171);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1645457615:
                        strA00 = "maa_server_ar_send_sms_code_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1640426069:
                        strA00 = "media_upload_chunk_transfer_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1637405028:
                        strA00 = "maa_server_lisa_identification_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1636130218:
                        strA00 = "maa_server_unified_layer_identification_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1630963956:
                        strA00 = "messenger_cross_profile_notification";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1628643596:
                        strA00 = "messenger_wellbeing_full_block_tapped";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1617987879:
                        strA00 = "msgr_stories_tab_appear";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1615613178:
                        strA00 = "mobile_privacy_x_app_token_detection";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1609946920:
                        strA00 = "messenger_customthreads_result_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1598892674:
                        strA00 = "messenger_integrity_block_messages_succeeded";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1593820307:
                        strA00 = "messenger_business_faq_setting_suggested_question_button_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1585416884:
                        strA00 = "msgr_stories_tab_badge_cleared";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1582869034:
                        strA00 = "media_upload_init_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1582678531:
                        strA00 = "messenger_business_faq_setting_save_question_button_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1580799086:
                        strA00 = "maa_server_ar_notif_sending_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1579351228:
                        strA00 = "messenger_business_faq_setting_suggested_question_button_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1568040820:
                        strA00 = "msgr_account_switcher_flow";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1538995203:
                        strA00 = AbstractC93724aA.A00(1311);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1530525241:
                        strA00 = "mnet_conversion_rtc";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1530302843:
                        strA00 = AbstractC36434HSp.A00(22);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1525472632:
                        strA00 = ECE.A00(591);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1525367365:
                        strA00 = AbstractC22351AkC.A00(71);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1519961196:
                        strA00 = "msgr_setting_accessibility_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1519162479:
                        strA002 = "mn_story_ads_fetch_attempt";
                        return !str.equals(strA002) ? -1 : 100;
                    case -1515031201:
                        strA00 = "msgr_presence_update";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1514101600:
                        strA00 = "messenger_friending_push_notif_client_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1511509757:
                        strA00 = "maa_server_profile_creation_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1510275872:
                        strA00 = "msg_gif_picker_did_close";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1501833673:
                        strA00 = "messenger_magic_words_emoji_did_open";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1499040475:
                        strA00 = "messenger_business_biim_file_sharing_entrypoint_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1496244225:
                        strA00 = "messenger_hscroll_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1480278850:
                        strA00 = AbstractC76793hO.A00(79);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1477496087:
                        strA00 = "msgr_privacy_experience_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1473356017:
                        strA00 = "messenger_wellbeing_full_block_prevented";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1451469802:
                        strA00 = "media_upload_flow_fatal";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1438915724:
                        strA00 = "media_upload_flow_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1437516402:
                        strA00 = "maa_login_client_events_spectra";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1433500595:
                        strA00 = "msgr_profile_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1432283924:
                        strA00 = "messenger_new_friend_bump";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1430056967:
                        strA00 = "messenger_story_creation_composer_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1425281639:
                        strA00 = AbstractC76793hO.A00(581);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1421202284:
                        strA00 = "msf_mobile_fb_signed_url_key_sync_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1419694458:
                        strA00 = "messenger_customthreads_remove_theme_dialog";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1407799684:
                        strA00 = ECE.A00(588);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1399808911:
                        strA00 = "mobile_config_api2_consistency";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1395828549:
                        strA00 = "messaging_browser_destination_settings_changed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1389312070:
                        strA00 = AbstractC36434HSp.A00(343);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1385161853:
                        strA00 = AbstractC76793hO.A00(586);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1380211384:
                        strA00 = "media_upload_segmented_transcode_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1339646668:
                        strA00 = "mci_saw_group_with_blockee_warning_dialog";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1339020926:
                        strA00 = "messaging_ai_agent_tee_response";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1326197487:
                        strA00 = AbstractC76793hO.A00(583);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1326125047:
                        strA00 = "mobile_config_sampled_access";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1322017263:
                        strA00 = "maa_server_session_termination";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1318007730:
                        strA00 = "mn_story_ads_error_media_load_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1315560307:
                        strA00 = "msgr_setting_accessibility_end";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1310376663:
                        strA00 = "messenger_seller_profile_photo_viewer";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1300714510:
                        strA00 = AbstractC22351AkC.A00(623);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1300278746:
                        strA00 = "messenger_business_tools_tab_me_setting_entry_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1292220921:
                        strA00 = "media_playback_compound_fast";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1290863536:
                        strA00 = "messenger_encrypted_notif_engagement_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1287648644:
                        strA00 = "messenger_wellbeing_unrestrict_tapped";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1283553867:
                        strA00 = "messenger_inbox_thread_list_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1283260055:
                        strA00 = AbstractC36434HSp.A00(349);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1249784010:
                        strA00 = "messenger_discoverable_chat_client_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1243410092:
                        strA00 = AbstractC22351AkC.A00(612);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1229893080:
                        strA00 = AbstractC36434HSp.A00(342);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1219055391:
                        strA00 = "messenger_jewel_notification_client_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1215297201:
                        strA00 = "message_sends_server";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1201291882:
                        strA00 = "messaging_command_system_triggered";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1190456774:
                        strA00 = AbstractC93724aA.A00(417);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1179295609:
                        strA00 = "messenger_thread_tag_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1174915838:
                        strA00 = "media_upload_chunk_receive_reqeust_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1170443156:
                        strA00 = "messenger_business_promode_trust_signal_fetch";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1167120293:
                        strA00 = "msgr_sinbox_menu_option_tap";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1134927033:
                        strA00 = AbstractC165597oP.A00(624);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1132540323:
                        strA00 = "messenger_business_promode_enablement_flow_settings_toggle_turn_on";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1132153711:
                        strA00 = "mci_sender_unsend_nux";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1125966850:
                        strA00 = "messenger_business_faq_message_action_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1112418742:
                        strA00 = AbstractC22351AkC.A00(613);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1112148681:
                        strA00 = ECE.A00(595);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1103261007:
                        strA00 = "maa_server_send_sms_code_policy";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1099010319:
                        strA00 = "media_upload_transfer_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1091773518:
                        strA00 = "maa_server_recovery_method_send_triggerred";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1084319921:
                        strA00 = "msgr_setting_accessibility_subsection_end";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1084036677:
                        strA00 = "mn_story_ads_impression_time_spent";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1082163755:
                        strA00 = "messenger_contextual_awareness_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1080340520:
                        strA00 = "msgr_note_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1072568583:
                        strA00 = "marketplace_structured_communication_action";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1066035189:
                        strA00 = "messenger_wellbeing_restrict_group_warning_leave";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1064541803:
                        strA00 = "mci_dismiss_group_with_blockee_warning_dialog";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1064519437:
                        strA00 = "maa_server_ar_password_reset_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1059589579:
                        strA00 = "me_settings_badge_update_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1059467675:
                        strA00 = "messenger_wellbeing_restrict_group_warning_shown";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1049204814:
                        strA00 = "mwb_ef_enforcement_education";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1039856807:
                        strA00 = "msg_click_send_avatar_power_up";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1037593339:
                        strA00 = "mci_recipient_unsend_nux";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1019687608:
                        strA00 = "msg_click_unfavorite_sticker";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1019329387:
                        strA00 = AbstractC22351AkC.A00(619);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1016674990:
                        strA00 = "maa_server_ar_code_validation_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1013360942:
                        strA00 = "media_metrics_open_application";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1010225000:
                        strA00 = "maa_server_send_sms_code_dispatched";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1000084058:
                        strA00 = "msg_expiration_toggle";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -991746482:
                        str2 = "mci_tal_event";
                        return !str.equals(str2) ? LocationComponentCompassEngine.SENSOR_DELAY_MICROS : i;
                    case -983079439:
                        strA00 = "messenger_business_biim_shortcut_creation_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -980327601:
                        strA00 = "messenger_business_inbox_reminder_notification_setting_turn_off";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -966387376:
                        strA00 = "messenger_magic_words_create";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -955351943:
                        strA00 = AbstractC22351AkC.A00(609);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -949551617:
                        strA00 = "messenger_magic_words_delete";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -943299589:
                        strA00 = "messenger_notification_sound_settings";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -935781170:
                        strA00 = AbstractC22351AkC.A00(622);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -925496174:
                        strA00 = "messenger_business_promode_enablement_flow_nux_screen_one_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -914553097:
                        strA00 = AbstractC93724aA.A00(1381);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -910365751:
                        strA00 = "msg_sticker_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -909939124:
                        strA00 = "messenger_business_biim_spam_folder_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -907366530:
                        strA00 = "messenger_business_biim_spam_folder_fetch";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -900224470:
                        strA00 = "maa_server_ar_code_validation_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -887005817:
                        strA00 = "msg_sticker_picker_did_close";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -880624824:
                        strA00 = "merlin_unified_protocol_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -856809437:
                        strA00 = "maa_server_lisa_identification_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -843054716:
                        strA00 = "msg_camera_granted_access";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -841394906:
                        strA00 = "msg_camera_did_open";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -840585846:
                        strA00 = "messenger_ai_chat_screenshot_taken";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -839941122:
                        strA00 = "messenger_story_creation_homebase_click_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -826745111:
                        strA00 = "messenger_story_creation_homebase_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -822461056:
                        strA00 = "msg_camera_permission_dialog_did_show";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -805053412:
                        strA00 = "messenger_business_faq_setting_questions_page_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -792593376:
                        strA00 = "maa_server_ntp_eligibility_checks_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -785811234:
                        strA00 = "maa_server_unified_layer_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -774766194:
                        strA00 = "msg_suggested_tab_did_open";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -762589342:
                        strA00 = "messenger_welcome_page_seen";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -749011791:
                        strA00 = "messenger_business_promode_enablement_flow_settings_toggle_turn_off";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -746460181:
                        strA00 = "marketplace_folder_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -730914166:
                        strA00 = "maa_server_profile_creation_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -728840694:
                        strA00 = "messenger_business_promode_enablement_flow_nux_screen_two_back";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -723259942:
                        strA00 = "messenger_wellbeing_message_unblock_bottom_sheet_shown";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -717045038:
                        strA00 = "messenger_thread_details_enter";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -697871384:
                        strA00 = "message_requests_thread_action_confirmed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -696657159:
                        strA00 = "messaging_command_system_sent";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -688700297:
                        strA00 = "media_upload_init_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -681702243:
                        strA00 = "media_pipeline";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -678124439:
                        strA00 = "messenger_business_tools_tab_qp_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -669798708:
                        strA00 = "mobile_config_exposure_log";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -663167045:
                        strA00 = "messenger_reachability_settings_upsell_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -662488349:
                        strA00 = "messenger_note_creation_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -659971360:
                        strA00 = "meta_ai_intents_platform_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -645057132:
                        strA00 = AbstractC22351AkC.A00(649);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -639226040:
                        strA00 = "mobile_config_error";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -637547556:
                        strA00 = "messenger_business_inbox_reminder_notification_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -636815650:
                        strA00 = "messenger_wellbeing_restrict_group_warning_dismiss";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -635897225:
                        strA00 = "messenger_quicksnap_creation_click_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -607499930:
                        strA00 = "messenger_sticker_tray_avatar_editor_tap_settings";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -583338449:
                        strA00 = "msg_media_editor_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -575702882:
                        strA00 = "messenger_wellbeing_full_unblock_bottom_sheet_shown";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -574713345:
                        strA00 = "messenger_group_chat_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -572654169:
                        strA00 = "msg_group_change_image_imagine_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -570147645:
                        strA00 = "media_upload_chunk_transfer_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -566410774:
                        strA00 = "msg_camera_did_open_ar";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -554459184:
                        strA00 = "mci_open_block_member_page_from_group";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -534284262:
                        strA00 = "mwb_ts_education_intervention_interaction";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -532046245:
                        strA00 = AbstractC165597oP.A00(24);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -529028962:
                        strA00 = "messenger_business_smart_suggestions_suggested_replies_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -508121876:
                        strA00 = "messenger_business_promode_enablement_flow_nux_screen_two_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -487135707:
                        strA00 = "messenger_highlights_tab_click_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -483446963:
                        strA00 = "mobile_config_sync_request_complete";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -462970477:
                        strA00 = AbstractC76793hO.A00(577);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -457217287:
                        strA00 = AbstractC22351AkC.A00(621);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -454206990:
                        strA00 = "messenger_combined_viewer_note_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -446145619:
                        strA00 = "mn_story_ads_media_play_duration";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -439635096:
                        strA00 = AbstractC93724aA.A00(168);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -438989164:
                        strA00 = AbstractC93724aA.A00(90);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -432850302:
                        strA00 = "messenger_screensharing_actions";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -407502701:
                        strA00 = "messenger_username_action";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -402860643:
                        strA00 = "messenger_integrity_learn_more_tapped";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -401352000:
                        strA00 = "msg_gif_tab_tap";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -380733568:
                        strA00 = "msg_camera_did_tap_send";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -379816418:
                        strA00 = "messaging_notifications_bubble";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -362979092:
                        strA00 = "messenger_business_biim_file_sharing_entrypoint_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -359171744:
                        strA00 = "mn_story_ads_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -352095705:
                        strA00 = AbstractC44809L6o.A00(468);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -335836185:
                        strA00 = "mobile_config_emergency_push_check_complete";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -333090569:
                        strA00 = "maa_server_unified_layer_identification_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -325389505:
                        strA00 = AbstractC22351AkC.A00(629);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -324629860:
                        strA00 = "msg_camera_did_close";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -322083068:
                        strA00 = "msgr_face_recognition_entry_client_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -320922563:
                        strA00 = "maa_server_access_handler_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -318226271:
                        strA002 = "mn_story_ads_client_fetch_success";
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case -299661502:
                        strA00 = "messenger_ctm_ads_pre_send";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -297543120:
                        strA00 = "messenger_community_item_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -291631629:
                        strA00 = AbstractC22351AkC.A00(617);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -285678767:
                        strA00 = AbstractC22351AkC.A00(168);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -282891533:
                        strA00 = "maa_server_ntm_request_received";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -274164291:
                        strA00 = "messenger_ai_agent_link_share_option_clicked";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -252294349:
                        strA00 = "messenger_trep_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -249472326:
                        strA00 = "messenger_business_save_reply_create_button_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -211868551:
                        strA00 = "messenger_business_smart_suggestions_suggested_replies_features_generated";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -211139240:
                        strA00 = "mwb_group_blockee_messages_read_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -211069533:
                        strA00 = "msg_emoji_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -187259783:
                        strA00 = "messenger_birthday_spark_viewer_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -169175298:
                        strA00 = "msgr_communities_chat_join_flow_end";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -169143203:
                        strA00 = "messenger_ai_home_section_pills_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -155748340:
                        strA00 = "msgr_sinbox_item_detail_screen";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -150309176:
                        strA00 = "messenger_magic_words_emoji_selected";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -141854995:
                        strA00 = "mwb_inform_treatment_shown_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -138677116:
                        strA00 = "marketplace_navigation_middleware_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -136589999:
                        strA00 = "messenger_android_alert_dialog_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -128525994:
                        strA00 = "messenger_message_reminder";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -125173033:
                        strA00 = "mn_story_ads_swipe_up";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -106201809:
                        strA00 = "msg_camera_chat_did_tap_imagine";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -104399167:
                        strA00 = "messenger_wellbeing_message_block_bottom_sheet_shown";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -97549745:
                        strA00 = "media_upload_process_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -96337986:
                        strA00 = "msgr_setting_accessibility_selection";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -95250658:
                        strA00 = "messenger_business_filter_tabs_account_switch_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -83726552:
                        strA00 = "mobile_http_flow";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -73177732:
                        strA00 = "messaging_command_system_selected";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -71806008:
                        strA00 = "msg_sticker_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -69192649:
                        strA00 = "message_requests_reply_request";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -63813694:
                        strA00 = "messenger_avatar_coin_flip_impression_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -55017509:
                        strA00 = "message_collapsing_groups_collapse";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -39665168:
                        strA00 = "messenger_business_inbox_reminder_notification_receive";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -21235528:
                        strA00 = "messenger_odml_contact_ranking";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -17788803:
                        strA00 = AbstractC93724aA.A00(42);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -12846922:
                        strA00 = AbstractC165597oP.A00(644);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -11997785:
                        strA00 = "maa_server_ntp_eligibility_checks_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -5215643:
                        strA00 = "maa_server_unified_layer_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 4613759:
                        strA00 = "messenger_stories_vpv_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 5236193:
                        strA00 = "messenger_business_suggested_reply_receive_response";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 11504310:
                        strA00 = "message_thread_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 13278903:
                        strA00 = "msg_click_send_power_up";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 20177915:
                        strA00 = "messaging_ai_agent_feedback";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 24357174:
                        strA002 = ECE.A00(615);
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case 30136588:
                        strA00 = "msg_impression_gif";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 38134080:
                        strA00 = AbstractC36434HSp.A00(354);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 40245457:
                        strA00 = "msg_cutout_sticker_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 42741910:
                        strA00 = "messenger_reachability_settings_upsell_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 45607526:
                        strA00 = "messenger_business_notification_message_sent_by_quick_action_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 51142762:
                        strA00 = "maa_server_ar_notif_sending_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 53892360:
                        strA00 = "messenger_customthreads_click_create_with_ai";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 65794438:
                        strA00 = "marketplace_folder_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 98105240:
                        strA00 = ECE.A00(614);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 117543873:
                        if (str.equals("messaging_notification_reliability")) {
                            c3 = '\u012d';
                            i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            switch (c3) {
                                case '.':
                                case '\u012d':
                                case '\u0152':
                                    break;
                                case 'Q':
                                case '\u0120':
                                case '\u014e':
                                    break;
                            }
                        }
                    case 330868757:
                        strA002 = "mn_story_ads_insertion_info";
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case 363959833:
                        if (str.equals("m4a_thread_view_messages_intent_parser")) {
                            c3 = '\u0152';
                            i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            switch (c3) {
                                case '.':
                                case '\u012d':
                                case '\u0152':
                                    break;
                                case 'Q':
                                case '\u0120':
                                case '\u014e':
                                    break;
                            }
                        }
                    case 835169355:
                        strA002 = "mantle_client_debug";
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case 1367118785:
                        if (str.equals("msys_db_critical")) {
                            return 2;
                        }
                        break;
                    case 1443939861:
                        strA002 = ECE.A00(617);
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case 1539845029:
                        str2 = "moen_payload_storage_decision";
                        if (!str.equals(str2)) {
                        }
                        break;
                    case 1641743039:
                        strA002 = "mn_story_ads_error_client_fetch_failure";
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case 2093169421:
                        strA002 = "msf_mobile_fb_signed_url_key_sync_success";
                        if (!str.equals(strA002)) {
                        }
                        break;
                    default:
                        return A04(str, iHashCode);
                }
            case 'n':
                switch (str.hashCode()) {
                    case -1081318281:
                        strA00 = AbstractC93724aA.A00(422);
                        break;
                    case -1080932787:
                        strA00 = "notif_add_to_tray";
                        break;
                    case -968832777:
                        strA00 = "notif_push_arrived";
                        break;
                    case -772655555:
                        strA00 = "new_poll_submit_success";
                        break;
                    case -266032546:
                        strA00 = "notif_arrived";
                        break;
                    case -22554526:
                        strA00 = "nme_project_one_event";
                        break;
                    case 119103176:
                        strA00 = "ndx_impression_all";
                        break;
                    case 283213690:
                        strA00 = "nt_render_failure";
                        break;
                    case 785488004:
                        strA00 = AbstractC36434HSp.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
                        break;
                    case 819782160:
                        strA00 = AbstractC93724aA.A00(1429);
                        break;
                    case 931636199:
                        strA00 = "notif_dismiss_from_tray";
                        break;
                    case 1094846885:
                        strA00 = "notif_click_from_tray";
                        break;
                    case 1862666772:
                        strA00 = "navigation";
                        break;
                    case 2123422805:
                        strA00 = AbstractC22351AkC.A00(654);
                        break;
                    default:
                        return -1;
                }
                if (str.equals(strA00)) {
                }
                break;
            case 'o':
                switch (str.hashCode()) {
                    case -1742587293:
                        strA00 = "omnipicker_search_start";
                        break;
                    case -1652141327:
                        strA00 = AbstractC50862Ofx.A00(102);
                        break;
                    case -1634519114:
                        strA00 = "open_thread_gallery_impression";
                        break;
                    case -1454339300:
                        strA00 = "omnipicker_search_end";
                        break;
                    case -1342961474:
                        strA00 = AbstractC56223RyW.A00(191);
                        break;
                    case -1310799553:
                        strA00 = "open_custom_notification_sounds_menu";
                        break;
                    case -1151656425:
                        strA00 = "omnipicker_search_result_unselected";
                        break;
                    case -1096665032:
                        strA00 = "open_thread_gallery_navigation_button_impression";
                        break;
                    case -758035856:
                        strA00 = "omt_ac_controls_verification";
                        break;
                    case -433418274:
                        strA00 = "oculus_device_active_federated";
                        break;
                    case -406485797:
                        strA00 = "omnipicker_search_error_state";
                        break;
                    case -252686127:
                        strA00 = "open_story_media_permalink";
                        break;
                    case 205860472:
                        strA00 = "oxygen_appmanager_click_entry_point";
                        break;
                    case 463676407:
                        strA00 = "onsite_conversion_profile_follow";
                        break;
                    case 823378726:
                        strA00 = "oxygen_appmanager_redirect_to_full_app";
                        break;
                    case 965194920:
                        strA00 = "omnipicker_search_impression";
                        break;
                    case 1240383294:
                        strA00 = "omnipicker_search_query_changed";
                        break;
                    case 1249109053:
                        strA00 = "oxygen_appmanager_view_entry_point";
                        break;
                    case 1354558235:
                        strA00 = "omnipicker_search_create";
                        break;
                    case 1449311737:
                        strA00 = "open_thread_gallery_navigation_button_click";
                        break;
                    case 1469109566:
                        strA00 = "omnipicker_search_result_selected";
                        break;
                    case 1662528244:
                        strA00 = "omnipicker_search_downstream_action";
                        break;
                    case 1689590868:
                        strA00 = "omnipicker_search_mnet_score_state";
                        break;
                    case 1760500705:
                        strA00 = "oxygen_appmanager_redirect_to_appmanager";
                        break;
                    case 1988704604:
                        strA00 = "omnistore_database_metadata";
                        break;
                    default:
                        return -1;
                }
                if (str.equals(strA00)) {
                }
                break;
            case 'p':
                switch (str.hashCode()) {
                    case -2069540782:
                        strA00 = AbstractC44809L6o.A00(146);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1895794797:
                        strA00 = "push_reg_server";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1882449854:
                        strA00 = "push_reg_status";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1876981882:
                        strA00 = ECE.A00(638);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1776041211:
                        strA00 = AbstractC44809L6o.A00(501);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1750659727:
                        strA00 = AbstractC44809L6o.A00(508);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1707157727:
                        strA00 = AbstractC44809L6o.A00(65);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1646776177:
                        strA00 = "platform_conversion_tracking_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1550814777:
                        if (str.equals("placeholder_seen")) {
                            return 500;
                        }
                        break;
                    case -1486768942:
                        strA00 = AbstractC22351AkC.A00(679);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1486741639:
                        strA00 = "p2p2_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1486639765:
                        strA00 = "p2p2_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1466114402:
                        strA00 = "page_rtc_cross_page_calling_actor_id_fetch";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1457825704:
                        strA00 = "page_rtc_setting_turn_off_calling_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1301370059:
                        strA00 = "p2b_differentiation_privacy_disclosure_open_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1238801510:
                        strA00 = "p2p2_action_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1223511915:
                        strA00 = ECE.A00(656);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1141483667:
                        strA00 = "page_rtc_setting_toggle_on";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1096667802:
                        strA00 = "page_rtc_notification_blocked";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1079951156:
                        strA00 = "p2p_settings_contact_us_tap";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1036136787:
                        strA00 = AbstractC44809L6o.A00(506);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1030692257:
                        strA00 = "pages_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1026255455:
                        strA00 = "page_rtc_setting_toggle_off";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1025705173:
                        strA002 = "page_green_dot_impression";
                        if (!str.equals(strA002)) {
                        }
                        break;
                    case -1024104158:
                        strA00 = "preferred_businesses_hub";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -995321554:
                        strA00 = "paused";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -903076432:
                        strA00 = "profile_engagement_dating_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -784011067:
                        strA00 = ECE.A00(637);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -727962632:
                        strA00 = "p2p_initiate_settings";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -641469586:
                        strA00 = "push_reg_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -624208272:
                        strA00 = AbstractC93724aA.A00(192);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -622876559:
                        if (str.equals("preload_manager_surface_visit")) {
                            c2 = 31;
                            i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                            switch (c2) {
                                case 31:
                                case ';':
                                case 'P':
                                    break;
                                default:
                                    return 1;
                            }
                        }
                    case -420916703:
                        strA00 = AbstractC22351AkC.A00(74);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -415349519:
                        strA00 = "pre_game_start_api_call";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -248724288:
                        strA00 = AbstractC44809L6o.A00(507);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -248622414:
                        strA00 = AbstractC44809L6o.A00(509);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -239108034:
                        strA00 = AbstractC93724aA.A00(1490);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -213460514:
                        strA00 = "preloads_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -207306511:
                        strA00 = "phoneid_sync_stats";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -187463952:
                        strA00 = AbstractC44809L6o.A00(498);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -143559830:
                        strA00 = "poll_vote";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -53519962:
                        strA00 = "page_rtc_setting_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 111185:
                        strA00 = "pop";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 3437289:
                        strA00 = "perf";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 54328668:
                        strA00 = "paid_support";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 57136504:
                        strA00 = "push_notif_decrypted";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 66413506:
                        strA00 = "process_status";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 220396677:
                        strA00 = "p2p2_confirm";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 253641013:
                        strA00 = "play_custom_notification_sounds";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 276438271:
                        strA00 = "p2p_settings_get_request_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 402098316:
                        strA00 = "p2p_settings_help_center_tap";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 512939903:
                        strA00 = "page_rtc_audio_button_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 545529068:
                        strA00 = "privacy_center";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 557093142:
                        strA00 = "player_seek";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 709885003:
                        strA00 = "p2p2_back_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 745572830:
                        strA00 = AbstractC22351AkC.A00(683);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 808945539:
                        strA00 = ECE.A00(636);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 877038630:
                        strA00 = AbstractC44809L6o.A00(64);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 989807295:
                        strA00 = "phoneid_update";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 994195938:
                        if (str.equals("preload_manager_prefetch_start")) {
                            c2 = ';';
                            i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                            switch (c2) {
                                case 31:
                                case ';':
                                case 'P':
                                    break;
                            }
                        }
                    case 1069949983:
                        strA00 = "page_rtc_cross_page_calling_actor_id_fetch_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1118913814:
                        strA00 = "profile_badge_update_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1207797787:
                        strA00 = "p2p_confirm_remove_card";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1263984464:
                        strA00 = "page_rtc_nux_go_to_setting_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1268887289:
                        strA00 = "page_rtc_nux_impression_mutation_result";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1367133431:
                        strA00 = AbstractC44809L6o.A00(497);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1398286604:
                        strA00 = "p2p2_custom";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1405613143:
                        strA00 = AbstractC22351AkC.A00(681);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1408383900:
                        strA00 = AbstractC44809L6o.A00(505);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1435783705:
                        strA00 = AbstractC93724aA.A00(1500);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1441132491:
                        strA00 = "page_rtc_setting_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1443550231:
                        if (str.equals("pam_mailbox_api_access")) {
                            return 10000000;
                        }
                        break;
                    case 1450854687:
                        strA00 = AbstractC22351AkC.A00(177);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1564651409:
                        strA00 = AbstractC22351AkC.A00(680);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1570808123:
                        strA00 = "p2p_settings_get_request";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1617784174:
                        strA00 = "preloads_tap";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1664462730:
                        strA00 = "player_format_changed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1697076680:
                        strA00 = "p2p2_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1809598421:
                        strA00 = "page_badge_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1955706361:
                        strA00 = "push_notif_arrived";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1969575299:
                        if (str.equals("preload_manager_prefetch_success")) {
                            c2 = 'P';
                            i = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                            switch (c2) {
                                case 31:
                                case ';':
                                case 'P':
                                    break;
                            }
                        }
                    case 2092920402:
                        strA00 = "page_rtc_audio_button_click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 'q':
                switch (str.hashCode()) {
                    case -1625052992:
                        strA00 = "qp_eligibility_waterfall";
                        break;
                    case -1615869250:
                        strA00 = "qr_code_session_end";
                        break;
                    case -1065477469:
                        strA00 = "qpl_aggregations";
                        break;
                    case -981607418:
                        strA00 = "qr_code_page_open";
                        break;
                    case -721996770:
                        strA00 = "qr_code_page_from_camera";
                        break;
                    case -450429922:
                        strA00 = "qr_code_load_success";
                        break;
                    case -376250436:
                        strA00 = "qr_code_page_close";
                        break;
                    case -308469719:
                        strA00 = "qp_impression";
                        break;
                    case -191231759:
                        strA00 = "qr_code_thread_id_open_success";
                        break;
                    case 297385615:
                        strA00 = "qp_delivery_reliability";
                        break;
                    case 465311280:
                        strA00 = "qr_code_camera_open";
                        break;
                    case 732762919:
                        strA00 = "qp_exposure";
                        break;
                    case 827858006:
                        strA00 = "qp_action";
                        break;
                    case 925334815:
                        strA00 = "qr_code_reset_success";
                        break;
                    case 1250871941:
                        strA00 = "qr_code_user_id_received";
                        break;
                    case 1805818679:
                        strA00 = "qp_holdout_exposure";
                        break;
                    case 1940920709:
                        strA00 = "qr_code_session_start";
                        break;
                    default:
                        return -1;
                }
                if (str.equals(strA00)) {
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0298 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0302 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0362 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0452 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x045d A[PHI: r2
      0x045d: PHI (r2v1 int) = (r2v0 int), (r2v0 int), (r2v0 int), (r2v0 int), (r2v0 int), (r2v0 int), (r2v0 int), (r2v2 int), (r2v0 int) binds: [B:291:0x045a, B:294:0x0464, B:251:0x03dc, B:260:0x03f7, B:232:0x0389, B:218:0x0359, B:287:0x0450, B:221:0x035f, B:208:0x032f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0498 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04a2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:328:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A03(String str, char c) {
        int i;
        String strA00;
        String str2;
        String str3;
        char c2;
        String strA002;
        int i2;
        char c3;
        String strA003;
        char c4;
        int i3 = -1;
        switch (c) {
            case 'f':
                i = 1;
                switch (str.hashCode()) {
                    case -1982017546:
                        strA00 = "fb_app_session_user_journey_logging";
                        if (str.equals(strA00)) {
                            return i;
                        }
                        return -1;
                    case -1967530989:
                        strA00 = "fbgg_deeplink_mobile_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1937967817:
                        strA00 = "fbmap_client_event_map_fully_loaded";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1937198174:
                        strA00 = AbstractC22351AkC.A00(530);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1919218992:
                        strA00 = "fa_double_logging_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1907201458:
                        if (str.equals(AbstractC76793hO.A00(166))) {
                            c2 = 5;
                            i3 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            switch (c2) {
                                case 5:
                                case '\r':
                                    break;
                                default:
                                    return 1;
                            }
                        }
                        return i3;
                    case -1825274634:
                        strA00 = "fxcal_settings_product";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1819012768:
                        strA00 = "frx_messenger_feedback_proactive_warning_banner_dismissed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1746452809:
                        strA00 = "fbmap_client_event_zoom_in";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1738937248:
                        strA00 = "fb_qt_resources_language_pack_info";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1626851356:
                        strA00 = "fx_learn_more_link_clicked";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1597611782:
                        strA00 = AbstractC22351AkC.A00(529);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1556912591:
                        str2 = "fbresources_loading_failure";
                        if (str.equals(str2)) {
                            return i3;
                        }
                        return 10;
                    case -1336885267:
                        if (str.equals("fx_access_library")) {
                            c2 = '\r';
                            i3 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            switch (c2) {
                                case 5:
                                case '\r':
                                    break;
                            }
                        }
                        return i3;
                    case -1279177499:
                        strA00 = "facebook_blue_app_sso";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1099705868:
                        strA00 = "frx_messenger_feedback_complete";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1089774478:
                        strA00 = "fts_fetch_eb_messages_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1082356279:
                        strA00 = "fan_hub";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1042777648:
                        strA00 = "fx_inter_app_deeplink_library";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -994067542:
                        str2 = "fb_react_native_resources_waiting_complete";
                        if (str.equals(str2)) {
                        }
                        break;
                    case -992263979:
                        strA00 = "fxcal_linking_product";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -985780472:
                        strA00 = "fa_message_sends_gmc_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -900883105:
                        if (str.equals("fx_linkage_cache_metrics")) {
                            return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                        }
                        break;
                    case -833891680:
                        strA00 = "fx_sso_settings";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -769049303:
                        strA00 = "fts_fetch_occam_threads_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -734616409:
                        strA00 = "fx_passwordless_initiator_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -725524743:
                        strA00 = "frx_messenger_feedback_proactive_warning_load_error";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -699552926:
                        strA00 = AbstractC93724aA.A00(344);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -680662657:
                        strA00 = "fx_accounts_center_security_settings_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -613031447:
                        strA00 = "fx_upsells_product";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -524854278:
                        str3 = "family_device_id_client_library_usage_event";
                        if (!str.equals(str3)) {
                            return HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                        }
                        break;
                    case -463923776:
                        strA00 = AbstractC50862Ofx.A00(228);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -273075052:
                        strA00 = "fx_settings_profile_links";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -215640268:
                        strA00 = ECE.A00(513);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -211375237:
                        strA00 = "fb4a_carrier_signal_v2_ping";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -185839680:
                        strA00 = "fts_error_state";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -90723137:
                        strA00 = "fb4a_login_session_termination_exception";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -75893524:
                        strA00 = "fx_settings_birthday";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 92008248:
                        if (str.equals("fx_reauthentication")) {
                            return 20;
                        }
                        break;
                    case 179214907:
                        strA00 = "fx_identity_product";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 288718380:
                        strA00 = "failed_playing";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 306615502:
                        strA00 = "frx_messenger_feedback_one_on_one_thread_block_tapped";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 502080614:
                        strA00 = "fbmap_client_event_map_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 527314608:
                        str3 = "fx_master_account_client_cache";
                        if (!str.equals(str3)) {
                        }
                        break;
                    case 550020301:
                        strA00 = AbstractC22351AkC.A00(531);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 760685020:
                        strA00 = "fxcal_unlinking_product";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 816847412:
                        strA00 = "features_status";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 889107243:
                        strA00 = "fbresources_auto_retry_loading";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 899153793:
                        str2 = "fbresources_waiting_complete";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 988583227:
                        strA00 = "fbmap_client_event_map_exit";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1013304845:
                        strA00 = "fb_branded_content_logger_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1105879297:
                        strA00 = "fb_location_permission_request_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1126896438:
                        strA00 = "frx_messenger_feedback_or_report_closed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1155927241:
                        strA00 = "fx_passwordless_target_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1197520757:
                        strA00 = "fos_headers_client_logs";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1198414245:
                        strA00 = "forward_send_pressed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1219929441:
                        strA00 = "finished_playing";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1256509338:
                        strA00 = "fx_unified_launcher_logging";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1324096866:
                        strA00 = "fbresources_use_english";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1378010501:
                        strA00 = "fx_authentication";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1405542306:
                        strA00 = "fx_settings_contact_point";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1424549099:
                        strA00 = "fts_fetch_eb_messages_end";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1460905301:
                        strA00 = "fbm_channels_notifications_client_events";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1512269454:
                        strA00 = "fb_meta_ai_silverstone_growth";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1517465518:
                        strA00 = ECE.A00(515);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1603460182:
                        strA00 = "frx_messenger_feedback_or_report_tapped";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1686000210:
                        str2 = "fb_all_string_resources_waiting_complete";
                        if (str.equals(str2)) {
                        }
                        break;
                    case 1688569698:
                        strA00 = "fts_fetch_occam_threads_end";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1694543868:
                        strA00 = "fbmap_client_event_zoom_out";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1769030984:
                        strA00 = "frx_messenger_feedback_proactive_warning_banner_shown";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1861276768:
                        strA00 = "fbmap_client_event_pan_map";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1870099491:
                        strA00 = "fbc_topk_prefix";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1882215695:
                        strA00 = "fbresources_loading_retry";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1924912854:
                        strA00 = "fb_ios_user_visitation_event_1";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1957362079:
                        strA00 = "family_stories_bloks_sticker_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1957459114:
                        strA00 = "fbresources_loading_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1960430318:
                        strA00 = "frx_messenger_feedback_mute_conversation_confirmed";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1968366941:
                        strA00 = "frx_messenger_feedback_mute_conversation_tapped";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 2047970567:
                        strA00 = "friend_finder_legal_opened";
                        if (str.equals(strA00)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 'g':
                switch (str.hashCode()) {
                    case -1853610817:
                        strA002 = "graphql_usage_client";
                        break;
                    case -1839465703:
                        strA002 = AbstractC22351AkC.A00(60);
                        break;
                    case -1675518031:
                        strA002 = "games_service_context_events";
                        break;
                    case -1517217856:
                        strA002 = "group_image_customization_change";
                        break;
                    case -1113520094:
                        strA002 = "games_service_gamer_login";
                        break;
                    case -388433890:
                        strA002 = "graph_phone_book_session_end";
                        break;
                    case -174125260:
                        strA002 = "graph_thread_header_load";
                        break;
                    case -156078844:
                        strA002 = AbstractC165597oP.A00(552);
                        break;
                    case 390295269:
                        strA002 = "graph_phone_book_session_start";
                        break;
                    case 501321541:
                        strA002 = "groups_c4g_engagement_events";
                        break;
                    case 608652175:
                        strA002 = "game_experiences_operational";
                        break;
                    case 610816826:
                        strA002 = AbstractC36434HSp.A00(317);
                        break;
                    case 806220362:
                        strA002 = "graph_phone_book_action";
                        break;
                    case 864631486:
                        strA002 = "games_service_zero_permission";
                        break;
                    case 898036935:
                        strA002 = "gen_ai_studio_msgr_immersion_client_event";
                        break;
                    case 960218863:
                        strA002 = "graph_contact_creation";
                        break;
                    case 1308855729:
                        strA002 = "games_unified_sharing";
                        break;
                    case 1382954958:
                        strA002 = "generalized_consent_logging_event";
                        break;
                    case 1409493257:
                        strA002 = "gaming_coplay_falco_event";
                        break;
                    case 1806228862:
                        strA002 = "generic_xma_template_click";
                        break;
                    case 1836564207:
                        strA002 = "gaming_emoji_pong_pigeon_event";
                        break;
                    default:
                        return -1;
                }
                return !str.equals(strA002) ? -1 : 1;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                i = 1;
                switch (str.hashCode()) {
                    case -2047907563:
                        if (str.equals("hermes_gc")) {
                            return 5000;
                        }
                        break;
                    case 1780340568:
                        strA00 = "handle_mdotme_natively";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1929975823:
                        strA00 = "heart_beat";
                        if (str.equals(strA00)) {
                        }
                        break;
                }
            case 'i':
                i2 = -1;
                switch (str.hashCode()) {
                    case -2146505585:
                        strA003 = "inbox_ad_settings_click";
                        if (str.equals(strA003)) {
                            return i2;
                        }
                        return 1;
                    case -2088123576:
                        strA003 = "iab_launch";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1977985101:
                        strA003 = "inbox_ad_single_line_postclick_timespent";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1893291696:
                        strA003 = AbstractC36434HSp.A00(327);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1699857226:
                        strA003 = "ignore_nux_shown";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1697275273:
                        strA003 = "ig_content_gating_infra_experiments";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1640901131:
                        strA003 = "inbox2_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1604264114:
                        if (str.equals("intl_android_string_impressions")) {
                            return SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        }
                        return -1;
                    case -1545627641:
                        strA003 = "instagram_notification_delivery_server";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1461929019:
                        strA003 = AbstractC44809L6o.A00(437);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1454356816:
                        strA003 = "inbox_ad_unit_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1404690581:
                        strA003 = "inbox_ad_media_viewer_time_spent";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1363079647:
                        strA003 = "inbox_ad_non_click_target_tap";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1222746721:
                        strA003 = "inbox_ad_open_media_viewer";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1115026389:
                        if (!str.equals("ig_content_gating_infra_log_only_test")) {
                            return -1;
                        }
                        c3 = 14;
                        switch (c3) {
                            case 14:
                            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                return 10000000;
                            case 30:
                                return 100;
                            default:
                                return 1;
                        }
                    case -1097476401:
                        strA003 = AbstractC44809L6o.A00(436);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1056783745:
                        strA003 = AbstractC44809L6o.A00(442);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1038377972:
                        strA003 = "instant_games_tournaments_falco";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -910953506:
                        strA003 = "inbox_ad_zero_rating_change";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -867782993:
                        strA003 = AbstractC44809L6o.A00(438);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -849119827:
                        strA003 = "inbox_ad_see_more_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -806701594:
                        strA003 = "ig_quiet_mode_action";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -681320315:
                        strA003 = "inbox_ad_error";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -596803349:
                        strA003 = AbstractC44809L6o.A00(441);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -497926892:
                        strA003 = "instant_games_arcade_toast_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -483047276:
                        strA003 = "immediate_active_seconds";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -407001161:
                        strA003 = "ig_notification_www_triggered_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -311248770:
                        strA003 = "invalid_facebook_user_presence";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -264638262:
                        strA003 = "iorg_campaign_api_fetch";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -239197041:
                        strA003 = "instagram_action_update_profile";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -203169319:
                        return !str.equals("inbox_ad_ad_unit_updated") ? -1 : 100;
                    case -144030692:
                        strA003 = "ig_settings_node_read_success";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -28546478:
                        strA003 = "instagram_action_create_user";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 230553014:
                        strA003 = "instant_reply_setting_toggle";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 269927988:
                        strA003 = "inbox_ad_first_pixel_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 276433608:
                        strA003 = "instant_games_ui_events";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 282139670:
                        strA003 = AbstractC22351AkC.A00(559);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 437782956:
                        strA003 = "inbox_ad_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 445727726:
                        strA003 = "inbox_ad_impression_timespent";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 546051267:
                        strA003 = "ionic_io_stats";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 606843527:
                        strA003 = "instant_games_arcade_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 689640154:
                        strA003 = "iab_first_on_pause";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 714790980:
                        strA003 = "instant_games_arcade_funnel_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 716039954:
                        strA003 = "instagram_action_upload_profile_pic";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 866035880:
                        strA003 = "instagram_action_share_media";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 893475311:
                        strA003 = AbstractC22351AkC.A00(560);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 936638070:
                        strA003 = "inbox_ad_first_pixel_impression_timespent";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 971253024:
                        strA003 = AbstractC44809L6o.A00(443);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1150913331:
                        strA003 = AbstractC44809L6o.A00(440);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1279966177:
                        strA003 = "inbox_ad_unit_hidden_for_zero_rating";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1376502888:
                        strA003 = "instant_reply_setting_dismiss";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1417193912:
                        strA003 = "instant_games_web_funnel_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1488120998:
                        strA003 = "inbox_ad_link_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1516332496:
                        strA003 = "ig_bullying_server_exception_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1629604826:
                        strA003 = "iab_autofill_interaction";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1642186884:
                        strA003 = "ig_age_gating_infra_discrepancies";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1684497806:
                        strA003 = "instant_games_nt_dialogs";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1765820531:
                        strA003 = "instant_games_events_falco";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1799426217:
                        strA003 = "inbox2_vpv";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1845441159:
                        strA003 = "inbox_ad_surface_visibility";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1956712142:
                        strA003 = AbstractC44809L6o.A00(439);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1997708655:
                        strA003 = "inbox2_vr";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 2005416894:
                        strA003 = "ignore_nux_cta_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 2082801639:
                        if (!str.equals("ig_content_gating_infra_production_read_path")) {
                            return -1;
                        }
                        c3 = '?';
                        switch (c3) {
                            case 14:
                            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                break;
                            case 30:
                                break;
                        }
                    default:
                        return -1;
                }
            case 'j':
            case 'k':
            default:
                return A01(str, c);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                i2 = -1;
                switch (str.hashCode()) {
                    case -2140399051:
                        strA003 = "ls_marketplace_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -2100654032:
                        strA003 = "live_location_sharing_session_resume";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -2008014999:
                        strA003 = "ls_add_to_montage";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1973486894:
                        strA003 = AbstractC36434HSp.A00(337);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1840365867:
                        strA003 = "ls_message_search_search_bar_shown";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1827665228:
                        strA003 = "ls_message_search_end";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1813143346:
                        strA003 = "live_map_view_send_pin_completed";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1761564606:
                        strA003 = "ls_tincan_over_wa_send_task";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1707202617:
                        if (!str.equals("leftovers_openurl_and_other")) {
                            return -1;
                        }
                        c4 = '\b';
                        switch (c4) {
                            case '\b':
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                return 100;
                            default:
                                return 1;
                        }
                    case -1685218613:
                        strA003 = ECE.A00(569);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1624203446:
                        strA003 = "ls_rtc_platform_invariant";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1510404755:
                        strA003 = ECE.A00(568);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1510394357:
                        strA003 = "live_map_view_send_pin_error";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1477521856:
                        strA003 = "lois_client_events_fb";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1288973063:
                        strA003 = "ls_persistent_menu_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1249265112:
                        strA003 = "ls_data_trace";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1232012510:
                        strA003 = "ls_rtc_screen_share";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1212197150:
                        strA003 = AbstractC165597oP.A00(592);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1103410915:
                        strA003 = "ls_messenger_integrity_block_facebook_tapped";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1085623390:
                        strA003 = "live_map_view_screen_shown";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -1065005932:
                        strA003 = "ls_rtc_star_rating";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -873895398:
                        strA003 = "link_click_send_tab";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -800469202:
                        strA003 = "ls_messenger_integrity_block_facebook_confirmed";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -799160236:
                        strA003 = "ls_rtc_p2p_e2ee";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -677420681:
                        strA003 = "ls_message_search_thread_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -675553924:
                        strA003 = "ls_rtc_overlayconfig";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -589695673:
                        strA003 = "ls_messenger_integrity_unblock_facebook_confirmed";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -559644393:
                        strA003 = "ls_message_search_search_clicked";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -474320413:
                        strA003 = "ls_rtc_group_e2ee";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -400719452:
                        strA003 = "ls_messenger_integrity_unblock_facebook_tapped";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -355177304:
                        strA003 = "ls_frx_messenger_feedback_proactive_warning_banner_dismissed";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -345167955:
                        strA003 = "ls_business_welcome_page_get_started_button_clicked";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -310725514:
                        strA003 = "ls_msgr_thread_mute_actions";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -204942884:
                        strA003 = "ls_marketplace_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -105367019:
                        strA003 = "ls_message_search_thread_list_click";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case -13718449:
                        strA003 = "ls_rtc_tslog";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 145720515:
                        strA003 = "ls_business_welcome_page_get_started_button_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 167957224:
                        if (!str.equals("ls_database_health")) {
                            return -1;
                        }
                        c4 = '%';
                        switch (c4) {
                            case '\b':
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                break;
                        }
                    case 170542825:
                        strA003 = "ls_frx_messenger_feedback_proactive_warning_banner_secondary_action_tapped";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 253816472:
                        strA003 = AbstractC165597oP.A00(204);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 268448763:
                        strA003 = AbstractC93724aA.A00(1299);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 342048723:
                        strA003 = "log_out";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 391070009:
                        strA003 = "live_map_view_screen_hidden";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 398840787:
                        strA003 = "longtail_class_loads";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 538473894:
                        strA003 = "ls_rtc_star_rating_shown";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 608441243:
                        strA003 = "ls_rtc_call_summary";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 722896198:
                        strA003 = "live_map_view_live_location_started";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 735762066:
                        strA003 = "live_map_view_live_location_stopped";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 739983330:
                        strA003 = "location_state_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 762479760:
                        strA003 = "ls_frx_messenger_feedback_proactive_warning_banner_shown";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 838999729:
                        strA003 = "ls_media_view_load_success";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 924022016:
                        strA003 = "lead_intent_detection_event";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 926599718:
                        strA003 = "login_event_client";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 927396180:
                        strA003 = "live_map_view_recenter_clicked";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 928414464:
                        strA003 = AbstractC93724aA.A00(1300);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 949374512:
                        strA003 = "ls_messenger_integrity_block_facebook_succeeded";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 962899746:
                        strA003 = AbstractC93724aA.A00(164);
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 980837295:
                        strA003 = "ls_message_search_msg_result_chosen";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1020449483:
                        strA003 = "live_map_view_screen_refreshed";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1160148041:
                        strA003 = "ls_messenger_integrity_unblock_facebook_succeeded";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1222706390:
                        strA003 = "ls_media_edits";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1365606137:
                        strA003 = "link_click_share_tab";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1386061105:
                        strA003 = "link_click_copy";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1391411726:
                        strA003 = "ls_message_search_msg_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1430642058:
                        strA003 = "ls_business_icebreaker_displayed";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1469627656:
                        strA003 = "ls_rtc_peer_restart";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1540491948:
                        strA003 = "ls_rtc_peer_connection_summary";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1619595320:
                        strA003 = "ls_media_view_load_failure";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1684707937:
                        strA003 = "ls_rtc_end_call_survey";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1695159845:
                        strA003 = "legacy_upsell_impression";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1729705655:
                        strA003 = "ls_frx_messenger_feedback_proactive_warning_banner_primary_action_tapped";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1755935943:
                        strA003 = "link_click_link_in_thread_settings";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1844576388:
                        strA003 = "ls_tincan_client_error";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 1900628705:
                        strA003 = "ls_mci_trace";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 2030940539:
                        strA003 = "ls_media_view_load_attempt";
                        if (str.equals(strA003)) {
                        }
                        break;
                    case 2100816075:
                        strA003 = AbstractC165597oP.A00(591);
                        if (str.equals(strA003)) {
                        }
                        break;
                    default:
                        return -1;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A04(String str, int i) {
        String strA00;
        switch (i) {
            case 98348168:
                strA00 = "messenger_magic_words_enter_text";
                break;
            case 104264043:
                strA00 = "muted";
                break;
            case 110295259:
                strA00 = "msg_sticker_picker_did_open";
                break;
            case 129941960:
                strA00 = "messenger_ai_home_see_all_impression";
                break;
            case 135405629:
                strA00 = "msg_camera_chat_imagine_impression";
                break;
            case 139254707:
                strA00 = "maa_server_ar_send_sms_code_dispatch";
                break;
            case 140951137:
                strA00 = "m_dot_me_link_clicked";
                break;
            case 149728830:
                strA00 = "messenger_inbox_tray_conversion_click_event";
                break;
            case 172313821:
                strA00 = "meta_ai_logging_event";
                break;
            case 178423828:
                strA00 = "messenger_armadillo_md_security_alerts";
                break;
            case 182104492:
                strA00 = "message_requests_info_banner_shown";
                break;
            case 184725308:
                strA00 = "messenger_ai_home_nux";
                break;
            case 198103857:
                strA00 = "messenger_in_app_badge_impression_aggregate";
                break;
            case 205563603:
                strA00 = "mimicry_upsell_cta_clicked";
                break;
            case 208167019:
                strA00 = "message_requests_bulk_action_tapped";
                break;
            case 208328083:
                strA00 = "messenger_meta_ig_cross_posting_impression_event";
                break;
            case 211477141:
                strA00 = "media_upload_flow_success";
                break;
            case 219164130:
                strA00 = "mwb_upsell_report_after_block_report_tapped";
                break;
            case 224289813:
                strA00 = "messenger_business_smart_suggestions_business_control_mutation_success";
                break;
            case 227058858:
                strA00 = "messenger_memories_consumer";
                break;
            case 233007810:
                strA00 = "msg_remove_sticker_from_recents";
                break;
            case 236378436:
                strA00 = AbstractC93724aA.A00(1395);
                break;
            case 239190743:
                strA00 = "messenger_shops_element_click";
                break;
            case 243949103:
                strA00 = "messenger_thread_details_item_impression";
                break;
            case 255498084:
                strA00 = AbstractC50862Ofx.A00(252);
                break;
            case 259383588:
                strA00 = "msg_null_thread_impression";
                break;
            case 267417429:
                strA00 = "messenger_notification_actions";
                break;
            case 269899901:
                strA00 = AbstractC50862Ofx.A00(95);
                break;
            case 281508382:
                strA00 = "messenger_trep_click";
                break;
            case 284622332:
                strA00 = "mwb_upsell_report_after_block_shown";
                break;
            case 296224184:
                strA00 = "mwb_msgr_search_integrity_event";
                break;
            case 298691132:
                strA00 = "messenger_contextual_awareness_click";
                break;
            case 299508651:
                strA00 = "messenger_business_tools_tab_tab_button_impression";
                break;
            case 308434169:
                strA00 = "messenger_wellbeing_full_block_succeeded";
                break;
            case 329294898:
                strA00 = "messenger_business_faq_setting_client_error_outcome";
                break;
            case 336169400:
                strA00 = AbstractC22351AkC.A00(610);
                break;
            case 359715416:
                strA00 = "mn_story_ads_rendering_info";
                break;
            case 359766526:
                strA00 = "marketplace_chats_ai_actions";
                break;
            case 371482950:
                strA00 = "msg_click_avatar_power_up";
                break;
            case 373894096:
                strA00 = AbstractC36434HSp.A00(348);
                break;
            case 374995552:
                strA00 = "messenger_in_app_badge_click";
                break;
            case 378046491:
                strA00 = "messenger_business_promode_ads_creation_entrypoint_impression";
                break;
            case 387083773:
                strA00 = "mwb_highly_forwarded_indicator_impression";
                break;
            case 391560971:
                strA00 = AbstractC22351AkC.A00(614);
                break;
            case 415445426:
                strA00 = "msg_camera_did_open_ar_use";
                break;
            case 416324386:
                strA00 = AbstractC44809L6o.A00(466);
                break;
            case 422371897:
                strA00 = "messenger_business_promode_enablement_flow_nux_screen_one_click_close_button";
                break;
            case 427721771:
                strA00 = "messenger_wellbeing_restrict_group_warning_leave_confirmed";
                break;
            case 432313767:
                strA00 = "messenger_android_badge";
                break;
            case 437879704:
                strA00 = "messenger_meta_ig_cross_posting_self_pog_ring_impression_event";
                break;
            case 443056850:
                strA00 = "media_upload_transfer_success";
                break;
            case 443812554:
                strA00 = "messenger_ai_home_thread_entrypoint_impression";
                break;
            case 445785357:
                strA00 = "msg_media_picker_albums_did_open";
                break;
            case 446422291:
                strA00 = "message_requests_delete_attempt_multiple";
                break;
            case 447505022:
                strA00 = "maa_server_unified_layer_identification_failure";
                break;
            case 449931183:
                strA00 = AbstractC22351AkC.A00(648);
                break;
            case 459673028:
                strA00 = "maa_server_access_handler_failure";
                break;
            case 465202272:
                strA00 = "msg_click_send_avatar_power_up_type";
                break;
            case 473543583:
                strA00 = "msgr_sinbox_item_list_screen";
                break;
            case 477934958:
                strA00 = AbstractC93724aA.A00(397);
                break;
            case 491061946:
                strA00 = "messenger_ai_home_search_bar_click";
                break;
            case 491121083:
                strA00 = "messenger_business_integrity_message_url_click";
                break;
            case 493641181:
                strA00 = "media_upload_process_skipped";
                break;
            case 511937552:
                strA00 = "messenger_quicksnap_creation_impression_event";
                break;
            case 512921322:
                strA00 = "messenger_business_promode_enablement_flow_nux_screen_one_click_continue_button";
                break;
            case 513314467:
                strA00 = "message_requests_thread_action_tapped";
                break;
            case 521111168:
                strA00 = "messaging_encryption_notification_key_persistency";
                break;
            case 522173224:
                strA00 = ECE.A00(593);
                break;
            case 530482495:
                strA00 = "messenger_business_biim_shortcut_creation_clicked";
                break;
            case 541236072:
                strA00 = AbstractC22351AkC.A00(647);
                break;
            case 553985613:
                strA00 = "mci_continue_from_group_with_blockee_warning_dialog";
                break;
            case 555608687:
                strA00 = "msgr_hiding_privacy_control_event";
                break;
            case 556706423:
                strA00 = "messenger_business_chat_heads_upsell_qp_impression";
                break;
            case 557704288:
                strA00 = "msg_cutout_sticker_impression";
                break;
            case 568108644:
                strA00 = "msg_emoji_picker_did_open";
                break;
            case 582699856:
                strA00 = "messenger_wellbeing_full_block_nux_cancel";
                break;
            case 600527360:
                strA00 = "msg_word_effect_impression";
                break;
            case 606408549:
                strA00 = "maa_server_account_setup_success";
                break;
            case 622025265:
                strA00 = "msgr_menu_event_click";
                break;
            case 638740252:
                strA00 = "maa_server_access_handler_start";
                break;
            case 638883530:
                strA00 = ECE.A00(592);
                break;
            case 644404677:
                strA00 = "msgr_communities_chat_join_flow_start";
                break;
            case 645872878:
                strA00 = "msgr_render_profile";
                break;
            case 655871410:
                strA00 = "messenger_inbox_thread_list_click_event";
                break;
            case 657951373:
                strA00 = "messenger_wellbeing_full_unblock_tapped";
                break;
            case 660056835:
                strA00 = "maa_server_send_sms_code_start";
                break;
            case 660169698:
                strA00 = "msg_click_send_gif";
                break;
            case 662306185:
                strA00 = AbstractC22351AkC.A00(615);
                break;
            case 682413110:
                strA00 = "messenger_business_promode_ads_creation_entrypoint_click";
                break;
            case 691166298:
                strA00 = "mn_story_ads_link_click";
                break;
            case 694436672:
                strA00 = "msg_media_picker_did_send";
                break;
            case 694439605:
                strA00 = "msg_media_picker_did_show";
                break;
            case 698153803:
                strA00 = AbstractC22351AkC.A00(625);
                break;
            case 712215189:
                strA00 = "messenger_integrity_unblock_messages_confirmed";
                break;
            case 715045892:
                strA00 = "maa_server_meta_account_creation_start";
                break;
            case 718434701:
                strA00 = "messenger_ai_summary_impression";
                break;
            case 726257658:
                strA00 = "mwb_group_blockee_messages_tap_to_reveal_action";
                break;
            case 757700414:
                strA00 = "media_post_start";
                break;
            case 773994160:
                strA00 = "media_upload_process_success";
                break;
            case 782926434:
                strA00 = "msg_gif_picker_did_open";
                break;
            case 786922715:
                strA00 = "msg_camera_did_flip_camera";
                break;
            case 791773033:
                strA00 = AbstractC50862Ofx.A00(255);
                break;
            case 794122706:
                strA00 = AbstractC165597oP.A00(636);
                break;
            case 796962490:
                strA00 = "montage_seen_list";
                break;
            case 797696613:
                strA00 = "msg_start_sticker_search";
                break;
            case 808452880:
                strA00 = "messenger_thread_details_open";
                break;
            case 808705425:
                strA00 = AbstractC36434HSp.A00(350);
                break;
            case 810079279:
                strA00 = ECE.A00(184);
                break;
            case 820610363:
                strA00 = "maa_server_lisa_identification_start";
                break;
            case 825886904:
                strA00 = AbstractC36434HSp.A00(355);
                break;
            case 829762909:
                strA00 = AbstractC50862Ofx.A00(254);
                break;
            case 830532366:
                strA00 = "messenger_integrity_block_view_enter";
                break;
            case 830635776:
                strA00 = ECE.A00(616);
                break;
            case 836680135:
                strA00 = "msg_camera_did_open_picker";
                break;
            case 837594970:
                strA00 = "messenger_business_save_reply_persistent_create_button_click";
                break;
            case 839199194:
                strA00 = "messaging_search_client_latency_debug";
                break;
            case 849131445:
                strA00 = "messenger_wellbeing_restrict_tapped";
                break;
            case 855196890:
                strA00 = "messenger_business_smart_suggestions_suggested_replies_candidate_found";
                break;
            case 856828827:
                strA00 = ECE.A00(179);
                break;
            case 872448527:
                strA00 = "messenger_customthreads_click_feedback";
                break;
            case 884110035:
                strA00 = "messenger_wellbeing_restrict_group_warning_continue";
                break;
            case 886821549:
                strA00 = "messenger_combined_viewer_story_impression_event";
                break;
            case 888445731:
                strA00 = "messenger_business_inbox_filter_tab_click";
                break;
            case 898583166:
                strA00 = "message_request_folder_in_inbox_click";
                break;
            case 900199938:
                strA00 = "messenger_business_tools_tab_row_click";
                break;
            case 902551947:
                strA00 = "mwb_upsell_report_after_block_delete_tapped";
                break;
            case 906266573:
                strA00 = "msg_click_sticker_tray";
                break;
            case 913667309:
                strA00 = "messenger_shared_albums_event";
                break;
            case 916053788:
                strA00 = "media_player_update_media_composition";
                break;
            case 916960661:
                strA00 = ECE.A00(177);
                break;
            case 922844711:
                strA00 = "msg_media_picker_did_open_edit";
                break;
            case 923259290:
                strA00 = "msg_media_picker_did_open_save";
                break;
            case 923736831:
                strA00 = "messenger_meta_gallery_impression_event";
                break;
            case 924792714:
                strA00 = "messenger_business_faq_setting_turn_on_or_off_messenger_button_click";
                break;
            case 934032784:
                strA00 = "messenger_business_faq_setting_entry_click";
                break;
            case 946230908:
                strA00 = "messenger_integrity_block_messages_confirmed";
                break;
            case 952275667:
                strA00 = "messenger_write_with_ai_impression";
                break;
            case 954925063:
                strA00 = "message";
                break;
            case 957023300:
                strA00 = "maa_server_account_setup_start";
                break;
            case 986881889:
                strA00 = "msgr_growth_conversations_event";
                break;
            case 1001691473:
                strA00 = "media_upload_chunk_transfer_dequeue";
                break;
            case 1006136815:
                strA00 = "messenger_meta_ig_cross_posting_self_pog_ring_click_event";
                break;
            case 1011620000:
                strA00 = "messenger_profile_picture_click_event";
                break;
            case 1022439385:
                strA00 = AbstractC22351AkC.A00(608);
                break;
            case 1027006572:
                strA00 = "messenger_business_integrity_tda";
                break;
            case 1028103332:
                strA00 = "messenger_inbox_folder_event2";
                break;
            case 1029639497:
                strA00 = AbstractC93724aA.A00(1334);
                break;
            case 1032010621:
                strA00 = AbstractC93724aA.A00(414);
                break;
            case 1038222491:
                strA00 = ECE.A00(31);
                break;
            case 1041028104:
                strA00 = AbstractC36434HSp.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                break;
            case 1050682219:
                strA00 = "messenger_business_ctm_in_thread_banner_impression";
                break;
            case 1065901633:
                strA00 = "messenger_ai_home_uplevel_entry_point_click";
                break;
            case 1066404449:
                strA00 = "messenger_business_faq_inline_nux_impression";
                break;
            case 1071768511:
                strA00 = "maa_server_ntp_eligibility_checks_start";
                break;
            case 1085999446:
                strA00 = "msgr_dma_interop_client_events";
                break;
            case 1094426063:
                strA00 = "messenger_business_tools_tab_row_impression";
                break;
            case 1100270880:
                strA00 = "message_requests_bulk_action_confirmed";
                break;
            case 1120647506:
                strA00 = "maa_server_ar_password_reset_start";
                break;
            case 1121001397:
                strA00 = "messenger_business_faq_setting_qp_dismiss";
                break;
            case 1124103366:
                strA00 = "messenger_ads_ice_breaker_click";
                break;
            case 1130691017:
                strA00 = "messenger_wellbeing_message_unblock_tapped";
                break;
            case 1132517570:
                strA00 = AbstractC93724aA.A00(1393);
                break;
            case 1132670712:
                strA00 = "messenger_business_notification_trigger_quick_action_impression";
                break;
            case 1133231394:
                strA00 = "messenger_highlights_tab_impression_event";
                break;
            case 1137457029:
                strA00 = "messenger_avatar_coin_flip_click_event";
                break;
            case 1140616438:
                strA00 = "msg_camera_did_open_save";
                break;
            case 1147254483:
                strA00 = "message_request_folder_in_inbox_impression";
                break;
            case 1150475551:
                strA00 = "media_upload_start";
                break;
            case 1152287538:
                strA00 = "messenger_business_smart_suggestions_suggested_replies_detector";
                break;
            case 1154946035:
                strA00 = "messenger_business_save_reply_creation_message_action_click";
                break;
            case 1156404036:
                strA00 = "messenger_profile_icon_click";
                break;
            case 1177692614:
                strA00 = "messenger_wellbeing_restrict_bottom_sheet_shown";
                break;
            case 1188922608:
                strA00 = "messenger_ai_home_uplevel_entry_point_impression";
                break;
            case 1190077743:
                strA00 = "messaging_ai_agent_bot_response";
                break;
            case 1192554110:
                strA00 = "messenger_write_with_ai_click";
                break;
            case 1198450926:
                strA00 = "messenger_story_creation_composer_click_event";
                break;
            case 1205978135:
                strA00 = "messenger_ai_home_search_bar_impression";
                break;
            case 1223652441:
                strA00 = "media_upload_transfer_failure";
                break;
            case 1228793624:
                strA00 = "mwa_synthetic_fa_event";
                break;
            case 1238483909:
                strA00 = "messenger_business_biim_spam_folder_impression";
                break;
            case 1247387738:
                strA00 = "messenger_business_chat_heads_upsell_qp_click";
                break;
            case 1256466526:
                strA00 = "messenger_customthreads_click_retry";
                break;
            case 1258903384:
                strA00 = AbstractC22351AkC.A00(616);
                break;
            case 1262677948:
                strA00 = "messenger_quicksnap_consumption_impression_event";
                break;
            case 1270996364:
                strA00 = "msg_camera_did_toggle_view_once";
                break;
            case 1283014734:
                strA00 = "messenger_ai_home_creator_deep_link_click";
                break;
            case 1291394161:
                strA00 = "messenger_wellbeing_unrestrict_succeeded";
                break;
            case 1293091875:
                strA00 = AbstractC93724aA.A00(1370);
                break;
            case 1298941370:
                strA00 = "messenger_combined_viewer_story_click_event";
                break;
            case 1306970667:
                strA00 = "messenger_business_faq_setting_add_question_button_click";
                break;
            case 1308945707:
                strA00 = AbstractC165597oP.A00(645);
                break;
            case 1328206319:
                strA00 = "msg_click_favorite_sticker";
                break;
            case 1329268062:
                strA00 = "messenger_magic_words_did_open";
                break;
            case 1342341543:
                strA00 = "mimicry_avatar_sticker_tapped";
                break;
            case 1350423463:
                strA00 = "mobile_config_param_access_without_exposure";
                break;
            case 1377427015:
                strA00 = "messenger_badge_count";
                break;
            case 1378267018:
                strA00 = "mqtt_get_diffs";
                break;
            case 1399765607:
                strA00 = "messenger_business_app_redirect_messenger_account_switch_start";
                break;
            case 1405736037:
                strA00 = "messenger_nux";
                break;
            case 1409003760:
                strA00 = "messenger_account_status";
                break;
            case 1427551375:
                strA00 = "messenger_integrity_block_messages_tapped";
                break;
            case 1431758593:
                strA00 = "messenger_business_faq_setting_entry_impression";
                break;
            case 1435846413:
                strA00 = "messenger_business_promode_enablement_flow_settings_toggle_impression";
                break;
            case 1440584232:
                strA00 = "messenger_meta_gallery_click_event";
                break;
            case 1467644322:
                strA00 = ECE.A00(602);
                break;
            case 1474317548:
                strA00 = "messenger_magic_words_sent";
                break;
            case 1474689505:
                strA00 = "messenger_ai_agent_profile_sharing";
                break;
            case 1478054495:
                strA00 = "msg_expresion_tray_tab_event";
                break;
            case 1487921569:
                strA00 = "message_request_media_blur_tapped";
                break;
            case 1491397936:
                strA00 = "messenger_wellbeing_message_block_tapped";
                break;
            case 1538107413:
                strA00 = "mci_leave_from_group_with_blockee_warning_dialog";
                break;
            case 1541194688:
                strA00 = "messenger_business_save_reply_item_click";
                break;
            case 1552899348:
                strA00 = "mobile_image_transcode";
                break;
            case 1554589751:
                strA00 = "media_upload_process_failure";
                break;
            case 1563533848:
                strA00 = "messenger_business_promode_ads_creation_optin_flow_click_continue_button";
                break;
            case 1572368624:
                strA00 = "media_upload_segmented_transcode_failure";
                break;
            case 1574312174:
                strA00 = "messenger_ai_home_on_mount";
                break;
            case 1576234568:
                strA00 = "message_collapsing_groups_expand";
                break;
            case 1602423109:
                strA00 = "media_player_created";
                break;
            case 1605258434:
                strA00 = "maa_server_ar_lookup_success";
                break;
            case 1611092109:
                strA00 = "messenger_group_creation_events";
                break;
            case 1612831574:
                strA00 = "messenger_inbox_tray_event";
                break;
            case 1633655476:
                strA00 = "msg_media_picker_did_select";
                break;
            case 1639276773:
                strA00 = "msgr_ai_stickers_feedback";
                break;
            case 1639625454:
                strA00 = "msg_expiration_thread_state";
                break;
            case 1656646277:
                strA00 = "messenger_wellbeing_full_block_bottom_sheet_shown";
                break;
            case 1658717654:
                strA00 = "msgr_setting_accessibility_subsection_start";
                break;
            case 1661429534:
                strA00 = "mnet_impression_bcf";
                break;
            case 1661445434:
                strA00 = "mnet_impression_rtc";
                break;
            case 1664463460:
                strA00 = "media_player_release";
                break;
            case 1665868087:
                strA00 = "msg_mention_list_impression";
                break;
            case 1670389428:
                strA00 = "messenger_ai_home_section_pills_click";
                break;
            case 1682838595:
                strA00 = "msg_long_press_gif";
                break;
            case 1682841362:
                strA00 = "messenger_active_now_and_stories_inventory";
                break;
            case 1698314745:
                strA00 = "media_player_warning";
                break;
            case 1709987097:
                strA00 = "mwb_ts_education_intervention_shown";
                break;
            case 1712910069:
                strA00 = AbstractC93724aA.A00(177);
                break;
            case 1713643465:
                strA00 = "maa_server_ar_send_sms_code_start";
                break;
            case 1718244943:
                strA00 = "msg_camera_did_capture_media";
                break;
            case 1721115805:
                strA00 = "msg_camera_did_capture_photo";
                break;
            case 1726675686:
                strA00 = "msg_camera_did_capture_video";
                break;
            case 1730436366:
                strA00 = AbstractC22351AkC.A00(607);
                break;
            case 1732238366:
                strA00 = "messenger_business_smart_suggestions_auto_reply_failure";
                break;
            case 1740860212:
                strA00 = "msg_suggested_tab_did_close";
                break;
            case 1744480220:
                strA00 = "messenger_business_app_redirect_messenger_inbox_loaded";
                break;
            case 1746843752:
                strA00 = "msg_media_picker_did_toggle_view_once";
                break;
            case 1766704966:
                strA00 = "msgr_in_profile_click";
                break;
            case 1777519607:
                strA00 = "mwb_breadth_forwarding_limit_reached_banner_shown";
                break;
            case 1799790358:
                strA00 = "messenger_integrity_unblock_messages_tapped";
                break;
            case 1803235487:
                strA00 = "message_request_folder_in_inbox_hide_tapped";
                break;
            case 1819384437:
                strA00 = "messenger_business_ctm_admin_text_impression";
                break;
            case 1825561770:
                strA00 = "messenger_business_faq_setting_client_request_success";
                break;
            case 1828408882:
                strA00 = "messenger_open_notif_engagement_event";
                break;
            case 1830428032:
                strA00 = "media_upload_success";
                break;
            case 1836236700:
                strA00 = "messenger_business_app_redirect_messenger_thread_loaded";
                break;
            case 1843350750:
                strA00 = "messenger_business_promode_enablement_flow_nux_screen_two_turn_on";
                break;
            case 1846294571:
                strA00 = "messenger_business_tools_tab_me_setting_entry_impression";
                break;
            case 1854116094:
                strA00 = "messenger_business_faq_setting_qp_impression";
                break;
            case 1859674333:
                strA00 = AbstractC22351AkC.A00(170);
                break;
            case 1866594588:
                strA00 = "meta_account_bloks_event";
                break;
            case 1868914090:
                strA00 = "maa_server_ar_send_sms_code_success";
                break;
            case 1871005399:
                strA00 = "messenger_bulk_action";
                break;
            case 1871607419:
                strA00 = "meta_ai_destination_core_client_events";
                break;
            case 1873945636:
                strA00 = "media_upload_chunk_transfer_success";
                break;
            case 1881142212:
                strA00 = "messenger_order_history_inbox_all_orders_impression";
                break;
            case 1881596422:
                strA00 = "mwb_mark_as_spam_event";
                break;
            case 1881942674:
                strA00 = "messenger_thread_gallery_item_click";
                break;
            case 1882731838:
                strA00 = "messaging_browser_interstitial";
                break;
            case 1884448247:
                strA00 = AbstractC50862Ofx.A00(251);
                break;
            case 1884531003:
                strA00 = AbstractC50862Ofx.A00(253);
                break;
            case 1892029380:
                strA00 = "messenger_note_creation_click_event";
                break;
            case 1906234866:
                strA00 = "meta_ai_imagine_video_gen_events";
                break;
            case 1907782121:
                strA00 = "memory_red_v3";
                break;
            case 1914405089:
                strA00 = "messenger_business_smart_suggestions_suggested_replies_generate";
                break;
            case 1926218263:
                strA00 = "messaging_ai_agent_interactions";
                break;
            case 1933572619:
                strA00 = "maa_server_ar_notif_sending_success";
                break;
            case 1939055665:
                strA00 = "messenger_in_app_badge_impression";
                break;
            case 1947758883:
                strA00 = "messenger_business_inbox_filter_thread_impression";
                break;
            case 1951194505:
                strA00 = "mk_monitoring";
                break;
            case 1953811297:
                strA00 = AbstractC93724aA.A00(1367);
                break;
            case 1962732921:
                strA00 = "media_player_first_frame_rendered";
                break;
            case 1963530094:
                strA00 = AbstractC93724aA.A00(178);
                break;
            case 1968140173:
                strA00 = "messenger_bcf_unrendered_threads_debugging";
                break;
            case 1968579927:
                strA00 = "messenger_thread_notif_setting_change";
                break;
            case 1968594219:
                strA00 = "messenger_business_tools_tab_qp_dismiss";
                break;
            case 1975275348:
                strA00 = AbstractC76793hO.A00(573);
                break;
            case 1978827237:
                strA00 = "message_requests_entrypoint_tap";
                break;
            case 2004785959:
                strA00 = ECE.A00(594);
                break;
            case 2015806658:
                strA00 = "messenger_business_faq_setting_question_response_preview_button_click";
                break;
            case 2019902553:
                strA00 = "messenger_ai_home_see_all_button_clicked";
                break;
            case 2021038080:
                strA00 = "message_request_folder_in_inbox_action";
                break;
            case 2025386404:
                strA00 = "media_player_set_loop";
                break;
            case 2036415364:
                strA00 = AbstractC44809L6o.A00(24);
                break;
            case 2038911780:
                strA00 = "messenger_business_high_messages_per_second_update_status_turn_off";
                break;
            case 2041224263:
                strA00 = "messenger_business_smart_suggestions_suggested_replies_receive_request";
                break;
            case 2056753862:
                strA00 = "msg_composer_impression_avatar_power_up";
                break;
            case 2061607042:
                strA00 = "mobile_http_measurement";
                break;
            case 2077841088:
                strA00 = "messenger_wellbeing_full_unblock_succeeded";
                break;
            case 2078461245:
                strA00 = "messenger_wellbeing_message_block_succeeded";
                break;
            case 2088331133:
                strA00 = "meb_restore_client_logs";
                break;
            case 2102318826:
                strA00 = "mn_story_ads_caption_expand";
                break;
            case 2107279189:
                strA00 = "messenger_combined_viewer_note_click_event";
                break;
            case 2107889326:
                strA00 = "meb_client_logs";
                break;
            case 2111993211:
                strA00 = "messenger_wellbeing_full_block_nux_shown";
                break;
            case 2120997657:
                strA00 = "messenger_highlights_tab_vpv_event";
                break;
            case 2130919908:
                strA00 = ECE.A00(598);
                break;
            case 2144965683:
                strA00 = AbstractC22351AkC.A00(611);
                break;
            default:
                return -1;
        }
        if (str.equals(strA00)) {
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0186 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03df A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A05(String str) {
        char c;
        String strA00;
        int i;
        String strA002;
        String strA003;
        if (str.length() == 0) {
            return -1;
        }
        char lowerCase = Character.toLowerCase(str.charAt(0));
        switch (lowerCase) {
            case 'a':
                return A00(str);
            case 'b':
                i = 1;
                switch (str.hashCode()) {
                    case -2064881732:
                        strA002 = "business_inbox_automation_condition_rule_pass_condition";
                        break;
                    case -2032942253:
                        strA002 = "business_inbox_faq_fuzzy_match_receive";
                        break;
                    case -1924166966:
                        strA002 = "biim_ad_creation_click_persistent_entry_point";
                        break;
                    case -1873850677:
                        strA002 = "business_inbox_suggestion_bar_create";
                        break;
                    case -1660046056:
                        strA002 = "biim_private_reply_comment_tab_impression";
                        break;
                    case -1575790389:
                        strA002 = "bmc_cf_buyer_view_catalog_user_action";
                        break;
                    case -1573422794:
                        strA002 = "biim_smart_suggestions_suggest_as_you_type_impression";
                        break;
                    case -1452342573:
                        strA002 = "biz_contact_tab_click";
                        break;
                    case -1394159072:
                        strA002 = "boosted_component_generic_events";
                        break;
                    case -1290572494:
                        strA002 = "business_inbox_auto_response_send_response";
                        break;
                    case -1267169739:
                        strA002 = "business_inbox_faq_fuzzy_match_match";
                        break;
                    case -1247416192:
                        strA002 = "boosted_component";
                        break;
                    case -1128548164:
                        strA002 = "bot_menu_did_expand_menu";
                        break;
                    case -1075388602:
                        strA002 = "buyer_smart_suggestion";
                        break;
                    case -897952561:
                        strA002 = "business_inbox_icebreaker_update";
                        break;
                    case -885992140:
                        strA002 = "biim_mark_as_x_entrypoint_composer_click";
                        break;
                    case -816607665:
                        strA002 = "biim_smart_suggestions_business_control_menu_click";
                        break;
                    case -792897562:
                        strA002 = "bot_menu_did_switch_from_normal_composer";
                        break;
                    case -773332540:
                        strA002 = "b2mv_entrypoint_attribution_impression";
                        break;
                    case -615699443:
                        strA002 = "business_inbox_ai_generated_faq_match";
                        break;
                    case -562811486:
                        strA002 = "biim_smart_suggestions_business_control_menu_impression";
                        break;
                    case -522070034:
                        if (str.equals("bk_anti_pattern_detection_payload_size_warning_info")) {
                            return HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                        }
                        return -1;
                    case -425906059:
                        strA002 = ECE.A00(138);
                        break;
                    case -291437886:
                        strA002 = "biim_ad_creation_qp_dismiss";
                        break;
                    case -250228343:
                        strA002 = "bot_menu_did_collapse_menu";
                        break;
                    case -206638729:
                        strA002 = "bot_menu_did_switch_to_normal_composer";
                        break;
                    case -200638378:
                        strA002 = "biim_smart_suggestions_suggested_replies_impression";
                        break;
                    case -157549764:
                        strA002 = "business_inbox_automation_create_legacy";
                        break;
                    case -103843335:
                        strA002 = "bic_call_button_click";
                        break;
                    case -74957413:
                        strA002 = "business_inbox_suggestion_bar_failure";
                        break;
                    case 48669190:
                        strA002 = "biim_ad_creation_imp_persistent_entry_point";
                        break;
                    case 257978255:
                        strA002 = "bmo_product_quality_event";
                        break;
                    case 302784238:
                        strA002 = "business_thread_resolution_faq_resolution_signal_trigger";
                        break;
                    case 338299142:
                        strA002 = "business_inbox_ad_context_fetch";
                        break;
                    case 353210350:
                        strA002 = "big_foot_reporter_event";
                        break;
                    case 394949327:
                        strA002 = "business_inbox_automation_update_legacy";
                        break;
                    case 515897874:
                        strA002 = "business_messaging_reengagement_recipient_promotional_message_change";
                        break;
                    case 539692670:
                        strA002 = "bottom_jump_pill_clicked";
                        break;
                    case 768277560:
                        strA002 = "bic_call_button_impression";
                        break;
                    case 944000237:
                        strA002 = "b2mv_entrypoint_attribution_click";
                        break;
                    case 1006139797:
                        strA002 = "bi_extract_web_page_semantic";
                        break;
                    case 1193880620:
                        strA002 = "business_inbox_automation_create";
                        break;
                    case 1206316332:
                        strA002 = "business_messaging_reengagement_recipient_marketing_message_negative_signals_insights_warning";
                        break;
                    case 1207122613:
                        strA002 = "biim_smart_suggestions_suggest_as_you_type_accept";
                        break;
                    case 1388165686:
                        strA002 = "bloks_requests";
                        break;
                    case 1393634953:
                        strA002 = "business_inbox_automation_condition_rule_fail_condition";
                        break;
                    case 1504104917:
                        strA002 = "biim_smart_suggestions_suggested_replies_accept";
                        break;
                    case 1621870349:
                        strA002 = "business_inbox_faq_fuzzy_match_save";
                        break;
                    case 1621879567:
                        strA002 = "business_inbox_faq_fuzzy_match_skip";
                        break;
                    case 1670035153:
                        strA002 = "biim_ad_creation_qp_impression";
                        break;
                    case 1707328505:
                        strA002 = "business_inbox_automation_update";
                        break;
                    case 1949442801:
                        strA002 = "biz_contact_tab_item_click";
                        break;
                    case 1950274053:
                        strA002 = "biim_mark_as_x_thread_details_impression";
                        break;
                    case 2063472228:
                        strA002 = AbstractC165597oP.A00(428);
                        break;
                    case 2102373672:
                        strA002 = "bottom_jump_pill_shown";
                        break;
                    case 2118357278:
                        strA002 = "business_messaging_reengagement_recipient_marketing_message_negative_signals_insights_info";
                        break;
                    default:
                        return -1;
                }
                if (str.equals(strA002)) {
                    return -1;
                }
                return i;
            case 'c':
                switch (str.hashCode()) {
                    case -2130284300:
                        strA00 = "client_load_p2mfeature_success";
                        return str.equals(strA00) ? -1 : 1;
                    case -2080601848:
                        strA00 = "client_execute_dcpiapapi_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2080499974:
                        strA00 = "client_execute_dcpiapapi_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2043974674:
                        strA00 = "customer_information_template";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -2038790333:
                        strA00 = "consent_interactions_action_activate";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1988079031:
                        strA00 = "client_create_iapexternalconfirm_warning";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1885935701:
                        strA00 = "client_create_dcppayment_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1849447010:
                        strA00 = AbstractC36434HSp.A00(285);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1777999913:
                        strA00 = "client_load_p2mpaymentondelivery_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1654405607:
                        strA00 = "change_vote";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1638815306:
                        strA00 = "camera_waterfall_arservices";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1563016834:
                        strA00 = "client_create_dcpquote_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1561399797:
                        strA00 = "creator_messaging_recipient";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1543104253:
                        strA00 = "client_verify_auth_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1531697428:
                        strA00 = "client_load_passkeycreation_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1495454195:
                        strA00 = "close_story_reply_keyboard";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1458030515:
                        strA00 = "click_to_message_ad_app_switch_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1447861996:
                        strA00 = "consent_interactions_custom_on";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1444128050:
                        strA00 = "client_fetch_dcpcatalog_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1405841976:
                        strA00 = "consent_interactions_content_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1390159446:
                        strA00 = "cnp_push_notif_delivered";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1374215095:
                        strA00 = "client_create_dcpprepayment_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1367751899:
                        strA00 = "camera";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1359324125:
                        strA00 = "composer_post_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1346046532:
                        strA00 = "client_load_p2mpaymentondelivery_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1333952273:
                        strA00 = "cancelled_requested_playing";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1314552981:
                        strA00 = "community_messaging_vpv";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1279505639:
                        strA00 = "customer_information_bottomsheet_close";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1256902024:
                        strA00 = "conditional_worker_invocation";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1235267808:
                        strA00 = "consent_interactions_flow_accept";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1234456102:
                        strA00 = AbstractC44809L6o.A00(345);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1234354228:
                        strA00 = AbstractC44809L6o.A00(346);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1231597482:
                        strA00 = AbstractC56223RyW.A00(8);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1179863189:
                        strA00 = "cloud_gaming_session_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1172823602:
                        if (!str.equals(AbstractC93724aA.A00(325))) {
                            return -1;
                        }
                        c = '\"';
                        switch (c) {
                            case '\"':
                            case 'I':
                                return 500;
                            default:
                                return 1;
                        }
                    case -1158329058:
                        strA00 = "create_thread_step";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1131597550:
                        strA00 = "client_load_p2mbottomsheet_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1112189302:
                        strA00 = "client_create_dcpprepayment_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -1084269710:
                        strA00 = "consent_interactions_flow_dismiss";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -948534840:
                        strA00 = AbstractC22351AkC.A00(458);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -886052844:
                        strA00 = "client_create_dcpprequote_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -858137524:
                        strA00 = "cell_tower_federated_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -823204247:
                        strA00 = "client_add_debug_atomic";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -759330185:
                        strA00 = "crm_destination_segmentation_signal_observer_observer_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -752069793:
                        strA00 = "contact_graph_label_backend_entity_update";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -737487297:
                        strA00 = "client_load_p2mthreadbanner_display";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -709340983:
                        strA00 = "consent_interactions_prompt_back";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -709277202:
                        strA00 = "consent_interactions_prompt_deny";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -697822419:
                        strA00 = "client_purchase_gamingteamiap_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -578728534:
                        strA00 = "composer_post_failure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -564614330:
                        strA00 = "call_hours_update_timezone_clicked";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -507622119:
                        strA00 = "creator_messaging_client";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -494930969:
                        strA00 = "communitychatsnotificationsactions";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -479848218:
                        strA00 = "create_account_endpoint_request_received";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -465487818:
                        strA00 = "client_create_iapsynchronize_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -465385944:
                        strA00 = "client_create_iapsynchronize_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -432653470:
                        strA00 = AbstractC44809L6o.A00(348);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -417803117:
                        strA00 = "composer_entry";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -398604254:
                        strA00 = AbstractC76793hO.A00(440);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -388884714:
                        strA00 = "consent_interactions_link_open";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -372020745:
                        strA00 = "counters";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -323497403:
                        strA00 = "chathead_settings_change";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -264880604:
                        strA00 = "consent_interactions_flow_deny";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -211430077:
                        strA00 = "client_registration_token_obtained_from_provider";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -210509279:
                        strA00 = "click_to_message_ad_thread_creation_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -198134835:
                        strA00 = "client_load_p2mfeature_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -198032961:
                        strA00 = "client_load_p2mfeature_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -185574932:
                        strA00 = "commerce_analytics_supply_management_server";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -149974826:
                        strA00 = "click_to_message_ad_thread_navigation_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -136452487:
                        strA00 = "composer_cancel";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -76896671:
                        strA00 = "client_load_p2mbottomsheet_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -75146317:
                        strA00 = AbstractC44809L6o.A00(103);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -70686181:
                        strA00 = "client_create_instantgameiap_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case -69693392:
                        if (!str.equals("contact_upload_ccu_setting_check")) {
                            return -1;
                        }
                        c = 'I';
                        switch (c) {
                            case '\"':
                            case 'I':
                                break;
                        }
                    case 86535057:
                        strA00 = "client_load_dcpiap_fail";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 86636931:
                        strA00 = "client_load_dcpiap_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 94750088:
                        strA00 = "click";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 94756344:
                        strA00 = "close";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 127148578:
                        strA00 = "client_session";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 202291081:
                        strA00 = "consent_interactions_prompt_continue";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 205025968:
                        strA00 = "client_load_dcpiap_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 256516613:
                        strA00 = "client_load_instantgameiap_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 290752944:
                        strA00 = "caa_login_client_events_fb_msgr";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 321333227:
                        strA00 = "client_create_iapsynchronize_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 392922954:
                        strA00 = "consent_interactions_flow_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 420339594:
                        strA00 = "camera_ar_xplat_render_time";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 434965761:
                        strA00 = AbstractC44809L6o.A00(353);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 456694160:
                        strA00 = "client_load_p2mconfirmpayment_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 463078377:
                        strA00 = "caa_passkey_fb";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 496889969:
                        strA00 = AbstractC44809L6o.A00(349);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 499212523:
                        strA00 = "conversation_feedback_view_page";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 531837163:
                        strA00 = AbstractC44809L6o.A00(352);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 616606749:
                        strA00 = "caa_acquisition_client_fb_event";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 620699326:
                        strA00 = "chat_entity_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 628213362:
                        strA00 = AbstractC44809L6o.A00(354);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 681201886:
                        strA00 = "camera_from_qr_code_page";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 752154275:
                        strA00 = "checkpoint_listener_triggered";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 809227127:
                        strA00 = "content_search_final_result";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 811640793:
                        strA00 = "client_registration_initiated";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 817630871:
                        strA00 = "core_counters";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 840402865:
                        strA00 = "client_load_auth_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 865431352:
                        strA00 = "client_activate_gamingteamiap_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 869723243:
                        strA00 = "consent_interactions_prompt_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 900816170:
                        strA00 = "client_execute_dcpiap_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 948285055:
                        strA00 = "client_create_dcpprequote_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 951530617:
                        strA00 = "content";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 956543366:
                        strA00 = "crm_destination_segmentation_signal_observer_observer_early_exit";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 977882585:
                        strA00 = "client_execute_dcpiapapi_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1014446711:
                        strA00 = "cix_warning_screens";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1072186486:
                        strA00 = "contextual_config_exposure";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1148225925:
                        strA00 = "client_fetch_dcpcatalog_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1196331114:
                        strA00 = "consent_interactions_prompt_accept";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1206721138:
                        strA00 = "checkpoint_error_broadcasted";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1242498186:
                        strA00 = "caa_account_recovery_client_events_fb";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1280852840:
                        strA00 = "consent_interactions_prompt_dismiss";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1341722311:
                        strA00 = "client_load_passkeycreation_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1342741447:
                        strA00 = AbstractC44809L6o.A00(347);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1425566205:
                        strA00 = "caa_dnd_fb";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1429746583:
                        strA00 = AbstractC44809L6o.A00(355);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1452370383:
                        strA00 = "checkpoint_error_received";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1578516131:
                        strA00 = "client_load_p2mconfirmpayment_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1579453008:
                        strA00 = "consumer_business_chat_animated_header_impression";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1619157742:
                        strA00 = "client_load_instantgameiap_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1696172539:
                        strA00 = "client_activate_gamingteamiap_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1700384566:
                        strA00 = AbstractC44809L6o.A00(350);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1700486440:
                        strA00 = AbstractC44809L6o.A00(351);
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1711643793:
                        strA00 = "consumer_business_chat_in_thread_disclosure_clicks";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1893027189:
                        strA00 = "client_create_dcpquote_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1926303951:
                        strA00 = "composer_init";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1926513759:
                        strA00 = "composer_post";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1930655742:
                        strA00 = "client_verify_auth_success";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 1935034605:
                        strA00 = "close_custom_notification_sounds_menu";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 2001411030:
                        strA00 = "crm_destination_segmentation_signal_observer_observer_start";
                        if (str.equals(strA00)) {
                        }
                        break;
                    case 2005053267:
                        strA00 = "crm_destination_segmentation_signal_observer_observer_write";
                        if (str.equals(strA00)) {
                        }
                        break;
                    default:
                        return -1;
                }
            case 'd':
                switch (str.hashCode()) {
                    case -1543207689:
                        strA003 = AnonymousClass000.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                        break;
                    case -1386356682:
                        strA003 = "dialtone_ineligible_interstitial_impression";
                        break;
                    case -1012074133:
                        strA003 = "dialtone_ineligible_interstitial_upgrade_button_click";
                        break;
                    case -967179781:
                        strA003 = "device_status";
                        break;
                    case -950614853:
                        strA003 = "dialtone_wifi_interstitial_become_invisible";
                        break;
                    case -924849934:
                        strA003 = "deidentified_assistant_system_health_fa";
                        break;
                    case -827095134:
                        strA003 = "dialtone_ineligible_interstitial_become_invisible";
                        break;
                    case -590632624:
                        strA003 = "dialtone_wifi_interstitial_back_pressed";
                        break;
                    case -401692313:
                        strA003 = AbstractC22351AkC.A00(23);
                        break;
                    case -368959061:
                        strA003 = "device_model_count_event";
                        break;
                    case -203700195:
                        strA003 = "device_management_hub_event";
                        break;
                    case 99956:
                        strA003 = "dyi";
                        break;
                    case 3088947:
                        strA003 = "dock";
                        break;
                    case 264897028:
                        strA003 = "dialtone_wifi_interstitial_upgrade_button_click";
                        break;
                    case 391378871:
                        strA003 = "dialtone_ineligible_interstitial_back_pressed";
                        break;
                    case 770255235:
                        strA003 = "disappearing_message_errors";
                        break;
                    case 1008149519:
                        strA003 = "dialtone_wifi_interstitial_impression";
                        break;
                    case 1159069887:
                        strA003 = "dialtone_whitelisted_impression";
                        break;
                    default:
                        return -1;
                }
                return !str.equals(strA003) ? -1 : 1;
            case 'e':
                i = 1;
                switch (str.hashCode()) {
                    case -2061459800:
                        strA002 = "existing_poll_submit_success";
                        break;
                    case -2049812588:
                        return str.equals("exported_same_app_identifier") ? 100 : -1;
                    case -1954565698:
                        strA002 = "error_during_platform_web_share_flow";
                        break;
                    case -1475648663:
                        strA002 = "effect_cache_eviction_report";
                        break;
                    case -1352239750:
                        strA002 = AbstractC50862Ofx.A00(83);
                        break;
                    case 96784904:
                        strA002 = "error";
                        break;
                    case 934076718:
                        strA002 = "encrypted_backup_upload_failure";
                        break;
                    case 1492516519:
                        strA002 = "echo_task_handled_failure";
                        break;
                    case 1661558078:
                        strA002 = "email_auto_confirm_failure";
                        break;
                    default:
                        return -1;
                }
                if (str.equals(strA002)) {
                }
                break;
            case 'k':
                strA003 = "keyframes_frame_perf_report";
                if (!str.equals(strA003)) {
                }
                break;
            case 'y':
                switch (str.hashCode()) {
                    case -1320703861:
                        strA003 = "yp_messenger_family_center_setup_client_event";
                        break;
                    case -835817341:
                        strA003 = AbstractC22351AkC.A00(780);
                        break;
                    case 492571014:
                        strA003 = "yp_ig_family_center_server_event";
                        break;
                    case 670519440:
                        strA003 = "yp_frl_family_center_core_client_event";
                        break;
                    default:
                        return -1;
                }
                if (!str.equals(strA003)) {
                }
                break;
            default:
                return A03(str, lowerCase);
        }
    }
}
