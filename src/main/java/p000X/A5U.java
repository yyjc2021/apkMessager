package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A5U {
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28061Ce A0B;
    public static final C28061Ce A0C;
    public static final C28061Ce A0D;
    public static final C28061Ce A0E;
    public static final C28061Ce A0F;
    public static final C28061Ce A0G;
    public static final C28061Ce A0H;
    public final C273418w A00 = C273518x.A00(131079);

    static {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "inspiration_prefs/");
        A06 = c28051CdA0K;
        C28061Ce c28061CeA06 = AbstractC28041Cc.A0B.A06("inspiration_prefs/");
        A0D = c28061CeA06;
        A04 = C18O.A0K(c28051CdA0K, "inspiration_camera_shortcut_installed_perf_key");
        A05 = C18O.A0K(c28051CdA0K, "inspiration_num_posts_since_install_dialog_shown");
        A07 = C18O.A0K(c28051CdA0K, "inspiraiton_total_times_shortcut_dialog_shown");
        A0E = c28061CeA06.A06("last_successful_facetracker_prefetch_time_seconds");
        A02 = C18O.A0K(c28051CdA0K, "inspiration_cached_msqrd_compression_capabilies_key");
        A03 = C18O.A0K(c28051CdA0K, "inspiration_cached_msqrd_compression_capabilies_value");
        A01 = C18O.A0K(c28051CdA0K, "auto_save_captured_media");
        A0C = c28061CeA06.A06("facebook_cross_posting_to_instagram_setting");
        A0G = c28061CeA06.A06("text_mode_landing_background_info/");
        A08 = c28061CeA06.A06("platform_sharing_music_sticker_blacklisted_app_ids");
        A0B = c28061CeA06.A06("clicked_promotion_button_keys");
        A0F = c28061CeA06.A06("promotion_button_session_counts");
        A0A = C18O.A0K(c28051CdA0K, "text_mode_last_selected_collection_index");
        A09 = C18O.A0K(c28051CdA0K, "text_mode_last_selected_background_index");
        A0H = c28061CeA06.A06("text_to_speech_last_used_voice_type");
    }

    public static final C28061Ce A00() {
        return A0D.A06(C18O.A0k(C1CO.A03(), 72902418401984590L));
    }

    public static final C29051Hk A01(A5U a5u) {
        return (C29051Hk) C273418w.A0D(a5u.A00);
    }

    public final ImmutableList A02() {
        C4A5 c4a5A03 = C1CO.A03();
        C28061Ce c28061Ce = A0D;
        C28061Ce c28061CeA06 = c28061Ce.A06(C18O.A0k(c4a5A03, 72902607381135486L));
        AB4 ab4 = new AB4();
        ab4.A00 = c28061CeA06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061CeA00 = A00();
        AB4 ab42 = new AB4();
        ab42.A00 = c28061CeA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061CeA062 = c28061Ce.A06("did_show_ai_optimistic_upload_tooltip");
        AB4 ab43 = new AB4();
        ab43.A00 = c28061CeA062;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061CeA063 = c28061Ce.A06("did_show_ai_backdrop_segmentation_nux_and_advanced_to_next_step");
        AB4 ab44 = new AB4();
        ab44.A00 = c28061CeA063;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061CeA064 = c28061Ce.A06("question_sticker_fyt_upsell_count");
        AB3 ab3 = new AB3();
        ab3.A00 = c28061CeA064;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061Ce2 = A0F;
        AB3 ab32 = new AB3();
        ab32.A00 = c28061Ce2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061Ce3 = A0B;
        AB3 ab33 = new AB3();
        ab33.A00 = c28061Ce3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061CeA065 = c28061Ce.A06("swipeable_nux_count");
        AB3 ab34 = new AB3();
        ab34.A00 = c28061CeA065;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C28061Ce c28061Ce4 = AbstractC33643Ft4.A0k;
        AB3 ab35 = new AB3();
        ab35.A00 = c28061Ce4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListM419of = ImmutableList.m419of((Object) ab4, (Object) ab42, (Object) ab43, (Object) ab44, (Object) ab3, (Object) ab32, (Object) ab33, (Object) ab34, (Object) ab35);
        C24750yX.A0C(immutableListM419of);
        return immutableListM419of;
    }
}
