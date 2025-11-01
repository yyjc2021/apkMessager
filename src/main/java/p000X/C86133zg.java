package p000X;

import android.util.Pair;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C86133zg {
    public static C86133zg A04 = new C86133zg();
    public static final Map A05;
    public List A01 = new ArrayList();
    public final List A02 = new ArrayList();
    public int A00 = 0;
    public final AtomicBoolean A03 = new AtomicBoolean(false);

    static {
        HashMap map = new HashMap();
        map.put("drawee_request_id", "drawee_request_id");
        map.put("videoId", TraceFieldType.VideoId);
        map.put(TraceFieldType.Bitrate, "video_bitrate");
        map.put("streamType", "video_stream_type");
        map.put("startMs", "video_start_ms");
        map.put("durationMs", "video_duration_ms");
        map.put("bufferDurationMs", "bufferDurationMs");
        map.put("isPrefetch", "video_is_prefetch");
        map.put("rlrInKbps", "rlr_in_kbps");
        map.put("videoRequestType", "video_request_type");
        A05 = Collections.unmodifiableMap(map);
    }

    public static synchronized Pair A00() {
        Pair pair;
        C86133zg c86133zg = A04;
        pair = new Pair(c86133zg.A01, Integer.valueOf(c86133zg.A00));
        c86133zg.A01 = AnonymousClass001.A0t();
        c86133zg.A00 = 0;
        return pair;
    }
}
