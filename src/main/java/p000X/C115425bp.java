package p000X;

import java.io.Serializable;

/* renamed from: X.5bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115425bp implements Serializable {
    public static final long serialVersionUID = -5242959457147657421L;
    public final boolean enable_autogen;
    public final boolean enable_cdn_url_logging_in_fb_groot_player;
    public final boolean enable_dropped_frames_metadata;
    public final boolean enable_early_pause_event_to_close_session;
    public final boolean enable_induced_in_play_stall_config_logging;
    public final boolean enable_is_preloaded_logging;
    public final boolean enable_miniplayer_ad_id_tracking;
    public final boolean enable_tasos_video_bwe_metadata;
    public final boolean enable_ups_tags_announcer;
    public final boolean enable_viewpoint_viewability_logging;
    public final boolean enable_player_on_warn_events = false;
    public final boolean enable_warning_from_groot_player = false;
    public final boolean enable_network_connection_status = false;

    public C115425bp(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.enable_autogen = z;
        this.enable_cdn_url_logging_in_fb_groot_player = z2;
        this.enable_dropped_frames_metadata = z3;
        this.enable_early_pause_event_to_close_session = z4;
        this.enable_induced_in_play_stall_config_logging = z5;
        this.enable_is_preloaded_logging = z6;
        this.enable_miniplayer_ad_id_tracking = z7;
        this.enable_tasos_video_bwe_metadata = z8;
        this.enable_ups_tags_announcer = z9;
        this.enable_viewpoint_viewability_logging = z10;
    }
}
