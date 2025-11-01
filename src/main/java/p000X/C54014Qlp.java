package p000X;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.Qlp */
/* loaded from: classes10.dex */
public final class C54014Qlp {
    public final InterfaceC56076RvQ A00;
    public final Map A01;
    public final AtomicLong A02;

    public C54014Qlp(InterfaceC56076RvQ interfaceC56076RvQ, String str, String str2, Map map) {
        this.A00 = interfaceC56076RvQ;
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A01 = mapA0w;
        this.A02 = new AtomicLong(1L);
        mapA0w.put("composer_session_id", str);
        mapA0w.put("player_session_id", str2);
        if (map != null) {
            mapA0w.putAll(map);
        }
    }

    public static final String A00(Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        for (Object obj : AbstractC23750vr.A07("min_time_to_render_first_frame_during_seek", "avg_rendered_frames_per_seek_second", "avg_max_time_to_render_frame_during_seek", "good_seeks", "acceptable_seeks", "bad_seeks", "very_bad_seeks", "rendered_frames_per_seek_second_bucket", "good_seek_fps", "acceptable_seek_fps", "bad_seek_fps", "very_bad_seek_fps", "total_seek_calls", "total_rendered_frames_during_seek", "total_seek_duration", "seek_reason", "good_seek_ceiling_ms", "acceptable_seek_ceiling_ms", "bad_seek_ceiling_ms")) {
            if (map.containsKey(obj)) {
                mapA0w.put(obj, map.get(obj));
            }
        }
        String strA0j = AbstractC44811L6q.A0j(mapA0w);
        C24750yX.A0C(strA0j);
        return strA0j;
    }

    public static final void A01(C54014Qlp c54014Qlp, String str, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(c54014Qlp.A01);
        if (map != null) {
            mapA0w.putAll(map);
        }
        long andIncrement = c54014Qlp.A02.getAndIncrement();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        AbstractC44810L6p.A1N("ev_cnt", mapA0w2, andIncrement);
        A03("debug_message", mapA0w, mapA0w2);
        A03("debug_error_trace", mapA0w, mapA0w2);
        A03("media_composition_hash", mapA0w, mapA0w2);
        A03("video_tracks_count", mapA0w, mapA0w2);
        A03("device_thermal_status", mapA0w, mapA0w2);
        A03("device_battery_level", mapA0w, mapA0w2);
        A03("demux_decode_wrappers_type_count", mapA0w, mapA0w2);
        A02("debug_rendering_statistics", mapA0w, mapA0w2);
        A02("overall_track_switch_stuck_time_ms", mapA0w, mapA0w2);
        A02("track_switch_stuck_count", mapA0w, mapA0w2);
        A02("track_switch_count", mapA0w, mapA0w2);
        A02("track_switch_between_render_avg", mapA0w, mapA0w2);
        A02("track_switch_between_render_max_avg", mapA0w, mapA0w2);
        A03("reason", mapA0w, mapA0w2);
        A03("retry_attempt_number", mapA0w, mapA0w2);
        A03("decoder_debug_info", mapA0w, mapA0w2);
        A03("media_accuracy_validation_error", mapA0w, mapA0w2);
        A03("media_accuracy_validation_timeout", mapA0w, mapA0w2);
        A03("avg_decoding_time_media_composition_ms", mapA0w, mapA0w2);
        A03("avg_video_demux_time_ms", mapA0w, mapA0w2);
        A03("current_audio_track_position_ns", mapA0w, mapA0w2);
        A03("target_audio_track_position_ns_time_stamp_based", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_ns_max", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_negative_count", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_100_ms_count", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_200_ms_count", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_500_ms_count", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_1000_ms_count", mapA0w, mapA0w2);
        A03("audio_timestamp_clock_diff_bad_count", mapA0w, mapA0w2);
        A03(C18M.A00(548), mapA0w, mapA0w2);
        A03("camera_session_id", mapA0w, mapA0w2);
        mapA0w.put("debug_info", mapA0w2.toString());
        InterfaceC56076RvQ interfaceC56076RvQ = c54014Qlp.A00;
        if (interfaceC56076RvQ != null) {
            interfaceC56076RvQ.logEvent(str, mapA0w);
        }
    }

    public static void A02(Object obj, AbstractMap abstractMap, AbstractMap abstractMap2) {
        if (abstractMap.containsKey(obj)) {
            abstractMap2.put(obj, abstractMap.remove(obj));
        }
    }

    public static void A03(Object obj, AbstractMap abstractMap, AbstractMap abstractMap2) {
        if (abstractMap.containsKey(obj)) {
            abstractMap2.put(obj, abstractMap.get(obj));
        }
    }
}
