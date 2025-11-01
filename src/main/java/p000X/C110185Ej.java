package p000X;

import android.os.MessageQueue;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Ej */
/* loaded from: classes4.dex */
public final class C110185Ej {
    public final C273418w A04 = C273518x.A00(65750);
    public final C273418w A05 = C273518x.A00(16494);
    public final C273418w A06 = C273518x.A00(98443);
    public final C273418w A03 = C273518x.A00(16424);
    public long A00 = -1;
    public long A01 = -1;
    public final Set A07 = new HashSet();
    public final MessageQueue.IdleHandler A02 = new MessageQueue.IdleHandler() { // from class: X.2v3
        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            C110185Ej c110185Ej = this.A00;
            c110185Ej.A07.clear();
            c110185Ej.A00 = -1L;
            c110185Ej.A01 = -1L;
            return false;
        }
    };

    public static final void A00(C110185Ej c110185Ej) {
        Set set = c110185Ej.A07;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            A01(c110185Ej, (int) (jLongValue >> 32), (int) jLongValue);
        }
        set.clear();
    }

    public static final boolean A01(C110185Ej c110185Ej, int i, int i2) {
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c110185Ej.A05.A00.get();
        long j = c110185Ej.A00;
        if (j == -1) {
            j = c110185Ej.A01;
            if (j == -1) {
                return false;
            }
        }
        quickPerformanceLogger.markerPoint(i, i2, "TTRC_TTST", j, TimeUnit.MILLISECONDS);
        return true;
    }
}
