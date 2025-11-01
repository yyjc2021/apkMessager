package p000X;

import com.facebook.quicklog.MarkerEditor;

/* renamed from: X.3yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85653yq {
    public static final void A00(MarkerEditor markerEditor, C85633yo c85633yo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        markerEditor.annotate("join_id", c85633yo.A01);
        markerEditor.annotate("qpl_join__source_clock", "unreliable");
        markerEditor.annotate("qpl_join__absolute_time_origin_ms", jCurrentTimeMillis);
        markerEditor.annotate("qpl_join__source_is_primary", c85633yo.A02);
    }
}
