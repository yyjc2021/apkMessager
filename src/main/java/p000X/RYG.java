package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class RYG implements RejectedExecutionHandler {
    public static final RYG A00 = new RYG();

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        C24750yX.A0K(threadPoolExecutor, "null cannot be cast to non-null type com.instagram.common.util.concurrent.MonitoredThreadPool");
        C55244RdG c55244RdG = (C55244RdG) threadPoolExecutor;
        synchronized (c55244RdG) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Map map = c55244RdG.A01;
            Iterator itA12 = AnonymousClass001.A12(map);
            int i = 0;
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                int iA0G = AbstractC50864Ofz.A0G(entryA13);
                int i2 = ((AtomicInteger) entryA13.getValue()).get();
                if (sbA0k.length() > 0) {
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                sbA0k.append(iA0G);
                if (i2 > i) {
                    i = i2;
                }
            }
            C53650QUu.A00().A00(new PaE(sbA0k));
            c55244RdG.A00 = false;
            map.clear();
        }
    }
}
