package com.facebook.profilo.provider.constants;

import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.provider.constants.ExternalProvider;
import p000X.C0RU;

/* loaded from: classes.dex */
public abstract class ExternalProviders {
    public static final ExternalProvider A02 = new ExternalProvider() { // from class: X.0zI
        /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001a A[PHI: r2
          0x001a: PHI (r2v3 boolean) = (r2v0 boolean), (r2v4 boolean) binds: [B:7:0x0018, B:5:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.facebook.profilo.provider.constants.ExternalProvider, p000X.AbstractC24870yj
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void enable() {
            boolean z;
            int iA00;
            int iA03 = C0DX.A03(202136242);
            TraceContext traceContext = this.mEnablingContext;
            if (traceContext != null) {
                z = true;
                if (!traceContext.A08.A02("provider.lifecycle.log_thread_stats", false)) {
                    z = false;
                    iA00 = traceContext != null ? traceContext.A08.A00("provider.lifecycle.thread_stats_enabled_categories", 0) : 0;
                }
            }
            this.A04 = z;
            this.A03 = iA00;
            ExternalProvider.MultiBufferLoggerLike multiBufferLoggerLike = this.A00;
            if (multiBufferLoggerLike != null) {
                boolean z2 = this.A04;
                int i = this.A03;
                multiBufferLoggerLike.A02 = z2;
                multiBufferLoggerLike.A00 = i;
            }
            C0DX.A09(1284186942, iA03);
        }
    };
    public static final ExternalProvider A07 = new ExternalProvider("other");
    public static final ExternalProvider A08 = new ExternalProvider("user_counters");
    public static final ExternalProvider A00 = new ExternalProvider("class_load");
    public static final ExternalProvider A01 = new ExternalProvider("fbsystrace");
    public static final ExternalProvider A06 = new ExternalProvider("multiprocess");
    public static final ExternalProvider A03 = new ExternalProvider("liger");
    public static final ExternalProvider A04 = new ExternalProvider("liger_http2");
    public static final ExternalProvider A05 = new ExternalProvider("liger_http2");

    public ExternalProviders() {
        throw C0RU.createAndThrow();
    }
}
