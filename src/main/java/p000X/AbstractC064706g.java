package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.multiprocess.ProfiloMultiProcessTraceListenerImpl;
import com.facebook.profilo.multiprocess.ProfiloMultiProcessTraceServiceImpl;
import com.facebook.profilo.provider.constants.ExternalProviders;
import redex.C$StoreFenceHelper;

/* renamed from: X.06g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC064706g {
    public static void A00(Context context, final String str, boolean z) {
        AbstractC064806h abstractC064806h;
        synchronized (AbstractC064806h.class) {
            if (AbstractC064806h.A00 != null) {
                throw AnonymousClass001.A0P("MultiProcessTraceManager already initialized");
            }
            abstractC064806h = z ? new AbstractC064806h() { // from class: X.06i
                public final C065006k A00;
                public final ProfiloMultiProcessTraceServiceImpl A01;

                @Override // p000X.AbstractC064806h
                public C0z4 A00() {
                    return this.A00;
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceAbort(TraceContext traceContext) {
                    if ((traceContext.A02 & ExternalProviders.A06.A01) != 0) {
                        this.A01.onTraceAbort(traceContext);
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceStart(TraceContext traceContext) {
                    if ((traceContext.A02 & ExternalProviders.A06.A01) != 0) {
                        ProfiloMultiProcessTraceServiceImpl profiloMultiProcessTraceServiceImpl = this.A01;
                        profiloMultiProcessTraceServiceImpl.Caq(traceContext);
                        profiloMultiProcessTraceServiceImpl.Cap(traceContext);
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceStop(TraceContext traceContext) {
                    if ((traceContext.A02 & ExternalProviders.A06.A01) != 0) {
                        this.A01.onTraceStop(traceContext);
                    }
                }

                {
                    ProfiloMultiProcessTraceServiceImpl profiloMultiProcessTraceServiceImpl = new ProfiloMultiProcessTraceServiceImpl();
                    this.A01 = profiloMultiProcessTraceServiceImpl;
                    C065006k c065006k = new C065006k();
                    c065006k.A00 = profiloMultiProcessTraceServiceImpl;
                    this.A00 = c065006k;
                }
            } : new AbstractC064806h(str) { // from class: X.0z8
                public final ProfiloMultiProcessTraceListenerImpl A00;
                public final C0z7 A01;

                @Override // p000X.AbstractC064806h
                public C0z4 A00() {
                    return this.A01;
                }

                @Override // p000X.C0JP, p000X.C0NV
                public void Cat(TraceContext traceContext, int i) {
                    this.A00.Cat(traceContext, i);
                }

                @Override // p000X.C0JP, p000X.C0NV
                public void Cau(TraceContext traceContext) {
                    this.A00.Cau(traceContext);
                }

                @Override // p000X.C0JP, p000X.C0NV
                public void Caw(TraceContext traceContext) {
                    this.A00.Caw(traceContext);
                }

                {
                    ProfiloMultiProcessTraceListenerImpl profiloMultiProcessTraceListenerImpl = new ProfiloMultiProcessTraceListenerImpl();
                    this.A00 = profiloMultiProcessTraceListenerImpl;
                    C0z7 c0z7 = new C0z7();
                    c0z7.A01 = str;
                    c0z7.A00 = profiloMultiProcessTraceListenerImpl;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A01 = c0z7;
                }
            };
            AbstractC064806h.A00 = abstractC064806h;
        }
        C0z4 c0z4A00 = abstractC064806h.A00();
        C03Z.A02(c0z4A00, context, new IntentFilter(c0z4A00.A01()), false);
        c0z4A00.A03(context, str);
        C01l.A00().A07.A00.add(abstractC064806h);
    }
}
