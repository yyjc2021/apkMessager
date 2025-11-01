package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: X.2uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ExecutorC63692uV implements Executor {

    /* renamed from: $t */
    public final int f240$t;
    public final Object A00;

    public ExecutorC63692uV(Object obj, int i) {
        this.f240$t = i;
        this.A00 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        C0K4 c0k4;
        Handler handler;
        switch (this.f240$t) {
            case 0:
                if (runnable != null) {
                    Looper mainLooper = Looper.getMainLooper();
                    if (C24750yX.areEqual(mainLooper.getThread(), Thread.currentThread())) {
                        runnable.run();
                        return;
                    } else {
                        new Handler(mainLooper).post(new Runnable() { // from class: X.3WP
                            public static final String __redex_internal_original_name = "OpFetchThreadUsersBuilder$callback$executor$1$execute$lambda$1$$inlined$onMainThread$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                runnable.run();
                            }
                        });
                        return;
                    }
                }
                return;
            case 1:
                C24750yX.A0G(runnable, 0);
                c0k4 = ((C1CN) this.A00).A02;
                break;
            case 2:
                C24750yX.A0G(runnable, 0);
                c0k4 = ((C1CN) this.A00).A04;
                break;
            default:
                handler = (Handler) this.A00;
                C24750yX.A0F(runnable);
                handler.post(runnable);
        }
        handler = (Handler) c0k4.getValue();
        handler.post(runnable);
    }
}
