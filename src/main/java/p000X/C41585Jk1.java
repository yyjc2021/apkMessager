package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jk1 */
/* loaded from: classes8.dex */
public final class C41585Jk1 {
    public static C41585Jk1 A01;
    public Handler A00;

    public C41585Jk1() {
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("IgSchedulerExecutor.ScheduledTasksLooper", 9);
        handlerThreadA08.start();
        Looper looper = handlerThreadA08.getLooper();
        Preconditions.checkNotNull(looper);
        this.A00 = new Handler(looper, new C54131Qpu());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static synchronized C41585Jk1 A00() {
        C41585Jk1 c41585Jk1;
        c41585Jk1 = A01;
        if (c41585Jk1 == null) {
            HandlerThread handlerThreadA08 = AbstractC93744aC.A08("IgSchedulerExecutor.ScheduledTasksLooper", 9);
            handlerThreadA08.start();
            Looper looper = handlerThreadA08.getLooper();
            Preconditions.checkNotNull(looper);
            Handler handler = new Handler(looper, new C54131Qpu());
            c41585Jk1 = new C41585Jk1();
            c41585Jk1.A00 = handler;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01 = c41585Jk1;
        }
        return c41585Jk1;
    }
}
