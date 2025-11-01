package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.88d, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C88d {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C88d[] A01;
    public static final C88d A02;
    public static final C88d A03;
    public static final C88d A04;
    public static final C88d A05;
    public static final C88d A06;
    public static final C88d A07;
    public static final C88d A08;
    public static final C88d A09;
    public static final C88d A0A;
    public static final C88d A0B;
    public static final C88d A0C;
    public static final C88d A0D;
    public static final C88d A0E;
    public static final C88d A0F;
    public static final C88d A0G;
    public static final C88d A0H;
    public static final C88d A0I;
    public static final C88d A0J;
    public static final C88d A0K;
    public static final C88d A0L;
    public static final C88d A0M;
    public static final C88d A0N;
    public static final C88d A0O;
    public static final C88d A0P;
    public static final C88d A0Q;
    public static final C88d A0R;
    public static final C88d A0S;
    public static final C88d A0T;
    public static final C88d A0U;
    public static final C88d A0V;
    public static final C88d A0W;
    public static final C88d A0X;
    public static final C88d A0Y;
    public static final C88d A0Z;
    public final String consumptionSurface;
    public final String[] entryPoints;
    public final String key;
    public final String playerFormat;
    public final String playerInterfaceType;
    public final String subOrigin;

    static {
        C88d c88d = new C88d("REELS_VIEWER", "reels_viewer", "fb_shorts_viewer", "full_screen", "unified_player_vdd", "unified_video_player", new String[]{"newsfeed", "video_home", "user_timeline", "fb_shorts_bookmark", "messaging", "native_templates", "permalink", "search", "group", "notifications", "fb_stories", "external_deeplink", "fb_shorts", "unified_camera_roll", "profile_reels_tab", "fb_shorts_unified_player", "events", "page_timeline", "friendly_feed", "fb_stories_video_view"}, 0);
        A0J = c88d;
        C88d c88d2 = new C88d("REELS_VIEWER_ADS", "reels_viewer_ads", "fb_shorts_viewer", "full_screen", "unified_player_vdd", "unified_video_player", new String[]{"newsfeed", "video_home", "user_timeline", "fb_shorts_bookmark", "messaging", "native_templates", "permalink", "search", "group", "notifications", "fb_stories", "external_deeplink", "fb_shorts", "unified_camera_roll", "profile_reels_tab", "fb_shorts_unified_player", "events", "page_timeline"}, 1);
        A0K = c88d2;
        C88d c88d3 = new C88d("REELS_VIEWER_FIRST_REEL", "reels_viewer_first_reel", "fb_shorts_viewer", "full_screen", "unified_player_vdd", "unified_video_player", new String[]{"newsfeed", "video_home", "user_timeline", "fb_shorts_bookmark", "messaging", "native_templates", "permalink", "search", "group", "notifications", "fb_stories", "external_deeplink", "fb_shorts", "unified_camera_roll", "profile_reels_tab", "fb_shorts_unified_player", "events", "page_timeline", "friendly_feed", "fb_stories_video_view"}, 2);
        A0L = c88d3;
        C88d c88d4 = new C88d("VOD_VDD_PLAYER", "vod_vdd_player", "fb_shorts_viewer", "full_screen", "vod_vdd_player", "", new String[]{"newsfeed", "video_home", "user_timeline", "permalink", "search", "external_deeplink", "fb_shorts", "saved", "friendly_feed"}, 3);
        A0W = c88d4;
        C88d c88d5 = new C88d("VOD_VDD_PLAYER_FIRST_VIDEO", "vod_vdd_player_first_video", "fb_shorts_viewer", "full_screen", "vod_vdd_player", "", new String[]{"newsfeed", "video_home", "permalink", "search", "external_deeplink", "fb_shorts", "friendly_feed"}, 4);
        A0X = c88d5;
        C88d c88d6 = new C88d("REELS_NATIVE_IN_FEED_UNIT", "reels_native_in_feed_unit", "fb_shorts_native_in_feed_unit", "inline", "", "", new String[]{"newsfeed"}, 5);
        A0H = c88d6;
        C88d c88d7 = new C88d("REELS_NATIVE_WATCH_IN_FEED_UNIT", "reels_native_watch_in_feed_unit", "fb_shorts_native_watch_in_feed_unit", "inline", "", "", new String[]{"video_home"}, 6);
        A0I = c88d7;
        String[] strArr = new String[28];
        System.arraycopy(new String[]{"add_yours_sticker_bottomsheet", "archive", "composer", "feed_inline_viewer", "feed_inline_viewer_tap_to_play", "feed_tab_stories_surface", "from_feed_inline_viewer", "from_profile_timeline_inline_viewer", "inline_comment_actor_photo", "jewel_notification", "push_notification", "notif_story_ring", "optimistic", "shared_permalink", "profile_featured_highlights_non_self", "profile_featured_highlights_self", "profile_pic_in_profile", "profile_ring_autoplay", "reshared_story", "search_result", "search_nullstate", "search_typeahead", "stories_surface", "story_tray", "viewer_sheet_story_ring", "profile_insights", "fb_stories"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"from_friendly_feed_inline_viewer"}, 0, strArr, 27, 1);
        C88d c88d8 = new C88d("STORIES_VIEWER", "stories_viewer", "fb_stories_viewer", "full_screen", "", "", strArr, 7);
        A0S = c88d8;
        C88d c88d9 = new C88d("STORY_TRAY_AUTOPLAY", "story_tray_autoplay", "story_tray_autoplay", "inline", "", "", new String[]{"fb_stories"}, 8);
        A0T = c88d9;
        C88d c88d10 = new C88d("MARKETPLACE_BROWSE_FEED_UNIT", "marketplace_browse_feed_unit", "mp_browse_feed_unit", "inline", "", "", new String[]{"marketplace", "commerce"}, 9);
        A07 = c88d10;
        C88d c88d11 = new C88d("MARKETPLACE_PDP", "marketplace_pdp", "pdp_video", "inline", "", "", new String[]{"marketplace", "commerce"}, 10);
        A08 = c88d11;
        C88d c88d12 = new C88d("MARKETPLACE_PDP_FULL_SCREEN", "marketplace_pdp_full_screen", "pdp_fullscreen_video", "full_screen", "", "", new String[]{"marketplace", "commerce"}, 11);
        A09 = c88d12;
        C88d c88d13 = new C88d("MARKETPLACE_TOP_PICKS_BROWSE_FEED_UNIT", "marketplace_top_picks_browse_feed_unit", "mp_top_picks_browse_feed_unit", "inline", "", "", new String[]{"marketplace", "commerce"}, 12);
        A0A = c88d13;
        C88d c88d14 = new C88d("FB_SHORTS_TAB", "fb_shorts_tab", "fb_shorts_viewer", "full_screen", "reels_tab_viewer", "reels_tab", new String[]{"video_home", "fb_shorts"}, 13);
        A03 = c88d14;
        C88d c88d15 = new C88d("NEWSFEED_FEED_STORY", "newsfeed_feed_story", "feed_story", "inline", "", "", new String[]{"newsfeed"}, 14);
        A0D = c88d15;
        C88d c88d16 = new C88d("FEED_ADS", "feed_ads", "feed_story", "inline", "", "", new String[]{"newsfeed"}, 15);
        A04 = c88d16;
        C88d c88d17 = new C88d("USER_TIMELINE_FEED_STORY", "user_timeline_feed_story", "feed_story", "inline", "", "", new String[]{"user_timeline"}, 16);
        A0U = c88d17;
        C88d c88d18 = new C88d("SEARCH_RESULTS_PAGE", "search_results_page", "search_result_page", "inline", "", "", new String[]{"search", "search_result"}, 17);
        A0O = c88d18;
        C88d c88d19 = new C88d("SEARCH_RESULTS_BLOKS", "search_results_bloks", "", "inline", "", "", new String[]{"search"}, 18);
        A0M = c88d19;
        C88d c88d20 = new C88d("SEARCH_RESULTS_LEGACY", "search_results_legacy", "results", "inline", "", "", new String[]{"search"}, 19);
        A0N = c88d20;
        C88d c88d21 = new C88d("NEWSFEED_IFR_SINGLE_VIDEO_FEED_UNIT", "newsfeed_ifr_single_video_feed_unit", "fb_shorts_ifr_single_video_feed_unit", "inline", "news_feed", "", new String[]{"newsfeed"}, 20);
        A0E = c88d21;
        C88d c88d22 = new C88d("SHORTS_INLINE_CREATION_FEED_UNIT", "shorts_inline_creation_feed_unit", "fb_shorts_creation_feed_unit", "inline", "", "", new String[]{"newsfeed", "user_timeline"}, 21);
        A0P = c88d22;
        C88d c88d23 = new C88d("SHORTS_INLINE_RESHARE_FEED_UNIT", "shorts_inline_reshare_feed_unit", "fb_shorts_reshare_feed_unit", "inline", "", "", new String[]{"newsfeed", "user_timeline"}, 22);
        A0Q = c88d23;
        C88d c88d24 = new C88d("LIVE_ES", "live_es", "", "full_screen", "live_es_player", "", new String[0], 23);
        A05 = c88d24;
        C88d c88d25 = new C88d("LIVE_FEED", "live_feed", "", "inline", "", "", new String[0], 24);
        A06 = c88d25;
        C88d c88d26 = new C88d("VOD_FEED", "vod_feed", "", "inline", "", "", new String[0], 25);
        A0V = c88d26;
        C88d c88d27 = new C88d("WATCH_AND_BROWSE", "watch_and_browse", "watch_and_browse", "watch_with_overlay", "", "", new String[]{"newsfeed", "user_timeline"}, 26);
        A0Y = c88d27;
        C88d c88d28 = new C88d("WATCH_AND_GO", "watch_and_go", "watch_and_go", "mini_player", "", "", new String[]{"live_video"}, 27);
        A0Z = c88d28;
        C88d c88d29 = new C88d("STORIES_RESHARE_STICKER", "stories_reshare_sticker", "fb_shorts_in_stories_reshare_sticker", "inline", "", "", new String[]{"fb_stories"}, 28);
        A0R = c88d29;
        C88d c88d30 = new C88d("MSGR_THREAD_VIEW", "msgr_thread_view", "stax_thread_video_message_view_groot", "inline", "", "", new String[]{"messaging"}, 29);
        A0C = c88d30;
        C88d c88d31 = new C88d("MSGR_MEDIA_VIEWER", "msgr_media_viewer", "stax_thread_video_message_media_viewer_groot", "full_screen", "", "", new String[]{"messaging"}, 30);
        A0B = c88d31;
        C88d c88d32 = new C88d("RECOMMENDATION_FRAMEWORK_STORIES", "recommendation_framework_stories", "", "full_screen", "", "", new String[0], 31);
        A0G = c88d32;
        C88d c88d33 = new C88d("EXPLORE_SURFACE_TAB", "explore_surface_tab", "", "inline", "", "", new String[0], 32);
        A02 = c88d33;
        C88d c88d34 = new C88d("PLAYBACK_DEFAULT", "playback_default", "playback_default", "playback_default", "", "", new String[]{"playback_default"}, 33);
        A0F = c88d34;
        C88d[] c88dArr = new C88d[34];
        System.arraycopy(new C88d[]{c88d, c88d2, c88d3, c88d4, c88d5, c88d6, c88d7, c88d8, c88d9, c88d10, c88d11, c88d12, c88d13, c88d14, c88d15, c88d16, c88d17, c88d18, c88d19, c88d20, c88d21, c88d22, c88d23, c88d24, c88d25, c88d26, c88d27}, 0, c88dArr, 0, 27);
        System.arraycopy(new C88d[]{c88d28, c88d29, c88d30, c88d31, c88d32, c88d33, c88d34}, 0, c88dArr, 27, 7);
        A01 = c88dArr;
        A00 = AbstractC269016z.A00(c88dArr);
    }

    public C88d(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, int i) {
        this.key = str2;
        this.subOrigin = str3;
        this.playerFormat = str4;
        this.consumptionSurface = str5;
        this.playerInterfaceType = str6;
        this.entryPoints = strArr;
    }

    public static C88d valueOf(String str) {
        return (C88d) Enum.valueOf(C88d.class, str);
    }

    public static C88d[] values() {
        return (C88d[]) A01.clone();
    }
}
