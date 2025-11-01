package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.54I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54I extends C79O {
    public static C54I A00;

    public C54I() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static C54I A00() {
        C54I c54i = A00;
        if (c54i != null) {
            return c54i;
        }
        C54I c54i2 = new C54I();
        A00 = c54i2;
        return c54i2;
    }

    @Override // p000X.C79O, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (Thread.currentThread() == this.A00.getLooper().getThread()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
