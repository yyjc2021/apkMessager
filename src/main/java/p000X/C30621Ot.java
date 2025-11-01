package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.util.Iterator;

/* renamed from: X.1Ot */
/* loaded from: classes2.dex */
public final class C30621Ot {
    public final C30611Os A00;
    public final Boolean A01;

    public C30621Ot(C30611Os c30611Os, Boolean bool) {
        this.A01 = bool;
        this.A00 = c30611Os;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0012, code lost:
    
        if (r1.equals("consistency") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC94414bQ A00(Summary summary) {
        if (summary != null) {
            String str = summary.source;
            if (str.equals("cache")) {
                if (!summary.isNetworkComplete) {
                    return EnumC94414bQ.A04;
                }
            }
            return EnumC94414bQ.A05;
        }
        return EnumC94414bQ.A06;
    }

    public C85063xM A01(InterfaceC89604Fx interfaceC89604Fx, boolean z) {
        C85063xM c85063xM = new C85063xM();
        c85063xM.additionalHttpHeaders = interfaceC89604Fx.getAdditionalHttpHeaders();
        c85063xM.locale = this.A00.A00.A01();
        c85063xM.networkTimeoutSeconds = interfaceC89604Fx.getNetworkTimeoutSeconds();
        c85063xM.retryPolicy = interfaceC89604Fx.getRetryPolicy();
        c85063xM.analyticTags = (String[]) interfaceC89604Fx.getAnalyticTags().toArray(new String[0]);
        c85063xM.overrideRequestURL = interfaceC89604Fx.getOverrideRequestURL();
        c85063xM.sequencingKey = interfaceC89604Fx.getSequencingKey();
        c85063xM.additionalCacheKeyValue = interfaceC89604Fx.getAdditionalCacheKeyValue();
        c85063xM.isBackground = BackgroundStartupDetector.Companion.A07();
        c85063xM.isOhaiStreamed = interfaceC89604Fx.isOhaiStreamed().booleanValue();
        if (interfaceC89604Fx.isMutation()) {
            c85063xM.terminateAfterFreshResponse = true;
            c85063xM.cacheTtlSeconds = 0;
            c85063xM.freshCacheTtlSeconds = 0;
            if (interfaceC89604Fx instanceof InterfaceC76663fk) {
                Iterator it = ((InterfaceC76663fk) interfaceC89604Fx).getQueriesToClearFromCache().iterator();
                while (it.hasNext()) {
                    c85063xM.queriesToClearFromCache.add(it.next());
                }
            }
            return c85063xM;
        }
        c85063xM.terminateAfterFreshResponse = !z || interfaceC89604Fx.getTerminateAfterFreshResponse();
        c85063xM.parseOnClientExecutor = interfaceC89604Fx.getParseOnClientExecutor();
        c85063xM.markHttpRequestReplaySafe = interfaceC89604Fx.getMarkHttpRequestAsReplaySafe();
        c85063xM.onlyCacheInitialNetworkResponse = interfaceC89604Fx.getOnlyCacheInitialNetworkResponse();
        c85063xM.enableOfflineCaching = interfaceC89604Fx.getEnableOfflineCaching();
        c85063xM.requestPurpose = interfaceC89604Fx.getRequestPurpose();
        c85063xM.adaptiveFetchClientParams = interfaceC89604Fx.getAdaptiveFetchClientParams();
        c85063xM.clientTraceId = interfaceC89604Fx.getClientTraceId();
        c85063xM.friendlyNameOverride = interfaceC89604Fx.getFriendlyName();
        long maxToleratedCacheAgeMs = interfaceC89604Fx.getMaxToleratedCacheAgeMs() / 1000;
        c85063xM.cacheTtlSeconds = maxToleratedCacheAgeMs > 2147483647L ? Integer.MAX_VALUE : (int) maxToleratedCacheAgeMs;
        long freshCacheAgeMs = interfaceC89604Fx.getFreshCacheAgeMs() / 1000;
        c85063xM.freshCacheTtlSeconds = freshCacheAgeMs > 2147483647L ? Integer.MAX_VALUE : (int) freshCacheAgeMs;
        if (!this.A01.booleanValue() || interfaceC89604Fx.getDidSetEnsureCacheWrite()) {
            c85063xM.ensureCacheWrite = interfaceC89604Fx.getEnsureCacheWrite();
        }
        c85063xM.shouldBatchStream = interfaceC89604Fx.getIsStreamBatchingEnabled();
        return c85063xM;
    }
}
