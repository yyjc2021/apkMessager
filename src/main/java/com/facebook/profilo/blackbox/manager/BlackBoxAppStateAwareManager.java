package com.facebook.profilo.blackbox.manager;

import com.facebook.profilo.ipc.TraceContext;
import p000X.AbstractC055901z;
import p000X.C00Q;
import p000X.C01Z;
import p000X.C01l;
import p000X.C055401p;
import p000X.C0JP;
import p000X.C0M4;
import p000X.C1GO;
import p000X.C271818c;
import p000X.C272118f;

/* loaded from: classes2.dex */
public final class BlackBoxAppStateAwareManager extends C0JP {
    public final C0M4 A00 = new C271818c(16494);
    public volatile TraceContext A01;
    public volatile boolean A02;

    public BlackBoxAppStateAwareManager() {
        if (C01l.A06()) {
            this.A02 = ((C1GO) C272118f.A01(65725)).A0I();
            C055401p c055401p = C055401p.A0C;
            if (c055401p != null) {
                TraceContext traceContextA09 = c055401p.A09(C00Q.A00, 0L);
                this.A01 = traceContextA09;
                if (traceContextA09 != null && this.A02 && traceContextA09.A08.A02("trace_config.should_pause_in_background", false)) {
                    C01Z.A01().A05("BlackBoxAppStateAwareManager", "Abort as app is in background");
                    AbstractC055901z.A05();
                }
            }
        }
    }

    @Override // p000X.C0JP, p000X.C01a
    public void Bx6() {
        C01Z.A01().A05("BlackBoxAppStateAwareManager", "Start after config update");
        AbstractC055901z.A08();
    }

    @Override // p000X.C0JP, p000X.C01a
    public void onTraceAbort(TraceContext traceContext) {
        if ((traceContext.A03 & 2) != 0) {
            this.A01 = null;
        }
    }

    @Override // p000X.C0JP, p000X.C01a
    public void onTraceStart(TraceContext traceContext) {
        if ((traceContext.A03 & 2) != 0) {
            this.A01 = traceContext;
            traceContext.A09.setForegroundState(!this.A02);
            if (traceContext.A08.A02("trace_config.should_pause_in_background", false) && this.A02) {
                AbstractC055901z.A05();
            }
        }
    }

    @Override // p000X.C0JP, p000X.C01a
    public void onTraceStop(TraceContext traceContext) {
        if ((traceContext.A03 & 2) != 0) {
            this.A01 = null;
        }
    }
}
