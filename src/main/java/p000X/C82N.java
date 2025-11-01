package p000X;

import android.util.ArrayMap;
import android.util.Pair;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.82N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82N {
    public final C186308pm A00;
    public final BTQ A01;
    public final C88f A02;
    public final C88g A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public C82N(C186308pm c186308pm, BTQ btq, C88f c88f, C88g c88g, Integer num, String str, boolean z, boolean z2) {
        C24750yX.A0G(num, 1);
        this.A01 = btq;
        this.A03 = c88g;
        this.A00 = c186308pm;
        this.A02 = c88f;
        this.A05 = z;
        this.A04 = str;
        this.A06 = z2;
    }

    public final ArrayMap A00() {
        ArrayMap arrayMap = new ArrayMap();
        C186308pm c186308pm = this.A00;
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put("perf_params_disable_eligibility_for_quick_mount", Boolean.valueOf(c186308pm.A01));
        arrayMap2.put("perf_params_disable_warmup", Boolean.valueOf(c186308pm.A03));
        arrayMap2.put("perf_params_is_enabled_bind_params_on_mount", Boolean.valueOf(c186308pm.A04));
        arrayMap2.put("perf_params_prefer_quick_mount", Boolean.valueOf(c186308pm.A05));
        arrayMap2.put("perf_params_should_bind_video_on_mount", Boolean.valueOf(c186308pm.A07));
        arrayMap2.put("perf_params_should_calculate_total_time_spent", Boolean.valueOf(c186308pm.A08));
        arrayMap2.put("perf_params_should_exclude_from_incremental_mount", Boolean.valueOf(c186308pm.A09));
        Object obj = c186308pm.A00;
        if (obj != null) {
            arrayMap2.put("perf_params_warmup_watermark_ms", obj);
        }
        arrayMap2.put("perf_params_use_background_observers_manager", Boolean.valueOf(c186308pm.A0A));
        arrayMap2.put("perf_params_use_scroll_aware_bind_on_mount", Boolean.valueOf(c186308pm.A02));
        arrayMap2.put("perf_params_should_bind_video_on_create_initial_state", Boolean.valueOf(c186308pm.A06));
        arrayMap.putAll(arrayMap2);
        C88f c88f = this.A02;
        ArrayMap arrayMap3 = new ArrayMap();
        Boolean boolA0g = C18N.A0g();
        arrayMap3.put("player_params_force_to_play_from_beginning", boolA0g);
        arrayMap3.put("player_params_is_allowed_reuse_transition_player", Boolean.valueOf(c88f.A06));
        arrayMap3.put("player_params_is_notify_on_mount_state_set", Boolean.valueOf(c88f.A07));
        arrayMap3.put("player_params_is_should_skip_seek_on_mount", Boolean.valueOf(c88f.A08));
        arrayMap3.put("player_params_should_unmute_by_default", Boolean.valueOf(c88f.A09));
        arrayMap3.put("player_params_should_use_global_state_volume", Boolean.valueOf(c88f.A0A));
        arrayMap3.put("player_params_should_use_inline_sound_setting_volume", boolA0g);
        arrayMap3.put("player_params_use_audio_only_component", Boolean.valueOf(c88f.A0B));
        Boolean bool = c88f.A01;
        if (bool != null) {
            arrayMap3.put("player_params_use_live_low_latency", bool);
        }
        arrayMap3.put("player_params_ensure_player_volume_on", boolA0g);
        Float f = c88f.A02;
        if (f != null) {
            arrayMap3.put("player_params_volume_on_mount", f);
        }
        arrayMap3.put("player_params_feed_position", -1);
        arrayMap3.put("player_params_negative_testing_config", StrictModeDI.empty);
        arrayMap3.put("player_params_enable_gl_surface_view", boolA0g);
        arrayMap3.put("player_params_enable_preload_on_create", Boolean.valueOf(c88f.A04));
        arrayMap3.put("player_params_enable_preload_groot", Boolean.valueOf(c88f.A03));
        arrayMap3.put("player_params_enable_preload_on_entered_working_range", Boolean.valueOf(c88f.A05));
        arrayMap3.put("player_params_disable_black_screen_detector_for_surfaces", boolA0g);
        arrayMap.putAll(arrayMap3);
        C88g c88g = this.A03;
        ArrayMap arrayMap4 = new ArrayMap();
        arrayMap4.put("ui_params_add_rounded_corner", Boolean.valueOf(c88g.A01));
        arrayMap4.put("ui_params_display_as_circle", boolA0g);
        arrayMap4.put("ui_params_is_no_flex_grow_on_component_column", boolA0g);
        arrayMap4.put("ui_params_is_should_force_texture_view_match_parent", Boolean.valueOf(c88g.A02));
        arrayMap4.put("ui_params_orientation", AbstractC93734aB.A10());
        arrayMap4.put("ui_params_rounded_corner_radius", Integer.valueOf(c88g.A00));
        arrayMap4.put("ui_params_use_exact_pixel_dimensions", Boolean.valueOf(c88g.A03));
        arrayMap4.put("ui_params_fallback_to_dimensions_from_bounds_defined", boolA0g);
        arrayMap4.put("ui_params_add_transparent_view_over_player_view", boolA0g);
        arrayMap4.put("ui_params_enable_surface_view_transparency_fix", boolA0g);
        arrayMap.putAll(arrayMap4);
        BTQ btq = this.A01;
        ArrayMap arrayMap5 = new ArrayMap();
        Pair pair = (Pair) btq.A01;
        if (pair != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('(');
            sbA0k.append(pair.first);
            sbA0k.append(',');
            sbA0k.append(((EnumC105054wK) pair.second).name());
            sbA0k.append(')');
            arrayMap5.put("video_params_should_mute_on_mount", sbA0k.toString());
        }
        Pair pair2 = (Pair) btq.A02;
        if (pair2 != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append('(');
            sbA0k2.append(pair2.first);
            sbA0k2.append(',');
            sbA0k2.append(((EnumC105054wK) pair2.second).name());
            sbA0k2.append(')');
            arrayMap5.put("video_params_should_play_on_mount", sbA0k2.toString());
        }
        arrayMap.putAll(arrayMap5);
        return arrayMap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.video.groot.integration.profile.base.PlayerProfileConfig");
                C82N c82n = (C82N) obj;
                if (!C24750yX.areEqual(this.A01, c82n.A01) || !C24750yX.areEqual(this.A03, c82n.A03) || !C24750yX.areEqual(this.A00, c82n.A00) || !C24750yX.areEqual(this.A02, c82n.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A01, 1426907647))));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C82N() {
        Integer num = C0RG.A00;
        this(new C186308pm(null, 2047, false, false, false), new BTQ(), new C88f(false, null, true, false, false, false, false, false, false, false, false), new C88g(0, false, false, false), num, null, false, true);
    }
}
