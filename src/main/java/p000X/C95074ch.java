package p000X;

import com.facebook.common.perftest.PerfTestConfig;
import com.facebook.endtoend.EndToEnd;

/* renamed from: X.4ch */
/* loaded from: classes4.dex */
public final class C95074ch {
    public final C0M4 A00 = AbstractC93734aB.A0b();
    public final PerfTestConfig A01 = (PerfTestConfig) C272118f.A01(16474);

    public static boolean A00() {
        boolean zA06;
        synchronized (EndToEnd.class) {
            zA06 = EndToEnd.A06("battery_metrics");
        }
        return zA06;
    }

    public static boolean A01() {
        return A00() || AbstractC28351Dx.A01 || EndToEnd.A05() || EndToEnd.isRunningEndToEndTest() || EndToEnd.A04();
    }
}
