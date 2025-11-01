package p000X;

import android.os.Process;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.QRd */
/* loaded from: classes10.dex */
public final class C53603QRd {
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;
    public final String A04;
    public final Map A05;

    public C53603QRd(C54044Qmv c54044Qmv, String str, String str2, Map map) {
        this.A04 = str;
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A05 = mapA0w;
        this.A01 = -1L;
        this.A02 = -1L;
        this.A00 = -1L;
        this.A03 = true;
        mapA0w.put("waterfall_id", str);
        mapA0w.put("creation_session_id", str);
        mapA0w.put("retry_id", AbstractC53231Q8e.A00(String.valueOf(System.currentTimeMillis())));
        mapA0w.put("is_videolite_flow", "true");
        mapA0w.put("process_id", String.valueOf(Process.myPid()));
        if (str2 != null) {
            this.A05.put("asset_id", AbstractC53231Q8e.A00(str2));
            this.A05.put("video_original_file_path", str2);
        }
        if (c54044Qmv != null) {
            AbstractC93734aB.A1S(c54044Qmv, "media_composition", this.A05);
            this.A05.put("media_composition_hash", c54044Qmv.A0A());
        }
        if (map != null) {
            this.A05.putAll(map);
        }
    }

    public final HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(this.A05);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            if (value != null) {
                mapA0w.put(key, value);
            }
        }
        long j = this.A02;
        long j2 = 0 < j ? j : 0L;
        long j3 = this.A00;
        if (j3 < 0) {
            j3 = this.A01;
        }
        long j4 = j3 - j2;
        if (j4 > 0) {
            AbstractC44810L6p.A1N(TraceFieldType.Duration, mapA0w, j4);
        }
        return mapA0w;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(long j, long j2) {
        boolean z;
        if (this.A03) {
            this.A02 = j;
            this.A00 = j2;
            Map map = this.A05;
            map.put("video_trim_start_time_ms", String.valueOf(j));
            map.put("video_trim_end_time_ms", String.valueOf(j2));
            if (j <= 0) {
                z = j2 > 0;
            }
            map.put("is_video_trim", String.valueOf(z));
        }
    }

    public final void A02(C53733QZw c53733QZw) {
        if (c53733QZw != null) {
            Map map = this.A05;
            String strValueOf = String.valueOf(c53733QZw.A05);
            map.put("source_width", strValueOf);
            String strValueOf2 = String.valueOf(c53733QZw.A03);
            map.put("source_height", strValueOf2);
            if (this.A03) {
                map.put("source_color_space", AbstractC53613QSy.A00(c53733QZw.A01));
                map.put("source_color_transfer", AbstractC53613QSy.A01(c53733QZw.A02));
                map.put("source_bit_rate", String.valueOf(c53733QZw.A06));
                map.put("source_rotation_angle", String.valueOf(c53733QZw.A04));
                long j = c53733QZw.A07;
                map.put("original_video_duration", String.valueOf(j));
                map.put("orig_audio_codec", c53733QZw.A0A);
                map.put("orig_video_codec", c53733QZw.A0B);
                map.put("has_audio_track", String.valueOf(c53733QZw.A0M));
                map.put("media_source_attribution", c53733QZw.A0D);
                AbstractC93734aB.A1S(c53733QZw, "media_metadata", map);
                if (map.containsKey("original_photo_width") && map.containsKey("original_photo_height")) {
                    map.put("generated_video_width", strValueOf);
                    map.put("generated_video_height", strValueOf2);
                }
                this.A01 = j;
            }
        }
    }

    public final void A03(String str) {
        long jA0N = AbstractC50864Ofz.A0N(str);
        boolean z = this.A03;
        Map map = this.A05;
        if (!z) {
            map.put("source_file_size", String.valueOf(jA0N));
            return;
        }
        map.put("video_alias_file_path", str);
        String strValueOf = String.valueOf(jA0N);
        map.put("file_size", strValueOf);
        map.put(AbstractC76793hO.A00(203), strValueOf);
    }
}
