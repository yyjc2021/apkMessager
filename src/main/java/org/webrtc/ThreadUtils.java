package org.webrtc;

import android.os.Handler;
import android.os.SystemClock;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC36437HSs;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.C53424QGr;
import p000X.C53425QGs;
import p000X.InterfaceC55593RlE;
import p000X.RVB;
import p000X.RYD;

/* loaded from: classes10.dex */
public class ThreadUtils {
    public static void awaitUninterruptibly(CountDownLatch countDownLatch) throws InterruptedException {
        boolean z = false;
        while (true) {
            try {
                countDownLatch.await();
                break;
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            AnonymousClass001.A16();
        }
    }

    public static void checkIsOnMainThread() {
        if (Thread.currentThread() != AbstractC36437HSs.A15()) {
            throw AnonymousClass001.A0P("Not on main thread!");
        }
    }

    public static StackTraceElement[] concatStackTraces(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        int length = stackTraceElementArr.length;
        int length2 = stackTraceElementArr2.length;
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[length + length2];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr3, 0, length);
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, length, length2);
        return stackTraceElementArr3;
    }

    public static void executeUninterruptibly(InterfaceC55593RlE interfaceC55593RlE) {
        while (true) {
            try {
                throw AnonymousClass001.A0R("run");
            } catch (InterruptedException unused) {
            }
        }
    }

    public static Object invokeAtFrontUninterruptibly(Handler handler, Callable callable) throws InterruptedException {
        if (AbstractC50863Ofy.A0x(handler) == Thread.currentThread()) {
            try {
                return callable.call();
            } catch (Exception e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        C53425QGs c53425QGs = new C53425QGs();
        C53424QGr c53424QGr = new C53424QGr();
        CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        handler.post(new RVB(callable, countDownLatchA17, c53424QGr, c53425QGs));
        awaitUninterruptibly(countDownLatchA17);
        Exception exc = c53424QGr.A00;
        if (exc == null) {
            return c53425QGs.A00;
        }
        RuntimeException runtimeExceptionA0U = AnonymousClass001.A0U(exc);
        runtimeExceptionA0U.setStackTrace(concatStackTraces(c53424QGr.A00.getStackTrace(), runtimeExceptionA0U.getStackTrace()));
        throw runtimeExceptionA0U;
    }

    public static void joinUninterruptibly(Thread thread) throws InterruptedException {
        boolean z = false;
        while (true) {
            try {
                thread.join();
                break;
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            AnonymousClass001.A16();
        }
    }

    public static boolean awaitUninterruptibly(CountDownLatch countDownLatch, long j) throws InterruptedException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zAwait = false;
        long jA0I = j;
        boolean z = false;
        while (true) {
            try {
                zAwait = countDownLatch.await(jA0I, TimeUnit.MILLISECONDS);
                if (z) {
                }
            } catch (InterruptedException unused) {
                jA0I = j - AbstractC50863Ofy.A0I(jElapsedRealtime);
                z = true;
                if (jA0I <= 0) {
                    break;
                }
            }
        }
        AnonymousClass001.A16();
        return zAwait;
    }

    public static void invokeAtFrontUninterruptibly(Handler handler, Runnable runnable) throws InterruptedException {
        invokeAtFrontUninterruptibly(handler, new RYD(runnable, 29));
    }

    public static boolean joinUninterruptibly(Thread thread, long j) throws InterruptedException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        long jA0I = j;
        while (jA0I > 0) {
            try {
                thread.join(jA0I);
                break;
            } catch (InterruptedException unused) {
                jA0I = j - AbstractC50863Ofy.A0I(jElapsedRealtime);
                z = true;
            }
        }
        if (z) {
            AnonymousClass001.A16();
        }
        return !thread.isAlive();
    }
}
