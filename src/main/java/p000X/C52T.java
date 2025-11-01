package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.52T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52T {
    public final QuickPerformanceLogger A00;

    public C52T(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.A00 = quickPerformanceLogger;
    }

    public static final HashMap A00(C6PP c6pp) {
        String str;
        String strValueOf;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("codec_instance_id", String.valueOf(c6pp.codecInstanceId));
        String str2 = c6pp.codecName;
        if (str2 != null) {
            mapA0w.put("name", str2);
        }
        Boolean bool = c6pp.isVideo;
        if (bool != null) {
            mapA0w.put("is_video", bool.equals(AnonymousClass001.A0K()) ? "true" : "false");
        }
        C6PO c6po = c6pp.source;
        C6PN c6pn = c6pp.action;
        if (c6pn != C6PN.A04 && c6pn != C6PN.A02) {
            if (c6pn == C6PN.A05 || c6pn == C6PN.A07) {
                mapA0w.put("action_end", c6pn.name());
                if (c6po != null) {
                    str = "source_end";
                    strValueOf = c6po.name();
                }
            }
            return mapA0w;
        }
        mapA0w.put("action_start", c6pn.name());
        if (c6po != null) {
            mapA0w.put("source_start", c6po.name());
        }
        str = "time_ms";
        strValueOf = String.valueOf(c6pp.timeMs);
        mapA0w.put(str, strValueOf);
        return mapA0w;
    }

    public static final void A01(C52T c52t, Map map, int i) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c52t.A00.markerAnnotate(1909004, i, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        Iterator itA122 = AnonymousClass001.A12(map);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            c52t.A00.markerAnnotate(1909004, i, AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
        }
    }
}
