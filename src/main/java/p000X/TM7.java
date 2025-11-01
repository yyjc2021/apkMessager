package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TM7 {
    public static TM7 A01;
    public static final Object A02 = AnonymousClass001.A0S();
    public Handler A00;

    public static TM7 A00() {
        TM7 tm7;
        synchronized (A02) {
            tm7 = A01;
            if (tm7 == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                AbstractC11190Tg.A00(handlerThread);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                tm7 = new TM7();
                S2y s2y = new S2y(looper);
                s2y.A00 = Looper.getMainLooper();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tm7.A00 = s2y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A01 = tm7;
            }
        }
        return tm7;
    }

    public AnonymousClass416 A01(Callable callable) {
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        RunnableC49968O6f runnableC49968O6f = new RunnableC49968O6f();
        runnableC49968O6f.A01 = callable;
        runnableC49968O6f.A00 = anonymousClass415;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SYZ.A01.execute(runnableC49968O6f);
        return anonymousClass415.A00;
    }
}
