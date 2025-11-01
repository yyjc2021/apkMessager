package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5He, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110715He {
    public final C0M4 A00 = new C271818c(16494);

    @NeverInline
    public C110715He() {
    }

    public void A00(Integer num) {
        ((QuickPerformanceLogger) this.A00.get()).markerEnd(num == C0RG.A00 ? 183516122 : 183504059, (short) 3);
    }

    public void A01(Integer num) {
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        int i;
        if (num == C0RG.A00) {
            quickPerformanceLoggerA0V = C18N.A0V(this.A00);
            i = 183516122;
        } else {
            if (num != C0RG.A01) {
                return;
            }
            quickPerformanceLoggerA0V = C18N.A0V(this.A00);
            i = 183504059;
        }
        quickPerformanceLoggerA0V.markerEnd(i, (short) 2);
    }

    public void A02(Integer num) {
        QuickPerformanceLogger quickPerformanceLoggerA0V;
        int i;
        if (num == C0RG.A00) {
            quickPerformanceLoggerA0V = (QuickPerformanceLogger) this.A00.get();
            i = 183516122;
        } else {
            if (num != C0RG.A01) {
                return;
            }
            quickPerformanceLoggerA0V = C18N.A0V(this.A00);
            i = 183504059;
        }
        quickPerformanceLoggerA0V.markerStart(i);
    }

    public void A03(Integer num, String str, Map map) {
        if (num == C0RG.A00) {
            C0M4 c0m4 = this.A00;
            ((QuickPerformanceLogger) c0m4.get()).markerPoint(183516122, str);
            for (Map.Entry entry : map.entrySet()) {
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(183516122, (String) entry.getKey(), (String) entry.getValue());
            }
            return;
        }
        if (num == C0RG.A01) {
            C0M4 c0m42 = this.A00;
            C18N.A0V(c0m42).markerPoint(183504059, str);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C18N.A0V(c0m42).markerAnnotate(183504059, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
    }

    public void A04(String str) {
        ((QuickPerformanceLogger) this.A00.get()).markerPoint(183516122, str);
    }

    public void A05(String str, Map map) {
        A03(C0RG.A00, str, map);
    }
}
