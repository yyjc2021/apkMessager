package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.os.Handler;
import android.os.SystemClock;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC36437HSs;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class ThreadUtils {

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils$1 */
    public class C03651 implements BlockingOperation {
        public final /* synthetic */ Thread val$thread;

        public C03651(Thread thread) {
            thread = thread;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.BlockingOperation
        public void run() throws InterruptedException {
            thread.join();
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils$1CaughtException */
    public class C1CaughtException {

        /* renamed from: e */
        public Exception f3835e;
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils$1Result */
    public class C1Result {
        public Object value;
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils$2 */
    public class C03662 implements BlockingOperation {
        public final /* synthetic */ CountDownLatch val$latch;

        public C03662(CountDownLatch countDownLatch) {
            countDownLatch = countDownLatch;
        }

        @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.BlockingOperation
        public void run() throws InterruptedException {
            countDownLatch.await();
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils$3 */
    public class RunnableC03673 implements Runnable {
        public final /* synthetic */ CountDownLatch val$barrier;
        public final /* synthetic */ Callable val$callable;
        public final /* synthetic */ C1CaughtException val$caughtException;

        public RunnableC03673(Callable callable, C1CaughtException c1CaughtException, CountDownLatch countDownLatch) {
            callable = callable;
            c1CaughtException = c1CaughtException;
            countDownLatch = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c1Result.value = callable.call();
            } catch (Exception e) {
                c1CaughtException.f3835e = e;
            }
            countDownLatch.countDown();
        }
    }

    public interface BlockingOperation {
        void run();
    }

    public class ThreadChecker {
        public Thread thread = Thread.currentThread();

        public void checkIsOnValidThread() {
            Thread threadCurrentThread = this.thread;
            if (threadCurrentThread == null) {
                threadCurrentThread = Thread.currentThread();
                this.thread = threadCurrentThread;
            }
            if (Thread.currentThread() != threadCurrentThread) {
                throw AnonymousClass001.A0P("Wrong thread");
            }
        }

        public void detachThread() {
            this.thread = null;
        }
    }

    public static void awaitUninterruptibly(CountDownLatch countDownLatch) {
        executeUninterruptibly(new BlockingOperation() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.2
            public final /* synthetic */ CountDownLatch val$latch;

            public C03662(CountDownLatch countDownLatch2) {
                countDownLatch = countDownLatch2;
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.BlockingOperation
            public void run() throws InterruptedException {
                countDownLatch.await();
            }
        });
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

    public static void executeUninterruptibly(BlockingOperation blockingOperation) {
        boolean z = false;
        while (true) {
            try {
                blockingOperation.run();
                break;
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            AnonymousClass001.A16();
        }
    }

    public static Object invokeAtFrontUninterruptibly(Handler handler, Callable callable) {
        if (AbstractC50863Ofy.A0x(handler) == Thread.currentThread()) {
            try {
                return callable.call();
            } catch (Exception e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        C1Result c1Result = new C1Result();
        C1CaughtException c1CaughtException = new C1CaughtException();
        CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        handler.post(new Runnable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.3
            public final /* synthetic */ CountDownLatch val$barrier;
            public final /* synthetic */ Callable val$callable;
            public final /* synthetic */ C1CaughtException val$caughtException;

            public RunnableC03673(Callable callable2, C1CaughtException c1CaughtException2, CountDownLatch countDownLatchA172) {
                callable = callable2;
                c1CaughtException = c1CaughtException2;
                countDownLatch = countDownLatchA172;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    c1Result.value = callable.call();
                } catch (Exception e2) {
                    c1CaughtException.f3835e = e2;
                }
                countDownLatch.countDown();
            }
        });
        awaitUninterruptibly(countDownLatchA172);
        Exception exc = c1CaughtException2.f3835e;
        if (exc == null) {
            return c1Result.value;
        }
        RuntimeException runtimeExceptionA0U = AnonymousClass001.A0U(exc);
        runtimeExceptionA0U.setStackTrace(concatStackTraces(c1CaughtException2.f3835e.getStackTrace(), runtimeExceptionA0U.getStackTrace()));
        throw runtimeExceptionA0U;
    }

    public static void joinUninterruptibly(Thread thread) {
        executeUninterruptibly(new BlockingOperation() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.1
            public final /* synthetic */ Thread val$thread;

            public C03651(Thread thread2) {
                thread = thread2;
            }

            @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.BlockingOperation
            public void run() throws InterruptedException {
                thread.join();
            }
        });
    }

    /* renamed from: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils$4 */
    public class CallableC03684 implements Callable {
        public final /* synthetic */ Runnable val$runner;

        public CallableC03684(Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            runnable.run();
            return null;
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            runnable.run();
            return null;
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

    public static void invokeAtFrontUninterruptibly(Handler handler, Runnable runnable) {
        invokeAtFrontUninterruptibly(handler, new Callable() { // from class: com.facebook.wearable.common.comms.rtc.hera.video.core.ThreadUtils.4
            public final /* synthetic */ Runnable val$runner;

            public CallableC03684(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                runnable.run();
                return null;
            }

            @Override // java.util.concurrent.Callable
            public Void call() {
                runnable.run();
                return null;
            }
        });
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
