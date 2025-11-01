package p000X;

import android.os.Process;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC14490dg {
    public static Long A00;
    public static final AtomicInteger A02 = new AtomicInteger();
    public static final C17340kF A01 = new C17340kF(200);

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(QuickPerformanceLogger quickPerformanceLogger, String str, String str2, int i, int i2, int i3) throws SecurityException, IllegalArgumentException {
        long j = i;
        EventBuilder eventBuilderMarkEventBuilder = null;
        if (quickPerformanceLogger != null) {
            Long lValueOf = A00;
            if (lValueOf == null) {
                if ("main".equals(str2)) {
                    lValueOf = Long.valueOf(j);
                    A00 = lValueOf;
                    if (j == lValueOf.longValue()) {
                    }
                }
                eventBuilderMarkEventBuilder = quickPerformanceLogger.markEventBuilder(157825841, A02.getAndIncrement(), "none");
                if (eventBuilderMarkEventBuilder != null) {
                }
            } else if ((j == lValueOf.longValue() && !"main".equals(str2)) || (i2 != -16 && i2 != -14)) {
                eventBuilderMarkEventBuilder = quickPerformanceLogger.markEventBuilder(157825841, A02.getAndIncrement(), "none");
                if (eventBuilderMarkEventBuilder != null) {
                    eventBuilderMarkEventBuilder.annotate("function", str);
                    eventBuilderMarkEventBuilder.annotate("thread_name", str2);
                    eventBuilderMarkEventBuilder.annotate("call_site_id", i3);
                }
            }
        }
        Process.setThreadPriority(i, i2);
        if (eventBuilderMarkEventBuilder != null) {
            eventBuilderMarkEventBuilder.annotate("priority", i2);
            if (eventBuilderMarkEventBuilder.isSampled()) {
                eventBuilderMarkEventBuilder.report();
            }
        }
    }
}
