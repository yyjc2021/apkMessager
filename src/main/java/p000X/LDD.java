package p000X;

import com.facebook.graphservice.interfaces.Summary;

/* loaded from: classes9.dex */
public abstract class LDD {
    public static final LDC A00(Summary summary) {
        String str = summary.fbRequestId;
        int i = summary.attempts;
        long j = summary.requestStart;
        long j2 = summary.requestEnd;
        return new LDC(str, i, summary.parsedDataSize, j, summary.networkStart, summary.networkEnd, summary.parseStart, j2, summary.additiveParseTimeMs, summary.cachedResponseAge, summary.serverStartTime, summary.serverFlushTime, summary.rtt, summary.upstreamLatency, true);
    }
}
