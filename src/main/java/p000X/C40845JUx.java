package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.JUx */
/* loaded from: classes8.dex */
public final class C40845JUx {
    public final JY7 A00(String str, String str2, int i, boolean z, boolean z2) {
        JY7 jy7;
        synchronized (this) {
            jy7 = new JY7();
            jy7.A01 = i;
            jy7.A04 = str2;
            QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
            jy7.A03 = quickPerformanceLoggerA0m;
            jy7.A02 = C273518x.A00(131140);
            int iA05 = AbstractC08010Dg.A01.A05(Integer.MAX_VALUE) + 1;
            jy7.A00 = iA05;
            if (z || jy7.A04 != null) {
                String strA0i = jy7.A04;
                if (strA0i == null) {
                    strA0i = C18P.A0i();
                }
                jy7.A04 = strA0i;
                AbstractC85643yp.A00(quickPerformanceLoggerA0m, new C85633yo(strA0i, z2), TimeUnit.NANOSECONDS, i, iA05, -1L, true);
            } else {
                quickPerformanceLoggerA0m.markerStart(i, iA05);
            }
            quickPerformanceLoggerA0m.markerAnnotate(i, iA05, "feature_key", str);
            C273418w.A0G(jy7.A02);
            quickPerformanceLoggerA0m.markerAnnotate(i, iA05, "interface", "MESSENGER");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return jy7;
    }
}
