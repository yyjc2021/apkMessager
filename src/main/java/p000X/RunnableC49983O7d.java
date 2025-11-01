package p000X;

import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* renamed from: X.O7d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49983O7d implements Runnable {
    public static final String __redex_internal_original_name = "DefaultConstrainedListeningExecutorService$Worker";
    public final /* synthetic */ LWR A00;

    public RunnableC49983O7d(LWR lwr) {
        this.A00 = lwr;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x004d: IF  (r3 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:42:0x005b, block:B:33:0x004d */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Object obj;
        try {
            LWR lwr = this.A00;
            try {
                try {
                    synchronized (lwr) {
                        try {
                            BlockingQueue blockingQueue = lwr.A02;
                            Runnable runnable = (Runnable) blockingQueue.poll();
                            if (runnable != null) {
                                if (runnable instanceof LWW) {
                                    lwr.A00.remove(((LWW) runnable).A00);
                                }
                                AbstractC93734aB.A1T(runnable, lwr.A01, SystemClock.uptimeMillis());
                            }
                            if (runnable != null) {
                                runnable.run();
                                synchronized (lwr) {
                                    lwr.A01.remove(runnable);
                                }
                            }
                            lwr.A03.decrementAndGet();
                            if (blockingQueue.isEmpty()) {
                                return;
                            }
                            LWR.A02(lwr);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (obj != null) {
                        synchronized (lwr) {
                            lwr.A01.remove(obj);
                        }
                    }
                    LWR lwr2 = this.A00;
                    lwr2.A03.decrementAndGet();
                    if (!lwr2.A02.isEmpty()) {
                        LWR.A02(lwr2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
