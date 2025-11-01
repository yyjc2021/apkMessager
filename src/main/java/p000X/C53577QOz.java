package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.QOz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53577QOz {
    public final /* synthetic */ C53937QjI A00;

    public C53577QOz(C53937QjI c53937QjI) {
        this.A00 = c53937QjI;
    }

    public void A00(long j, HashMap map) {
        C53937QjI c53937QjI = this.A00;
        if (map.isEmpty()) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            sbA0k.append(AbstractC52931Pvt.A00(AbstractC50864Ofz.A0G(entryA13)));
            sbA0k.append("(");
            sbA0k.append(entryA13.getValue());
            sbA0k.append(");");
        }
        C51782P2n c51782P2n = new C51782P2n("Failures during input capture");
        c51782P2n.A04("input_capture_error_codes", sbA0k.toString());
        c51782P2n.A04("input_capture_total_frames", String.valueOf(j));
        InterfaceC56158Rwx interfaceC56158Rwx = c53937QjI.A0J;
        long jA06 = AbstractC165607oQ.A06(c53937QjI);
        Map map2 = c51782P2n.mExtras;
        interfaceC56158Rwx.BfC(c51782P2n, "audio_pipeline_error", "debug", "InputCaptureErrors", map2 != null ? AnonymousClass001.A0c("fba_error_code", map2) : null, jA06);
    }

    public void A01(C209519xh c209519xh, boolean z) {
        C53937QjI c53937QjI = this.A00;
        HashMap map = new HashMap(6);
        if (c209519xh.A0E > 30) {
            map.put("render_audio_avg_processing_time_ms", String.valueOf(c209519xh.A00()));
            long j = c209519xh.A05;
            if (j > -1) {
                map.put("render_audio_num_deadline_missed", String.valueOf(j));
            }
            map.put("render_audio_was_recording", String.valueOf(c209519xh.A0L));
            AbstractC50867Og2.A0x(c209519xh, map, c209519xh.A0N / 1000000.0f);
            map.put("render_audio_samples_per_frame", String.valueOf(c209519xh.A0M));
            map.put("render_fba_profile_info", c209519xh.A0I);
            c53937QjI.A0J.BfD(z ? "audio_pipeline_recording_started" : "audio_pipeline_effect_removed", "AudioPipelineController", map, AbstractC165607oQ.A06(c53937QjI));
        }
    }
}
