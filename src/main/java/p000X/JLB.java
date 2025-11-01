package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JLB {
    public final JRH A00;

    public JLB() {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(16494);
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        JRH jrh = new JRH();
        jrh.A01 = lightweightQuickPerformanceLogger;
        jrh.A00 = AbstractC08010Dg.A01.A05(Integer.MAX_VALUE);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = jrh;
    }
}
