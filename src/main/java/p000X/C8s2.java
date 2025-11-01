package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.8s2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8s2 implements Executor {

    /* renamed from: $t */
    public final int f507$t;
    public final Object A00;

    @NeverInline
    public C8s2(Object obj, int i) {
        this.f507$t = i;
        this.A00 = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable command) {
        Handler handler;
        Runnable runnable;
        switch (this.f507$t) {
            case 0:
                ((Choreographer) this.A00).postFrameCallback(new ChoreographerFrameCallbackC56304Rzw(command, 0));
                return;
            case 1:
                ((C102044pc) this.A00).A00.post(command);
                return;
            case 2:
                if (command != null) {
                    Looper mainLooper = Looper.getMainLooper();
                    if (!AbstractC165637oT.A1W(mainLooper)) {
                        handler = new Handler(mainLooper);
                        runnable = new Runnable() { // from class: X.89s
                            public static final String __redex_internal_original_name = "OpFetchThreadSummaryBuilder$callback$executor$1$execute$lambda$1$$inlined$onMainThread$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                command.run();
                            }
                        };
                        break;
                    }
                    command.run();
                    return;
                }
                return;
            default:
                if (command != null) {
                    Looper mainLooper2 = Looper.getMainLooper();
                    if (!C24750yX.areEqual(mainLooper2.getThread(), Thread.currentThread())) {
                        handler = new Handler(mainLooper2);
                        runnable = new Runnable() { // from class: X.5Yy
                            public static final String __redex_internal_original_name = "OpFetchUsersByKeysBuilder$callback$executor$1$execute$lambda$1$$inlined$onMainThread$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                command.run();
                            }
                        };
                        break;
                    }
                    command.run();
                    return;
                }
                return;
        }
        handler.post(runnable);
    }
}
