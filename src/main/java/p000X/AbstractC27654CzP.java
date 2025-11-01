package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.CzP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27654CzP {
    public static Intent A00(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.putExtra(AbstractC44809L6o.A00(21), A01(C0RG.A0B));
        return intent;
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 4:
                return "buy_with_integration_ad";
            case 5:
                return "cart_button";
            case 6:
                return "canvas_product_tagging_ads";
            case 7:
                return "canvas_ads";
            case 8:
                return "canvas_swipe_to_open_ads";
            case 9:
                return AbstractC93724aA.A00(68);
            case 10:
                return "ClientImportDetailOpenInstagramHelper";
            case 11:
                return "consent_alaska_iaw";
            case 12:
                return "cue_sponsored_cta_ads";
            case 13:
                return "DrawerControlsController";
            case 14:
                return "fbbrowser_instant_experience";
            case 15:
                return "fb_cloud_gaming_tos_screen";
            case 16:
                return "fb_gaming_login_native_tos_component";
            case 17:
                return "fb_gaming_login_native_tos_screen";
            case 18:
                return "fb_single_video_integrity_dialog";
            case 19:
                return "fb_instant_games_tos_screen";
            case 20:
                return "fblink";
            case 21:
                return "feed_link";
            case 22:
                return "feed_link_ads";
            case 23:
                return "com.facebook.feedplugins.groupcommerce.GroupCommerceCrowPermalinkIntegrityStatusNoticeSpec";
            case 24:
                return "IGDHscrollShareItemComponentSpec";
            case 25:
                return "IGDirectThreadItemProductShareBubbleComponentSpec";
            case 26:
                return "IntroCardExternalLinksHelper";
            case 27:
                return "lead_gen_ads";
            case 28:
                return "marketplace_ads";
            case 29:
                return "e2ee:messaging_in_blue_xma_click";
            case 30:
                return "open:messaging_in_blue_xma_click";
            case 31:
                return "ozone_apps_information";
            case 32:
                return "page_stories";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "page_story_cta";
            case 34:
                return "page_story_see_more";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return "product_tagging";
            case 36:
                return "profile_action_book_now";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return "profile_action_fbe_custom";
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return "profile_action_get_event_tickets";
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return "profile_action_learn_more";
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return "profile_action_order_food";
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return "profile_action_play_now";
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return "profile_action_shop_now";
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return "profile_action_sign_up";
            case 44:
                return "profile_action_view_menu";
            case 45:
                return "profile_action_watch_now";
            case 46:
                return "profile_action_whatsapp_message";
            case 47:
                return "profile_link_in_bio";
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return "reels_swipe_left_smooth_transition";
            case 49:
                return "search_unit_ads";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return "browser_extensions";
            case 51:
                return "stories_copyright_warning";
            case 52:
                return "surface_highlights";
            default:
                return "browser_tab_selection";
        }
    }
}
