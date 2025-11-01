package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes9.dex */
public final class N05 {
    public final /* synthetic */ MaH A00;
    public final /* synthetic */ C22I A01;
    public final /* synthetic */ C4KV A02;
    public final /* synthetic */ QuickPerformanceLogger A03;

    public N05(MaH maH, C22I c22i, C4KV c4kv, QuickPerformanceLogger quickPerformanceLogger) {
        this.A00 = maH;
        this.A03 = quickPerformanceLogger;
        this.A02 = c4kv;
        this.A01 = c22i;
    }

    public void A00(String str, Number number) {
        QuickPerformanceLogger quickPerformanceLogger = this.A03;
        quickPerformanceLogger.markerPoint(1021655097, "graphql_request_fail");
        quickPerformanceLogger.markerAnnotate(1021655097, TraceFieldType.ErrorCode, number.toString());
        if (str != null) {
            quickPerformanceLogger.markerAnnotate(1021655097, "error_message", str);
        }
        StringBuilder sbA0n = AnonymousClass001.A0n("error_code_");
        if (str != null) {
            sbA0n.append(number);
            sbA0n.append('_');
            sbA0n.append(str);
        } else {
            sbA0n.append(number);
        }
        quickPerformanceLogger.markerAnnotate(1021655097, "failure_reason", sbA0n.toString());
        quickPerformanceLogger.markerEnd(1021655097, (short) 3);
        this.A01.A05(false);
    }
}
