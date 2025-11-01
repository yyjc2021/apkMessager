package com.facebook.common.fury.reliability.sapienz;

import android.content.Context;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.fury.context.EventQueueReqContextLifecycle$TimeProvider;
import com.facebook.fury.context.ReqContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC12590aM;
import p000X.AbstractC272018e;
import p000X.AbstractC53795QbR;
import p000X.AnonymousClass001;
import p000X.C0w0;
import p000X.C17000jT;
import p000X.C1BN;
import p000X.C23670vf;
import p000X.C23680vh;
import p000X.C3CT;
import p000X.C54386R3l;
import p000X.InterfaceC875845v;
import p000X.RunnableC54725RKi;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class SapienzStacktraceFlowCollector implements InterfaceC875845v {
    public static C3CT A05;
    public static final int A06;
    public static final Map A07;
    public static final boolean A08;
    public static final boolean A09;
    public static final int A0A;
    public final Context A02;
    public final C23680vh A03;
    public final String A04;
    public ExecutorService A00 = Executors.newSingleThreadExecutor();
    public ExecutorService A01 = Executors.newSingleThreadExecutor();
    public final AtomicBoolean isStackTraceReportCreationStarted = new AtomicBoolean(false);

    static {
        boolean zEquals = AbstractC12590aM.A02("fb.fury_experimental").equals("true");
        A08 = zEquals;
        A09 = AbstractC12590aM.A02("fb.fury_rft").equals("true");
        int i = ProcessErrorMonitorANRDetector.START_DELAY_MS;
        int i2 = 60;
        if (zEquals) {
            if (!AbstractC12590aM.A02("fb.fury_max_req_context_size").equals("")) {
                try {
                    i = Integer.parseInt(AbstractC12590aM.A02("fb.fury_max_req_context_size"));
                } catch (NumberFormatException unused) {
                }
            }
            if (!AbstractC12590aM.A02("fb.fury_stacktraces_timeout").equals("")) {
                i2 = Integer.parseInt(AbstractC12590aM.A02("fb.fury_stacktraces_timeout"));
            }
        }
        A0A = i;
        A06 = i2;
        A07 = new ConcurrentHashMap();
    }

    public SapienzStacktraceFlowCollector(Context context) {
        this.A02 = context;
        C3CT c3ct = new C3CT();
        c3ct.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = c3ct;
        EventQueueReqContextLifecycle$TimeProvider eventQueueReqContextLifecycle$TimeProvider = new EventQueueReqContextLifecycle$TimeProvider() { // from class: X.4WO
            @Override // com.facebook.fury.context.EventQueueReqContextLifecycle$TimeProvider
            public long currentTime() {
                return System.currentTimeMillis();
            }
        };
        C0w0 c0w0 = C0w0.FINE;
        C23680vh c23680vh = new C23680vh();
        c23680vh.A01 = new ConcurrentLinkedQueue();
        c23680vh.A00 = eventQueueReqContextLifecycle$TimeProvider;
        c23680vh.A02 = c0w0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c23680vh;
        this.A04 = AbstractC12590aM.A02("fb.fury_stacktraces_filename");
        C17000jT.A03(new C54386R3l(context, this), 100);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0020  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        ?? EmptyList;
        C23680vh c23680vh = this.A03;
        int i = A0A;
        if (i >= 0) {
            ConcurrentLinkedQueue concurrentLinkedQueue = c23680vh.A01;
            if (i < concurrentLinkedQueue.size()) {
                EmptyList = AnonymousClass001.A0t();
                while (concurrentLinkedQueue.size() > i) {
                    EmptyList.add(concurrentLinkedQueue.poll());
                }
            } else {
                EmptyList = Collections.emptyList();
            }
        }
        for (C23670vf c23670vf : EmptyList) {
            if (c23670vf.A01 == 4) {
                A07.remove(c23670vf.A04);
            }
        }
    }

    private void A01(boolean z) {
        List listEmptyList;
        C23680vh c23680vh = this.A03;
        int i = 500;
        AtomicBoolean atomicBoolean = C23680vh.A03;
        if (atomicBoolean.compareAndSet(false, true)) {
            ConcurrentLinkedQueue concurrentLinkedQueue = c23680vh.A01;
            if (concurrentLinkedQueue.size() >= 500) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                do {
                    arrayListA0t.add(concurrentLinkedQueue.poll());
                    i--;
                } while (i > 0);
                atomicBoolean.set(false);
                listEmptyList = arrayListA0t;
            } else {
                atomicBoolean.set(false);
                listEmptyList = Collections.emptyList();
            }
        } else {
            listEmptyList = Collections.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        Context context = this.A02;
        Map map = A07;
        RunnableC54725RKi runnableC54725RKi = new RunnableC54725RKi();
        runnableC54725RKi.A01 = listEmptyList;
        runnableC54725RKi.A00 = context;
        runnableC54725RKi.A02 = map;
        runnableC54725RKi.A03 = z;
        this.A00.execute(runnableC54725RKi);
    }

    @Override // p000X.C0Jt
    public C0w0 BKm() {
        return C0w0.FINE;
    }

    @Override // p000X.InterfaceC875845v
    public boolean BWZ() {
        return false;
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public void onActivate(ReqContext reqContext) {
        ArrayList arrayListA00 = AbstractC53795QbR.A00(Thread.currentThread().getStackTrace());
        A07.put(reqContext, arrayListA00.toArray(new StackTraceElement[arrayListA00.size()]));
        if (A08) {
            C1BN.A0G(AbstractC272018e.A07(this.A02, 65552));
            A01(A09);
        } else {
            A00();
        }
        this.A03.onActivate(reqContext);
    }

    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
    public void onDeactivate(ReqContext reqContext) {
        if (A08) {
            C1BN.A0G(AbstractC272018e.A07(this.A02, 65552));
            A01(A09);
        } else {
            A00();
        }
        this.A03.onDeactivate(reqContext);
    }

    @Override // com.facebook.fury.context.ReqContextExtensions
    public void onReqContextFailure(ReqContext reqContext, Throwable th) {
        this.A03.onReqContextFailure(reqContext, th);
    }
}
