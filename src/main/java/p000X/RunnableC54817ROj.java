package p000X;

import android.os.Process;
import com.facebook.systrace.Systrace;

/* renamed from: X.ROj */
/* loaded from: classes10.dex */
public final class RunnableC54817ROj implements Runnable {
    public static final String __redex_internal_original_name = "IgExecutorV2$Companion$createNetworkPoolThreadFactory$1$newThread$newRunnable$1";
    public final /* synthetic */ Runnable A00;

    public RunnableC54817ROj(Runnable runnable) {
        this.A00 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalArgumentException {
        int i = QO9.A05.get();
        if (i == Integer.MIN_VALUE || i == 9) {
            this.A00.run();
            return;
        }
        Runnable runnable = this.A00;
        int threadPriority = Process.getThreadPriority(Process.myTid());
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A01(AbstractC10760Rg.A0C(threadPriority, i, "ScopedPriorityChange from priority=", " to priority="));
        }
        AbstractC13400bm.A00(i, 583695798);
        try {
            runnable.run();
            AbstractC13400bm.A00(threadPriority, 1995509550);
            if (Systrace.A0F(1L)) {
                AbstractC19600oL.A00();
            }
        } catch (Throwable th) {
            AbstractC13400bm.A00(threadPriority, -1315531047);
            AbstractC36438HSt.A12();
            throw th;
        }
    }
}
