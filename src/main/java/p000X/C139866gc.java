package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139866gc {
    public final C273418w A03 = C273518x.A00(16494);
    public final Map A01 = new HashMap();
    public final Set A02 = new HashSet();
    public final Map A00 = new LinkedHashMap();

    @NeverInline
    public static final int A00(C139866gc c139866gc, long j) {
        Map map = c139866gc.A01;
        Long lValueOf = Long.valueOf(j);
        Object objValueOf = map.get(lValueOf);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(AbstractC17160jp.A00());
            map.put(lValueOf, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    @NeverInline
    public static final QuickPerformanceLogger A01(C139866gc c139866gc) {
        return (QuickPerformanceLogger) c139866gc.A03.A00.get();
    }

    public final void A02(long j, boolean z) {
        Map map = this.A01;
        Long lValueOf = Long.valueOf(j);
        if (map.get(lValueOf) != null) {
            Set set = this.A02;
            if (set.contains(lValueOf)) {
                return;
            }
            A01(this).markerPoint(973799426, A00(this, j), z ? "xma_rich_preview" : "xma_flat_link");
            A01(this).markerPoint(973799426, A00(this, j), "xma_render_completed");
            A01(this).markerEnd(973799426, A00(this, j), (short) 2);
            set.add(lValueOf);
        }
    }
}
