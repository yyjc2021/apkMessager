package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.TEh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58416TEh {
    public QuickPerformanceLogger A00;
    public AtomicInteger A01;

    public static final int A00(C58416TEh c58416TEh, CL3 cl3, int i) {
        int andIncrement = c58416TEh.A01.getAndIncrement();
        QuickPerformanceLogger quickPerformanceLogger = c58416TEh.A00;
        quickPerformanceLogger.markerStartWithCancelPolicy(i, false, andIncrement, -1L, TimeUnit.NANOSECONDS);
        quickPerformanceLogger.markerAnnotate(i, andIncrement, "clientType", cl3.value.intValue());
        return andIncrement;
    }

    public final void A01(Integer num, Integer num2, Long l, int i) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerAnnotate(178991798, i, "errorCode", num != null ? num.intValue() : -1);
        quickPerformanceLogger.markerAnnotate(178991798, i, "attemptsRemaining", num2 != null ? num2.intValue() : -1);
        quickPerformanceLogger.markerAnnotate(178991798, i, "backOffInSeconds", AbstractC93754aD.A09(l));
        boolean zContains = AbstractC16250gj.A1H(EnumC56750SUk.A0C.value, EnumC56750SUk.A09.value, EnumC56750SUk.A07.value).contains(Integer.valueOf(num != null ? num.intValue() : -1));
        QuickPerformanceLogger quickPerformanceLogger2 = this.A00;
        if (zContains) {
            quickPerformanceLogger2.markerEnd(178991798, i, (short) 2);
        } else {
            quickPerformanceLogger2.markerEnd(178991798, i, (short) 3);
        }
    }
}
