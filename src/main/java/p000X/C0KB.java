package p000X;

import com.facebook.profilo.ipc.TraceContext;

/* renamed from: X.0KB, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0KB extends AbstractC24870yj {
    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return -1;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        return 0;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(-1885709404, C0DX.A03(-507039351));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(286608778, C0DX.A03(1361811259));
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int i;
        int iA03 = C0DX.A03(1828791527);
        if (traceContext.A00 == 2) {
            i = -1558000179;
        } else {
            logOnTraceEnd(traceContext, c0mu);
            i = -1998389700;
        }
        C0DX.A09(i, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceStarted(TraceContext traceContext, C0MU c0mu) {
        int iA03 = C0DX.A03(202722663);
        A02(traceContext);
        C0DX.A09(355906801, iA03);
    }

    public void A02(TraceContext traceContext) {
    }

    public void logOnTraceEnd(TraceContext traceContext, C0MU c0mu) {
    }
}
