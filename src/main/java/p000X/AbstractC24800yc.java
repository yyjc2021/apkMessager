package p000X;

import com.facebook.profilo.ipc.TraceContext;

/* renamed from: X.0yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC24800yc {
    public static void A00(C055401p c055401p) {
        for (TraceContext traceContext : c055401p.A0B()) {
            if ((traceContext.A03 & 2) == 0) {
                C055401p.A07(c055401p, traceContext.A0B, traceContext.A01, 0, 5, traceContext.A05);
            }
        }
    }
}
