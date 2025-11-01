package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.TigonError;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.229 */
/* loaded from: classes2.dex */
public final class AnonymousClass229 {
    public final int A00;
    public final int A01;
    public final C4JT A02;
    public final C273418w A03;
    public final C273418w A04;
    public final LightweightQuickPerformanceLogger A05;
    public final Executor A06;

    public AnonymousClass229(C4JT c4jt, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Executor executor, int i, int i2) {
        C24750yX.A0G(executor, 1);
        this.A06 = executor;
        this.A02 = c4jt;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = lightweightQuickPerformanceLogger;
        this.A04 = C273518x.A00(114698);
        this.A03 = C273518x.A00(67219);
    }

    public static final void A00(AnonymousClass229 anonymousClass229, Summary summary, int i) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger4;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger5;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger6;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger7;
        if (summary != null) {
            int i2 = summary.attempts;
            if (i2 != 0 && (lightweightQuickPerformanceLogger7 = anonymousClass229.A05) != null) {
                lightweightQuickPerformanceLogger7.markerAnnotate(i, "ATTEMPTS", i2);
            }
            long j = summary.requestStart;
            if (j != 0 && (lightweightQuickPerformanceLogger6 = anonymousClass229.A05) != null) {
                lightweightQuickPerformanceLogger6.markerPoint(i, "REQUEST_START", j, TimeUnit.MILLISECONDS);
            }
            long j2 = summary.requestEnd;
            if (j2 != 0 && (lightweightQuickPerformanceLogger5 = anonymousClass229.A05) != null) {
                lightweightQuickPerformanceLogger5.markerPoint(i, "REQUEST_END", j2, TimeUnit.MILLISECONDS);
            }
            long j3 = summary.networkStart;
            if (j3 != 0 && (lightweightQuickPerformanceLogger4 = anonymousClass229.A05) != null) {
                lightweightQuickPerformanceLogger4.markerPoint(i, "NETWORK_START", j3, TimeUnit.MILLISECONDS);
            }
            long j4 = summary.networkEnd;
            if (j4 != 0 && (lightweightQuickPerformanceLogger3 = anonymousClass229.A05) != null) {
                lightweightQuickPerformanceLogger3.markerPoint(i, "NETWORK_END", j4, TimeUnit.MILLISECONDS);
            }
            long j5 = summary.parseStart;
            if (j5 != 0 && (lightweightQuickPerformanceLogger2 = anonymousClass229.A05) != null) {
                lightweightQuickPerformanceLogger2.markerPoint(i, "PARSE_START", j5, TimeUnit.MILLISECONDS);
            }
            List list = summary.retryTimes;
            C24750yX.A0B(list);
            if (list.isEmpty() || (lightweightQuickPerformanceLogger = anonymousClass229.A05) == null) {
                return;
            }
            List list2 = summary.retryTimes;
            C24750yX.A0B(list2);
            lightweightQuickPerformanceLogger.markerAnnotate(i, "RETRY_TIMESTAMPS", AbstractC12100Xa.A19(list2));
        }
    }

    public static final void A01(AnonymousClass229 anonymousClass229, TigonError tigonError) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = anonymousClass229.A05;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(1021646192, "gql_error_type", tigonError.category.toString());
            lightweightQuickPerformanceLogger.markerAnnotate(1021646192, "gql_error_domain", tigonError.errorDomain);
            lightweightQuickPerformanceLogger.markerAnnotate(1021646192, "gql_domain_error_code", tigonError.domainErrorCode);
            lightweightQuickPerformanceLogger.markerAnnotate(1021646192, AbstractC44809L6o.A00(431), tigonError.analyticsDetail);
        }
    }
}
