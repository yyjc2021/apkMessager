package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.fasterxml.jackson.databind.JsonSerializer;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38961mK {
    public final AtomicReference A01 = new AtomicReference();
    public final C49I A00 = new C38031km(Math.min(64, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), ProcessErrorMonitorANRDetector.START_DELAY_MS);

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A00(AbstractC38111ku abstractC38111ku) {
        JsonSerializer jsonSerializer;
        synchronized (this) {
            C49I c49i = this.A00;
            jsonSerializer = (JsonSerializer) ((C38031km) c49i).A00.get(new C83123tI(abstractC38111ku, false));
        }
        return jsonSerializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JsonSerializer A01(Class cls) {
        JsonSerializer jsonSerializer;
        synchronized (this) {
            C49I c49i = this.A00;
            jsonSerializer = (JsonSerializer) ((C38031km) c49i).A00.get(new C83123tI(cls, false));
        }
        return jsonSerializer;
    }
}
