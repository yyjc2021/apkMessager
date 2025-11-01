package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import java.io.File;

/* renamed from: X.00z */
/* loaded from: classes.dex */
public final class C00z extends AbstractC24870yj {
    public static C00z A02;
    public static String A03;
    public static final int A04;
    public static final int A05;
    public C4FV A00;
    public String A01;

    public C00z() {
        super(null, null);
        this.A01 = "UNKNOWN_TRACEID";
    }

    @Override // p000X.AbstractC24870yj
    public synchronized void enable() {
        int iA03 = C0DX.A03(-1366642477);
        TraceContext traceContext = this.mEnablingContext;
        this.A01 = traceContext != null ? AbstractC10760Rg.A0k(traceContext.A0D, "-", A03) : "UNKNOWN_TRACEID";
        if (traceContext != null && this.A00 != null) {
            this.A00.DBy(C01l.A06() ? C01l.A00().Anc(this, traceContext) : null);
        }
        C0DX.A09(-1545402783, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public synchronized void onTraceEnded(TraceContext traceContext, C0MU c0mu) {
        int i;
        int iA03 = C0DX.A03(2135138003);
        TraceContext traceContext2 = this.mEnablingContext;
        if (traceContext2 == null || traceContext.A06 != traceContext2.A06) {
            i = -558508124;
        } else {
            this.A01 = "UNKNOWN_TRACEID";
            C4FV c4fv = this.A00;
            if (c4fv != null) {
                c4fv.DDF(c0mu.Anc(this, traceContext));
            }
            i = -1217778690;
        }
        C0DX.A09(i, iA03);
    }

    static {
        C24890yl c24890yl = ProvidersRegistry.A00;
        A05 = c24890yl.A02("transient_network_data");
        A04 = c24890yl.A02("cell_diagnostic_data");
    }

    public static synchronized C00z A00() {
        if (A02 == null) {
            A02 = new C00z();
            A03 = C17890lF.A00().A03();
        }
        return A02;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A05;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        TraceContext traceContext = this.mEnablingContext;
        File fileAnc = (traceContext == null || !C01l.A06()) ? null : C01l.A00().Anc(this, traceContext);
        C4FV c4fv = this.A00;
        if (c4fv == null || !c4fv.Bc6(fileAnc)) {
            return 0;
        }
        return A05;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(408544169, C0DX.A03(-1367152439));
    }
}
