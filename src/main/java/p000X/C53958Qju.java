package p000X;

import android.os.Handler;

/* renamed from: X.Qju */
/* loaded from: classes10.dex */
public final class C53958Qju {
    public static final Handler A00 = AnonymousClass001.A09();

    public static void A00(Runnable runnable) {
        if (AbstractC36437HSs.A15() == Thread.currentThread()) {
            runnable.run();
        } else {
            A00.post(runnable);
        }
    }

    public static void A01(String str) {
        Thread threadA15 = AbstractC36437HSs.A15();
        Thread threadCurrentThread = Thread.currentThread();
        if (threadA15 == threadCurrentThread) {
            throw new IllegalThreadStateException(AbstractC10760Rg.A0k(str, " Current thread: ", threadCurrentThread.getName()));
        }
    }
}
