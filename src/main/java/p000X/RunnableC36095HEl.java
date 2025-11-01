package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;

/* renamed from: X.HEl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36095HEl implements Runnable {
    public static final String __redex_internal_original_name = "MessagesSyncPushHandler$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C34656Gd9 A03;

    public RunnableC36095HEl(FbUserSession fbUserSession, C34656Gd9 c34656Gd9, long j, long j2) {
        this.A03 = c34656Gd9;
        this.A00 = j;
        this.A01 = j2;
        this.A02 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C34656Gd9 c34656Gd9 = this.A03;
        GAY gay = (GAY) c34656Gd9.A08.get();
        long j = this.A00;
        long j2 = this.A01;
        MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) C273418w.A0D(gay.A02), AbstractC56223RyW.A00(134));
        C273418w.A0C(gay.A03).markerEnd(5505144, AbstractC93744aC.A03(Long.valueOf(j), Long.valueOf(j2)), (short) 325);
        MessagingStateChangePerformanceLogger.A06((MessagingStateChangePerformanceLogger) C273418w.A0D(((C96694fu) C273418w.A0D(gay.A01)).A00), "ensure_sync_processed_delta_count", (j2 - j) + 1);
        synchronized (c34656Gd9.A0A.get()) {
        }
        synchronized (c34656Gd9.A09.get()) {
        }
        c34656Gd9.A0K.decrementAndGet();
        c34656Gd9.A0J.poll();
    }
}
