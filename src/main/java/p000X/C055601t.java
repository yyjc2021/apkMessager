package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.01t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C055601t extends C0JP {
    @Override // p000X.C0JP, p000X.C01a
    public void CN6(TraceContext traceContext, int i) {
        HashSet hashSetA03 = ProvidersRegistry.A00.A03(i);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = hashSetA03.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (sbA0k.length() != 0) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(strA0h);
        }
        Buffer buffer = traceContext.A09;
        BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8126514, 0, 0L), "Active providers"), sbA0k.toString());
    }

    @Override // p000X.C0JP, p000X.C01a
    public void CN5(TraceContext traceContext) {
        long jNanoTime = System.nanoTime();
        Buffer buffer = traceContext.A09;
        BufferLogger.writeBytesEntry(buffer, 0, 83, BufferLogger.writeStandardEntry(buffer, 4, 21, jNanoTime, 0, 0, 0, 0L), "Profilo.ProvidersInitialized");
        BufferLogger.writeStandardEntry(buffer, 4, 22, jNanoTime, 0, 0, 0, 0L);
    }
}
