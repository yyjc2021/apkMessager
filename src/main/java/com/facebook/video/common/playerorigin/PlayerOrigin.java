package com.facebook.video.common.playerorigin;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceEventType;
import java.util.Arrays;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.C7V6;
import p000X.EnumC131616Hn;

/* loaded from: classes4.dex */
public final class PlayerOrigin implements Parcelable {
    public static final PlayerOrigin A03;
    public static final PlayerOrigin A04;
    public static final PlayerOrigin A05;
    public static final PlayerOrigin A06;
    public static final PlayerOrigin A07;
    public static final PlayerOrigin A08;
    public static final PlayerOrigin A09;
    public static final PlayerOrigin A0A;
    public static final PlayerOrigin A0B;
    public static final PlayerOrigin A0C;
    public static final PlayerOrigin A0D;
    public static final PlayerOrigin A0E;
    public static final PlayerOrigin A0F;
    public static final PlayerOrigin A0G;
    public static final PlayerOrigin A0H;
    public static final PlayerOrigin A0I;
    public static final PlayerOrigin A0J;
    public static final PlayerOrigin A0K;
    public static final PlayerOrigin A0L;
    public static final PlayerOrigin A0M;
    public static final PlayerOrigin A0N;
    public static final PlayerOrigin A0O;
    public static final PlayerOrigin A0P;
    public static final PlayerOrigin A0Q;
    public static final PlayerOrigin A0R;
    public static final PlayerOrigin A0S;
    public static final PlayerOrigin A0T;
    public static final PlayerOrigin A0U;
    public static final PlayerOrigin A0V;
    public static final PlayerOrigin A0W;
    public static final PlayerOrigin A0X;
    public static final PlayerOrigin A0Y;
    public static final PlayerOrigin A0Z;
    public static final PlayerOrigin A0a;
    public static final PlayerOrigin A0b;
    public static final PlayerOrigin A0c;
    public static final PlayerOrigin A0d;
    public static final PlayerOrigin A0e;
    public static final PlayerOrigin A0f;
    public static final PlayerOrigin A0g;
    public static final PlayerOrigin A0h;
    public static final PlayerOrigin A0i;
    public static final PlayerOrigin A0j;
    public static final PlayerOrigin A0k;
    public static final PlayerOrigin A0l;
    public static final PlayerOrigin A0m;
    public static final PlayerOrigin A0n;
    public static final PlayerOrigin A0o;
    public static final PlayerOrigin A0p;
    public static final PlayerOrigin A0q;
    public static final PlayerOrigin A0r;
    public static final Parcelable.Creator CREATOR;
    public final String A00;
    public final String A01;
    public volatile String A02;

