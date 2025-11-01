package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.Me2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47194Me2 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "admin_message";
            case 2:
                return "custom_admin_message";
            case 3:
                return "game_emoji";
            case 4:
                return "game_share";
            case 5:
                return "game_score_share";
            case 6:
                return "game_inbox_unit";
            case 7:
                return "m_me_link";
            case 8:
                return "game_search";
            case 9:
                return "sticker";
            case 10:
                return "games_hub";
            case 11:
                return "game_bot";
            case 12:
                return "business_attachment";
            case 13:
                return "thread_banner";
            case 14:
                return "bball_emoji";
            case 15:
                return "soccer_emoji";
            case 16:
                return "screenshot_share";
            case 17:
                return "in_game_custom_share";
            case 18:
                return "game_bot_menu";
            case 19:
                return "game_thread_row_cta";
            case 20:
                return "game_push_notification";
            case 21:
                return "rtc";
            case 22:
                return "one_line_composer";
            case 23:
                return "click_to_play_ad";
            case 24:
                return PresenceStreamHandler.STREAM_NAME;
            case 25:
                return "new_friend_bump";
            case 26:
                return "stale_thread_quick_reply";
            case 27:
                return "composer_sms";
            case 28:
                return "more_drawer_browse";
            case 29:
                return "game_switch";
            case 30:
                return "tournament_thread_banner";
            case 31:
                return "tournament_thread_row_cta";
            case 32:
                return "xma_upsell";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "fbgg_link";
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
