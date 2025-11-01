package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.5Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC114255Xz implements Runnable {
    public static final String __redex_internal_original_name = "MessagingStateChangePerformanceLogger$onEnterBackground$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessagingStateChangePerformanceLogger A01;

    public RunnableC114255Xz(FbUserSession fbUserSession, MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger) {
        this.A01 = messagingStateChangePerformanceLogger;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (((C1GO) C273418w.A0D(messagingStateChangePerformanceLogger.A0C)).A0I()) {
            MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerStart(5512674);
            MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerAnnotate(5512674, TraceFieldType.SessionType, "Warm Start");
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA01 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger);
            String strA00 = C18M.A00(1258);
            long j = messagingStateChangePerformanceLogger.A03;
            lightweightQuickPerformanceLoggerA01.markerAnnotate(5512674, strA00, j);
            MessagingStateChangePerformanceLogger.A03(messagingStateChangePerformanceLogger, 5512674);
            messagingStateChangePerformanceLogger.A0S = MessagingStateChangePerformanceLogger.A02(fbUserSession, messagingStateChangePerformanceLogger, 5512674, j, (short) 2);
        }
    }
}