    static {
        EnumC131616Hn enumC131616Hn = EnumC131616Hn.A1O;
        new PlayerOrigin(enumC131616Hn, "actor_profile_video");
        EnumC131616Hn enumC131616Hn2 = EnumC131616Hn.A1U;
        new PlayerOrigin(enumC131616Hn2, "album_feed");
        new PlayerOrigin(EnumC131616Hn.A03, "audio_home");
        new PlayerOrigin(EnumC131616Hn.A04, "autodownload");
        A03 = new PlayerOrigin(EnumC131616Hn.A05, "background_play");
        A04 = new PlayerOrigin(EnumC131616Hn.A06, "bell_multiple");
        new PlayerOrigin(EnumC131616Hn.A08, "biz_disco_feed");
        A05 = new PlayerOrigin(enumC131616Hn, "carousel_video");
        new PlayerOrigin(enumC131616Hn, "channel_view");
        new PlayerOrigin(EnumC131616Hn.A0E, "comment");
        EnumC131616Hn enumC131616Hn3 = EnumC131616Hn.A0G;
        new PlayerOrigin(enumC131616Hn3, "composer");
        A06 = new PlayerOrigin(enumC131616Hn3, "music_attachment");
        new PlayerOrigin(enumC131616Hn3, "composer_selector");
        new PlayerOrigin(enumC131616Hn, "cultural_moments_share");
        new PlayerOrigin(enumC131616Hn, "cm_promotion");
        new PlayerOrigin(EnumC131616Hn.A0K, XplatRemoteAsset.UNKNOWN);
        new PlayerOrigin(EnumC131616Hn.A0M, "direct_inbox_production_video");
        EnumC131616Hn enumC131616Hn4 = EnumC131616Hn.A0P;
        new PlayerOrigin(enumC131616Hn4, "feed_story");
        new PlayerOrigin(enumC131616Hn4, "event_chevron");
        new PlayerOrigin(enumC131616Hn4, "event_cover_video");
        new PlayerOrigin(enumC131616Hn4, "events_live_cta");
        new PlayerOrigin(enumC131616Hn4, "event_pay_to_access_cta");
        new PlayerOrigin(enumC131616Hn4, "event_tour_cover_video");
        EnumC131616Hn enumC131616Hn5 = EnumC131616Hn.A1W;
        new PlayerOrigin(enumC131616Hn5, "events_tour_card");
        new PlayerOrigin(enumC131616Hn5, "EVENT_MULTI_EVENTS_CARD");
        EnumC131616Hn enumC131616Hn6 = EnumC131616Hn.A0R;
        new PlayerOrigin(enumC131616Hn6, "huddle_live_audio");
        new PlayerOrigin(EnumC131616Hn.A0S, "facebook_note");
        EnumC131616Hn enumC131616Hn7 = EnumC131616Hn.A0d;
        A07 = new PlayerOrigin(enumC131616Hn7, "story_tray");
        A08 = new PlayerOrigin(enumC131616Hn, "feed_story");
        new PlayerOrigin(enumC131616Hn, "fb_shorts_native_in_feed_unit");
        new PlayerOrigin(enumC131616Hn, "chevron");
        new PlayerOrigin(enumC131616Hn, "video_inline_pivot");
        new PlayerOrigin(enumC131616Hn, "live_ring");
        new PlayerOrigin(enumC131616Hn, "feed_midcard");
        new PlayerOrigin(enumC131616Hn, "multimedia_post");
        EnumC131616Hn enumC131616Hn8 = EnumC131616Hn.A1Z;
        new PlayerOrigin(enumC131616Hn8, "multimedia_post");
        EnumC131616Hn enumC131616Hn9 = EnumC131616Hn.A0q;
        new PlayerOrigin(enumC131616Hn9, "multimedia_post");
        EnumC131616Hn enumC131616Hn10 = EnumC131616Hn.A23;
        new PlayerOrigin(enumC131616Hn10, "multimedia_post");
        A09 = new PlayerOrigin(enumC131616Hn, "music_attachment");
        EnumC131616Hn enumC131616Hn11 = EnumC131616Hn.A1Q;
        new PlayerOrigin(enumC131616Hn11, "notifications");
        new PlayerOrigin(enumC131616Hn2, "fullscreen_video_uri");
        EnumC131616Hn enumC131616Hn12 = EnumC131616Hn.A26;
        new PlayerOrigin(enumC131616Hn12, "global_search_warion");
        EnumC131616Hn enumC131616Hn13 = EnumC131616Hn.A1p;
        new PlayerOrigin(enumC131616Hn13, "global_search_warion");
        A0A = new PlayerOrigin(enumC131616Hn9, "feed_story");
        new PlayerOrigin(enumC131616Hn9, "chevron");
        new PlayerOrigin(EnumC131616Hn.A1b, "haptic_sound_effect");
        A0B = new PlayerOrigin(EnumC131616Hn.A0s, "huddle_live_audio");
        A0C = new PlayerOrigin(enumC131616Hn2, "inspiration_camera");
        A0D = new PlayerOrigin(enumC131616Hn2, "inspiration_remix");
        EnumC131616Hn enumC131616Hn14 = EnumC131616Hn.A0v;
        A0E = new PlayerOrigin(enumC131616Hn14, "instant_articles");
        new PlayerOrigin(enumC131616Hn14, "shared_video_feed_story");
        new PlayerOrigin(EnumC131616Hn.A0w, "instant_experience");
        new PlayerOrigin(EnumC131616Hn.A0x, "instant_shopping");
        new PlayerOrigin(enumC131616Hn3, "live_video_composer");
        new PlayerOrigin(EnumC131616Hn.A15, "live_video_end_screen");
        new PlayerOrigin(enumC131616Hn12, "live_linear_video_channel");
        new PlayerOrigin(EnumC131616Hn.A16, "living_room");
        new PlayerOrigin(EnumC131616Hn.A18, "living_room_comments");
        EnumC131616Hn enumC131616Hn15 = EnumC131616Hn.A1A;
        new PlayerOrigin(enumC131616Hn15, "living_room_recap_fullscreen");
        new PlayerOrigin(enumC131616Hn15, "living_room_recap_inline");
        EnumC131616Hn enumC131616Hn16 = EnumC131616Hn.A1B;
        A0F = new PlayerOrigin(enumC131616Hn16, "feed_story");
        new PlayerOrigin(enumC131616Hn16, "chevron");
        A0G = new PlayerOrigin(EnumC131616Hn.A0F, "marketplace_tab");
        new PlayerOrigin(EnumC131616Hn.A1D, "media_gallery");
        new PlayerOrigin(enumC131616Hn2, "media_picker");
        EnumC131616Hn enumC131616Hn17 = EnumC131616Hn.A1E;
        A0H = new PlayerOrigin(enumC131616Hn17, "messenger_content_search");
        A0I = new PlayerOrigin(enumC131616Hn17, "gif_message");
        new PlayerOrigin(EnumC131616Hn.A1G, "messenger_kids_threadview_inline");
        A0J = new PlayerOrigin(enumC131616Hn17, "media_manager");
        new PlayerOrigin(enumC131616Hn17, "media_tray_popup_view");
        A0K = new PlayerOrigin(enumC131616Hn17, "media_picker_popup_view");
        new PlayerOrigin(enumC131616Hn17, "direct_viewer_rvp");
        EnumC131616Hn enumC131616Hn18 = EnumC131616Hn.A1J;
        A0N = new PlayerOrigin(enumC131616Hn18, "viewer_rvp");
        A0M = new PlayerOrigin(enumC131616Hn18, "viewer_groot");
        A0L = new PlayerOrigin(enumC131616Hn18, "stories_grid_autoplay");
        A0O = new PlayerOrigin(enumC131616Hn17, "multimedia_editor_preview");
        A0P = new PlayerOrigin(enumC131616Hn17, "multimedia_editor_music_preview");
        A0Q = new PlayerOrigin(EnumC131616Hn.A1H, "messenger_note");
        A0b = new PlayerOrigin(enumC131616Hn17, "media_share_view");
        A0a = new PlayerOrigin(enumC131616Hn17, "thread_video_message_view");
        A0Z = new PlayerOrigin(enumC131616Hn17, "thread_video_message_media_viewer");
        A0X = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_view");
        A0Y = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_view_groot");
        A0R = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_media_viewer");
        A0V = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_media_viewer_thread_view");
        A0T = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_media_viewer_thread_gallery");
        A0S = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_media_viewer_groot");
        A0W = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_media_viewer_thread_view_groot");
        A0U = new PlayerOrigin(enumC131616Hn17, "stax_thread_video_message_media_viewer_thread_gallery_groot");
        new PlayerOrigin(enumC131616Hn17, "stax_ai_studio_immersive_thread_view_groot");
        A0c = new PlayerOrigin(enumC131616Hn17, "viewer_rvp_seg");
        new PlayerOrigin(enumC131616Hn18, "viewer_rvp_seg");
        A0d = new PlayerOrigin(enumC131616Hn17, "xma_shared_video");
        new PlayerOrigin(enumC131616Hn17, "messenger_discover_tab");
        new PlayerOrigin(enumC131616Hn17, "messenger_selfie_sticker");
        new PlayerOrigin(EnumC131616Hn.A1L, "fullscreen");
        new PlayerOrigin(EnumC131616Hn.A1N, "native_templates");
        new PlayerOrigin(EnumC131616Hn.A1P, "native_templates");
        new PlayerOrigin(enumC131616Hn5, "page_cover_video");
        new PlayerOrigin(enumC131616Hn5, "page_header");
        new PlayerOrigin(enumC131616Hn5, "page_tab_episodes");
        new PlayerOrigin(enumC131616Hn5, "page_tab_home");
        new PlayerOrigin(enumC131616Hn5, "page_tab_playlists");
        new PlayerOrigin(enumC131616Hn5, "page_tab_show_videos");
        new PlayerOrigin(enumC131616Hn5, "page_tab_live_tab");
        new PlayerOrigin(enumC131616Hn5, "channel_tab_videos_card");
        new PlayerOrigin(enumC131616Hn5, "video_page_spotlight_unit");
        new PlayerOrigin(enumC131616Hn5, "feed_story");
        new PlayerOrigin(enumC131616Hn5, "action_channel");
        new PlayerOrigin(enumC131616Hn5, "chevron");
        new PlayerOrigin(enumC131616Hn5, "page_video_list_permalink");
        A0f = new PlayerOrigin(enumC131616Hn8, "feed_story");
        new PlayerOrigin(enumC131616Hn8, "faceweb_redirect");
        new PlayerOrigin(enumC131616Hn8, "faceweb_redirect_with_thread");
        new PlayerOrigin(enumC131616Hn8, "notifications");
        new PlayerOrigin(enumC131616Hn8, TraceEventType.Push);
        new PlayerOrigin(EnumC131616Hn.A1a, "multimedia_post");
        A0g = new PlayerOrigin(enumC131616Hn10, "profile_video");
        new PlayerOrigin(enumC131616Hn10, "profile_cover_video");
        new PlayerOrigin(enumC131616Hn10, "profile_cover_video_upload_artwork_preview");
        new PlayerOrigin(enumC131616Hn10, "profile_cover_video_upload_header_preview");
        new PlayerOrigin(enumC131616Hn10, "timeline_video_hub");
        new PlayerOrigin(enumC131616Hn10, "profile_video_preview");
        EnumC131616Hn enumC131616Hn19 = EnumC131616Hn.A1j;
        new PlayerOrigin(enumC131616Hn19, "prompt_post");
        new PlayerOrigin(enumC131616Hn19, "prompt_post_mega_nux");
        new PlayerOrigin(EnumC131616Hn.A0n, "games_tab");
        new PlayerOrigin(EnumC131616Hn.A0m, "games_feed");
        new PlayerOrigin(enumC131616Hn2, "reaction_overlay");
        new PlayerOrigin(enumC131616Hn13, "results_page_mixed_media");
        new PlayerOrigin(EnumC131616Hn.A1o, "saved_dashboard");
        A0h = new PlayerOrigin(enumC131616Hn13, "results");
        new PlayerOrigin(enumC131616Hn13, "null_state");
        new PlayerOrigin(enumC131616Hn13, "feed_answersheet");
        new PlayerOrigin(EnumC131616Hn.A1s, "results");
        new PlayerOrigin(EnumC131616Hn.A1t, "sharesheet");
        A0i = new PlayerOrigin(enumC131616Hn3, "fb_shorts_in_stories_reshare_sticker");
        new PlayerOrigin(EnumC131616Hn.A1v, "simple_picker");
        new PlayerOrigin(enumC131616Hn11, "fb_stories_live_notification");
        A0k = new PlayerOrigin(enumC131616Hn11, "fb_stories_viewersheet");
        A0j = new PlayerOrigin(enumC131616Hn7, "fb_stories_optimistic_video");
        new PlayerOrigin(enumC131616Hn7, "fb_stories_tray");
        new PlayerOrigin(enumC131616Hn7, "fb_stories_viewersheet");
        new PlayerOrigin(enumC131616Hn7, "fb_stories_viewer");
        A0l = new PlayerOrigin(EnumC131616Hn.A21, "unified_camera_roll");
        A0m = new PlayerOrigin(EnumC131616Hn.A22, XplatRemoteAsset.UNKNOWN);
        A0n = new PlayerOrigin(enumC131616Hn10, "feed_story");
        new PlayerOrigin(enumC131616Hn10, "chevron");
        new PlayerOrigin(enumC131616Hn2, "video_album_permalink");
        new PlayerOrigin(EnumC131616Hn.A25, "video_editing_gallery_preview");
        new PlayerOrigin(enumC131616Hn12, "notifications");
        new PlayerOrigin(enumC131616Hn12, TraceEventType.Push);
        new PlayerOrigin(enumC131616Hn12, "saved_dashboard");
        new PlayerOrigin(enumC131616Hn12, "watchlist");
        new PlayerOrigin(enumC131616Hn12, "watchlist_aggregation");
        new PlayerOrigin(enumC131616Hn12, "more_shows_fragment");
        new PlayerOrigin(enumC131616Hn12, "after_party");
        new PlayerOrigin(enumC131616Hn12, "discover_see_all");
        new PlayerOrigin(enumC131616Hn12, "discover_topic_see_all");
        A0r = new PlayerOrigin(enumC131616Hn12, "feed");
        new PlayerOrigin(enumC131616Hn12, "fb_shorts_viewer");
        new PlayerOrigin(EnumC131616Hn.A1x, "fb_shorts_viewer");
        new PlayerOrigin(EnumC131616Hn.A1i, "fb_shorts_viewer");
        new PlayerOrigin(enumC131616Hn12, "topic_feed");
        new PlayerOrigin(enumC131616Hn12, "topic_music");
        A0p = new PlayerOrigin(enumC131616Hn12, "entry_point");
        A0q = new PlayerOrigin(enumC131616Hn12, "entry_point_notifications");
        new PlayerOrigin(enumC131616Hn12, "fb_shorts_native_watch_in_feed_unit");
        new PlayerOrigin(enumC131616Hn, "video_sets");
        new PlayerOrigin(enumC131616Hn12, enumC131616Hn6.toString());
        new PlayerOrigin(EnumC131616Hn.A2G, "youth_fullscreen_video");
        new PlayerOrigin(enumC131616Hn, "quick_promotion");
        A0o = new PlayerOrigin(enumC131616Hn12, "share_sheet");
        new PlayerOrigin(enumC131616Hn, "fb_shorts_ifr_single_video_feed_unit");
        A0e = new PlayerOrigin(enumC131616Hn, "fb_shorts_creation_feed_unit");
        new PlayerOrigin(enumC131616Hn10, "fb_shorts_creation_feed_unit");
        new PlayerOrigin(enumC131616Hn, "fb_shorts_reshare_feed_unit");
        new PlayerOrigin(enumC131616Hn10, "fb_shorts_reshare_feed_unit");
        new PlayerOrigin(EnumC131616Hn.A0Q, "explore_subtab");
        new PlayerOrigin(enumC131616Hn13, "results_video_search_bar");
        new PlayerOrigin(enumC131616Hn13, "results_video_pivot");
        CREATOR = new C186178pZ(98);
    }

    public PlayerOrigin(Parcel parcel) {
        this.A00 = C7V6.A00(parcel.readString()).playerOriginSource;
        this.A01 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof PlayerOrigin) {
                PlayerOrigin playerOrigin = (PlayerOrigin) obj;
                if (!C24750yX.areEqual(this.A00, playerOrigin.A00) || !C24750yX.areEqual(this.A01, playerOrigin.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01});
    }

    public String toString() {
        String strLocaleSafe = this.A02;
        if (strLocaleSafe == null) {
            String str = this.A01;
            if (str == null || str.length() == 0) {
                strLocaleSafe = this.A00;
            } else {
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s::%s", this.A00, str);
                C24750yX.A0C(strLocaleSafe);
            }
            this.A02 = strLocaleSafe;
        }
        return strLocaleSafe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }

    public PlayerOrigin(String str, String str2) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        this.A01 = str2;
    }

    public PlayerOrigin(EnumC131616Hn enumC131616Hn, String str) {
        this(enumC131616Hn.toString(), str);
    }
}
