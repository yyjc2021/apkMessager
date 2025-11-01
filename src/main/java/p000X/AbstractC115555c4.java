package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.5c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC115555c4 {
    public static C2R7 A00(Integer num) {
        return new C2R7(A01(num));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return AbstractC50862Ofx.A00(116);
            case 2:
                return C18M.A00(1067);
            case 3:
                return "started_playing";
            case 4:
                return "paused";
            case 5:
                return "unpaused";
            case 6:
                return "replayed";
            case 7:
                return C18M.A00(1324);
            case 8:
                return "stall_detail";
            case 9:
                return "muted";
            case 10:
                return C18M.A00(600);
            case 11:
                return "seek";
            case 12:
                return "scrubbed";
            case 13:
                return C18M.A00(2233);
            case 14:
                return C18M.A00(2232);
            case 15:
                return C18M.A00(411);
            case 16:
                return "full_screen_onresume";
            case 17:
                return "full_screen_onpause";
            case 18:
                return "video_graphics_info";
            case 19:
                return C18M.A00(2011);
            case 20:
                return "displayed";
            case 21:
                return "video_select_album_permalink";
            case 22:
                return "entered_hd";
            case 23:
                return "exited_hd";
            case 24:
                return "no_surface_update";
            case 25:
                return C18M.A00(2070);
            case 26:
                return "played_for_three_seconds";
            case 27:
                return "guide_entered";
            case 28:
                return "guide_exited";
            case 29:
                return "headset_connected";
            case 30:
                return "headset_disconnected";
            case 31:
                return "spatial_audio_buffer_underrun";
            case 32:
                return "spherical_fallback_entered";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "user_selected_quality";
            case 34:
                return "quality_selector_tapped";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "video_in_spinning";
            case 36:
                return "player_info";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "player_warning";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "caption_change";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "heart_beat";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "rvp_playing_offscreen";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "ad_break_starting_indicator";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "video_license_query";
            case 44:
                return "r2d2_summary";
            case 45:
                return "r2d2_event_validation";
            case 46:
                return "scrubber_dots_shown";
            case 47:
                return "shows_events_click";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "shows_events_vpv";
            case 49:
                return C18M.A00(536);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "failover_signal";
            case 51:
                return "failover_recovery";
            case 52:
                return "failover_error";
            case 53:
                return "watch_growth_outbound_share";
            case 54:
                return "playback_speed_changed";
            case 55:
                return "pollster_submitted";
            default:
                return AbstractC50862Ofx.A00(83);
        }
    }
}
