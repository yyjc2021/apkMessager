package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.3jo */
/* loaded from: classes3.dex */
public abstract class AbstractC77993jo {
    public static final AtomicInteger A01 = new AtomicInteger(0);
    public C0M4 A00;

    public int A00() {
        return 12845104;
    }

    public C92124Sk A01() {
        int iA00 = A00();
        int andIncrement = A01.getAndIncrement();
        C0M4 c0m4 = this.A00;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(iA00, andIncrement, -1L, TimeUnit.MILLISECONDS);
        if (!((LightweightQuickPerformanceLogger) c0m4.get()).isMarkerOn(iA00, andIncrement, false)) {
            return null;
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        C92124Sk c92124Sk = new C92124Sk();
        c92124Sk.A02 = lightweightQuickPerformanceLogger;
        c92124Sk.A00 = andIncrement;
        c92124Sk.A01 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92124Sk;
    }

    public Map A02(C3GM c3gm) {
        return null;
    }
}
