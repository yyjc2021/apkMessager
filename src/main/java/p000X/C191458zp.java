package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8zp */
/* loaded from: classes5.dex */
public final class C191458zp extends TaskExecutor {

    /* renamed from: $t */
    public final int f607$t;
    public final Object A00;

    public C191458zp(int i) {
        this.f607$t = i;
        Looper looperMyLooper = Looper.myLooper();
        this.A00 = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
    }

    @Override // com.facebook.rsys.execution.gen.TaskExecutor
    public void execute(final Task task, long j) {
        Handler handler;
        Runnable runnableC21531AQh;
        switch (this.f607$t) {
            case 0:
                C24750yX.A0G(task, 0);
                C8SP c8sp = (C8SP) this.A00;
                C8SP c8sp2 = C8SP.$redex_init_class;
                handler = c8sp.A03;
                runnableC21531AQh = new Runnable() { // from class: X.8Ph
                    public static final String __redex_internal_original_name = "OrcaRsysCallManager$rsysTaskExecutor$1$execute$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        task.run();
                    }
                };
                break;
            case 1:
                C24750yX.A0G(task, 0);
                AQR aqr = new AQR(task);
                ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(((OrcaRsysSdk) this.A00).A06);
                if (j > 0) {
                    scheduledExecutorServiceA0z.schedule(aqr, j, TimeUnit.MILLISECONDS);
                    return;
                } else {
                    scheduledExecutorServiceA0z.execute(aqr);
                    return;
                }
            case 2:
                C24750yX.A0G(task, 0);
                handler = (Handler) this.A00;
                runnableC21531AQh = new RunnableC21531AQh(task);
                break;
            default:
                return;
        }
        handler.postDelayed(runnableC21531AQh, j);
    }

    @Override // com.facebook.rsys.execution.gen.TaskExecutor
    public boolean isCurrent() {
        Looper looperMyLooper;
        Handler handler;
        switch (this.f607$t) {
            case 0:
                looperMyLooper = Looper.myLooper();
                C8SP c8sp = (C8SP) this.A00;
                C8SP c8sp2 = C8SP.$redex_init_class;
                handler = c8sp.A03;
                break;
            case 1:
            default:
                return false;
            case 2:
                looperMyLooper = Looper.myLooper();
                handler = (Handler) this.A00;
                break;
        }
        return C24750yX.areEqual(looperMyLooper, handler.getLooper());
    }

    public C191458zp(Object obj, int i) {
        this.f607$t = i;
        this.A00 = obj;
    }
}
