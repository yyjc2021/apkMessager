package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80003nb {
    public final QuickPerformanceLogger A00;
    public final AtomicInteger A01;

    public C80003nb(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.A00 = quickPerformanceLogger;
        this.A01 = new AtomicInteger(0);
    }

    public final void A00(int i) {
        this.A00.markerEnd(16267571, i, (short) 2);
    }
}
