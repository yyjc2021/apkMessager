package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;

/* renamed from: X.5qs */
/* loaded from: classes4.dex */
public final class C123095qs extends AbstractC63092tJ {
    public final C273418w A01 = C273518x.A00(16494);
    public final C273418w A00 = C273518x.A00(131160);

    public static final void A00(C4AG c4ag, C123095qs c123095qs, Integer num, String str, short s) {
        Map map;
        if (num != null) {
            C0M4 c0m4 = c123095qs.A01.A00;
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
            int iIntValue = num.intValue();
            if (quickPerformanceLogger.isMarkerOn(454049059, iIntValue)) {
                long jA00 = C273418w.A00(c123095qs.A00);
                A01(c123095qs, num, String.valueOf(str), "end_reason");
                A01(c123095qs, num, Long.valueOf(jA00), AbstractC50862Ofx.A00(5));
                if (c4ag != null && (map = ((AbstractC29761Kr) c4ag).A04) != null) {
                    A01(c123095qs, num, C18O.A0m("origin", map), "origin");
                    A01(c123095qs, num, C18O.A0m("image_format", map), "image_format");
                    A01(c123095qs, num, C18O.A0m("started_as_prefetch", map), "started_as_prefetch");
                    String strA00 = C18M.A00(1253);
                    A01(c123095qs, num, C18O.A0m(strA00, map), strA00);
                }
                C18N.A0W(c0m4).markerEnd(454049059, iIntValue, s);
            }
        }
    }

    public static final void A01(C123095qs c123095qs, Integer num, Object obj, String str) {
        C24750yX.A0G(obj, 2);
        if (num != null) {
            ((QuickPerformanceLogger) c123095qs.A01.A00.get()).markerAnnotate(454049059, num.intValue(), str, obj.toString());
        }
    }
}
