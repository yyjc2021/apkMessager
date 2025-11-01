package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Mgm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47357Mgm {
    public static String A00(Integer num, Integer num2) {
        String strA00;
        String strA002;
        switch (num2.intValue()) {
            case 0:
                strA00 = "arcade";
                break;
            case 1:
                strA00 = "bookmark";
                break;
            case 2:
                strA00 = "bot_thread";
                break;
            case 3:
                strA00 = "chat_thread";
                break;
            case 4:
                strA00 = "coplay";
                break;
            case 5:
                strA00 = "data_bug";
                break;
            case 6:
                strA00 = "ecosystem_main_feed";
                break;
            case 7:
                strA00 = AbstractC56223RyW.A00(143);
                break;
            case 8:
                strA00 = "facebook_page";
                break;
            case 9:
                strA00 = "game_list";
                break;
            case 10:
                strA00 = "game_player";
                break;
            case 11:
                strA00 = "home_screen";
                break;
            case 12:
                strA00 = "link";
                break;
            case 13:
                strA00 = "main_games_tab";
                break;
            case 14:
                strA00 = "notification";
                break;
            default:
                strA00 = "reels";
                break;
        }
        switch (num.intValue()) {
            case 0:
                strA002 = "a2u_arcade_unit";
                break;
            case 1:
                strA002 = "'a2u_bot_menu'";
                break;
            case 2:
                strA002 = "'a2u_bot_message'";
                break;
            case 3:
                strA002 = "'a2u_feed_unit'";
                break;
            case 4:
                strA002 = "'a2u_jewel_notification'";
                break;
            case 5:
                strA002 = "'a2u_quick_promotion'";
                break;
            case 6:
                strA002 = "'a2u_tab_notification'";
                break;
            case 7:
                strA002 = "admin_message";
                break;
            case 8:
                strA002 = "ads";
                break;
            case 9:
                strA002 = "aloha_gamehost";
                break;
            case 10:
                strA002 = AbstractC76793hO.A00(135);
                break;
            case 11:
                strA002 = "aymt";
                break;
            case 12:
                strA002 = "bot_menu";
                break;
            case 13:
                strA002 = "bot_null_state";
                break;
            case 14:
                strA002 = "brackets";
                break;
            case 15:
                strA002 = "canvas";
                break;
            case 16:
                strA002 = "chaining";
                break;
            case 17:
                strA002 = "CLOUD_REENGAGEMENT_NOTIFICATION";
                break;
            case 18:
                strA002 = "context_choose";
                break;
            case 19:
                strA002 = "context_create";
                break;
            case 20:
                strA002 = "context_update";
                break;
            case 21:
                strA002 = "coplay";
                break;
            case 22:
                strA002 = "custom_share";
                break;
            case 23:
                strA002 = "custom_update";
                break;
            case 24:
                strA002 = "custom_invite";
                break;
            case 25:
                strA002 = "custom_invite_share";
                break;
            case 26:
                strA002 = "data_bug";
                break;
            case 27:
                strA002 = "embedded_player";
                break;
            case 28:
                strA002 = "emoji_easter_egg";
                break;
            case 29:
                strA002 = "fb_redirection_tab";
                break;
            case 30:
                strA002 = "fb_gg_link";
                break;
            case 31:
                strA002 = "game_push_notification";
                break;
            case 32:
                strA002 = "game_share";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                strA002 = "game_switch";
                break;
            case 34:
                strA002 = "gamehub";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                strA002 = "gamehub_bookmarks";
                break;
            case 36:
                strA002 = "games_hub_search";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                strA002 = "games_tab_notification";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                strA002 = "group_games_tab";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                strA002 = "group_tournaments";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                strA002 = "home_screen_shortcut";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                strA002 = "instant_tournament_sticker";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                strA002 = "leaderboards";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                strA002 = "live_video";
                break;
            case 44:
                strA002 = "m_me_link";
                break;
            case 45:
                strA002 = "m_suggestions";
                break;
            case 46:
                strA002 = "messenger_business_attachment";
                break;
            case 47:
                strA002 = "messenger_composer";
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                strA002 = "messenger_composer_sms";
                break;
            case 49:
                strA002 = "messenger_dioding";
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                strA002 = "messenger_dioding_tab";
                break;
            case 51:
                strA002 = "messenger_one_line_composer";
                break;
            case 52:
                strA002 = "messenger_sidebar";
                break;
            case 53:
                strA002 = "mini_chaining";
                break;
            case 54:
                strA002 = "new_friend_message_recommendation";
                break;
            case 55:
                strA002 = "non_messenger_wap_notification";
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                strA002 = "page_play_game_button";
                break;
            case 57:
                strA002 = "play_from_post_edge_story";
                break;
            case 58:
                strA002 = "played_from_post_notification";
                break;
            case 59:
                strA002 = PresenceStreamHandler.STREAM_NAME;
                break;
            case 60:
                strA002 = "quick_promotion";
                break;
            case 61:
                strA002 = "ratings";
                break;
            case 62:
                strA002 = "reels_label";
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                strA002 = "reels_punchline";
                break;
            case 64:
                strA002 = "reels_bottomsheet";
                break;
            case 65:
                strA002 = "reels_aggregation_page";
                break;
            case 66:
                strA002 = "reels_ar_game_profile_page_meta_text";
                break;
            case 67:
                strA002 = "reels_ar_game_profile_page_play_button";
                break;
            case 68:
                strA002 = "reels_ar_game_augment_try_it_button";
                break;
            case 69:
                strA002 = "real_time_communication";
                break;
            case 70:
                strA002 = "recently_played";
                break;
            case 71:
                strA002 = "social_plugin";
                break;
            case 72:
                strA002 = "stale_thread_resurrection";
                break;
            case 73:
                strA002 = "stickers";
                break;
            case 74:
                strA002 = "streamer_dashboard";
                break;
            case 75:
                strA002 = "ar_game_story_midcard";
                break;
            case 76:
                strA002 = "toasts";
                break;
            case 77:
                strA002 = "tournament_menu_notification";
                break;
            case 78:
                strA002 = "tournaments";
                break;
            default:
                strA002 = "turn_reminder_notification";
                break;
        }
        return AbstractC10760Rg.A0o("messenger", strA00, strA002, '~', '~');
    }
}
