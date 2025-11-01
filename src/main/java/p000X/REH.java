package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class REH implements ListenableFuture {
    public static final AbstractC52838PuH A00;
    public static final Object A01;
    public static final boolean A02 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger A03 = AbstractC50863Ofy.A1A(REH.class);
    public volatile QJK listeners;
    public volatile Object value;
    public volatile QWU waiters;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C51564OvW c51564OvW;
        try {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(QWU.class, Thread.class, "thread");
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater2 = AtomicReferenceFieldUpdater.newUpdater(QWU.class, QWU.class, "next");
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater3 = AtomicReferenceFieldUpdater.newUpdater(REH.class, QWU.class, "waiters");
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater4 = AtomicReferenceFieldUpdater.newUpdater(REH.class, QJK.class, "listeners");
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater5 = AtomicReferenceFieldUpdater.newUpdater(REH.class, Object.class, "value");
            C51563OvV c51563OvV = new C51563OvV();
            c51563OvV.A03 = atomicReferenceFieldUpdaterNewUpdater;
            c51563OvV.A02 = atomicReferenceFieldUpdaterNewUpdater2;
            c51563OvV.A04 = atomicReferenceFieldUpdaterNewUpdater3;
            c51563OvV.A00 = atomicReferenceFieldUpdaterNewUpdater4;
            c51563OvV.A01 = atomicReferenceFieldUpdaterNewUpdater5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            th = null;
            c51564OvW = c51563OvV;
        } catch (Throwable th) {
            th = th;
            c51564OvW = new C51564OvW();
        }
        A00 = c51564OvW;
        if (th != null) {
            A03.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        A01 = AnonymousClass001.A0S();
    }

    public static Object A00(Object obj) throws ExecutionException {
        if (obj instanceof C53430QGz) {
            Throwable th = ((C53430QGz) obj).A00;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C53428QGx) {
            throw new ExecutionException(((C53428QGx) obj).A00);
        }
        if (obj == A01) {
            return null;
        }
        return obj;
    }

    private void A01(QWU node) {
        node.thread = null;
        while (true) {
            QWU qwu = this.waiters;
            if (qwu != QWU.A00) {
                QWU qwu2 = null;
                while (qwu != null) {
                    QWU qwu3 = qwu.next;
                    if (qwu.thread != null) {
                        qwu2 = qwu;
                    } else if (qwu2 != null) {
                        qwu2.next = qwu3;
                        if (qwu2.thread == null) {
                            break;
                        }
                    } else if (!A00.A01(qwu, qwu3, this)) {
                        break;
                    }
                    qwu = qwu3;
                }
                return;
            }
            return;
        }
    }

    public static void A02(REH future) {
        QWU qwu;
        AbstractC52838PuH abstractC52838PuH;
        QJK qjk;
        QJK qjk2 = null;
        do {
            qwu = future.waiters;
            abstractC52838PuH = A00;
        } while (!abstractC52838PuH.A01(qwu, QWU.A00, future));
        while (qwu != null) {
            Thread thread = qwu.thread;
            if (thread != null) {
                qwu.thread = null;
                LockSupport.unpark(thread);
            }
            qwu = qwu.next;
        }
        do {
            qjk = future.listeners;
        } while (!abstractC52838PuH.A00(qjk, QJK.A03, future));
        while (true) {
            QJK qjk3 = qjk;
            if (qjk == null) {
                break;
            }
            qjk = qjk.A00;
            qjk3.A00 = qjk2;
            qjk2 = qjk3;
        }
        while (true) {
            QJK qjk4 = qjk2;
            if (qjk2 == null) {
                return;
            }
            qjk2 = qjk2.A00;
            A03(qjk4.A01, qjk4.A02);
        }
    }

    public static void A03(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = A03;
            Level level = Level.SEVERE;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AnonymousClass000.A00(36));
            sbA0k.append(runnable);
            logger.log(level, AnonymousClass001.A0Z(executor, AnonymousClass000.A00(270), sbA0k), (Throwable) e);
        }
    }

    public void A04(Throwable throwable) {
        C53428QGx c53428QGx = new C53428QGx();
        c53428QGx.A00 = throwable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (A00.A02(this, c53428QGx)) {
            A02(this);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable listener, Executor executor) {
        if (listener == null) {
            throw new NullPointerException();
        }
        if (executor == null) {
            throw new NullPointerException();
        }
        QJK qjk = this.listeners;
        QJK qjk2 = QJK.A03;
        if (qjk != qjk2) {
            QJK qjk3 = new QJK();
            qjk3.A01 = listener;
            qjk3.A02 = executor;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            do {
                qjk3.A00 = qjk;
                if (A00.A00(qjk, qjk3, this)) {
                    return;
                } else {
                    qjk = this.listeners;
                }
            } while (qjk != qjk2);
        }
        A03(listener, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean mayInterruptIfRunning) {
        C53430QGz c53430QGz;
        if (this.value != null) {
            return false;
        }
        if (A02) {
            C53430QGz c53430QGz2 = C53430QGz.A01;
            CancellationException cancellationException = new CancellationException(AnonymousClass000.A00(174));
            c53430QGz = new C53430QGz();
            c53430QGz.A00 = cancellationException;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c53430QGz = mayInterruptIfRunning ? C53430QGz.A02 : C53430QGz.A01;
        }
        if (!A00.A02(this, c53430QGz)) {
            return false;
        }
        A02(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0106  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long timeout, TimeUnit unit) throws InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if (obj == null) {
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos < 1000) {
                while (nanos > 0) {
                    obj = this.value;
                    if (obj == null) {
                        if (Thread.interrupted()) {
                            throw new InterruptedException();
                        }
                        nanos = jNanoTime - System.nanoTime();
                    }
                }
                String string = toString();
                String lowerCase = unit.toString().toLowerCase(Locale.ROOT);
                String strA0u = AbstractC10760Rg.A0u(AnonymousClass000.A00(190), " ", lowerCase, timeout);
                if (nanos + 1000 < 0) {
                    String strA0Z = AbstractC10760Rg.A0Z(strA0u, AnonymousClass000.A00(151));
                    long j = -nanos;
                    long jConvert = unit.convert(j, TimeUnit.NANOSECONDS);
                    long nanos2 = j - unit.toNanos(jConvert);
                    if (jConvert != 0) {
                        boolean z = nanos2 > 1000;
                        if (jConvert > 0) {
                            String strA0u2 = AbstractC10760Rg.A0u(strA0Z, " ", lowerCase, jConvert);
                            if (z) {
                                strA0u2 = AbstractC10760Rg.A0Z(strA0u2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            }
                            strA0Z = AbstractC10760Rg.A0Z(strA0u2, " ");
                        }
                        if (z) {
                            strA0Z = AbstractC10760Rg.A0X(strA0Z, nanos2, AnonymousClass000.A00(155));
                        }
                        strA0u = AbstractC10760Rg.A0Z(strA0Z, "delay)");
                    }
                }
                if (isDone()) {
                    throw new TimeoutException(AbstractC10760Rg.A0k(strA0u, " for ", string));
                }
                throw new TimeoutException(AbstractC10760Rg.A0Z(strA0u, AnonymousClass000.A00(153)));
            }
            QWU qwu = this.waiters;
            QWU qwu2 = QWU.A00;
            if (qwu != qwu2) {
                QWU qwu3 = new QWU();
                do {
                    AbstractC52838PuH abstractC52838PuH = A00;
                    if (abstractC52838PuH instanceof C51564OvW) {
                        qwu3.next = qwu;
                    } else {
                        ((C51563OvV) abstractC52838PuH).A02.lazySet(qwu3, qwu);
                    }
                    if (abstractC52838PuH.A01(qwu, qwu3, this)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                                if (obj != null) {
                                    break;
                                }
                                nanos = jNanoTime - System.nanoTime();
                            } else {
                                A01(qwu3);
                                throw new InterruptedException();
                            }
                        } while (nanos >= 1000);
                        A01(qwu3);
                        while (nanos > 0) {
                        }
                        String string2 = toString();
                        String lowerCase2 = unit.toString().toLowerCase(Locale.ROOT);
                        String strA0u3 = AbstractC10760Rg.A0u(AnonymousClass000.A00(190), " ", lowerCase2, timeout);
                        if (nanos + 1000 < 0) {
                        }
                        if (isDone()) {
                        }
                    } else {
                        qwu = this.waiters;
                    }
                } while (qwu != qwu2);
            }
            return A00(this.value);
        }
        return A00(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof C53430QGz;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return AnonymousClass001.A1S(this.value) & true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String string;
        String strA00;
        Object obj;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append("[status=");
        if (!isCancelled()) {
            if (!isDone()) {
                try {
                    string = this instanceof ScheduledFuture ? AbstractC10760Rg.A0X(AnonymousClass000.A00(260), ((Delayed) this).getDelay(TimeUnit.MILLISECONDS), " ms]") : null;
                } catch (RuntimeException e) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(e, AnonymousClass000.A00(97), sbA0k2);
                    string = sbA0k2.toString();
                }
                if (string != null && !string.isEmpty()) {
                    AnonymousClass001.A1F("PENDING, info=[", string, "]", sbA0k);
                } else if (isDone()) {
                    boolean z = false;
                    while (true) {
                        try {
                            try {
                                obj = get();
                                break;
                            } catch (CancellationException unused) {
                                strA00 = "CANCELLED";
                            } catch (RuntimeException e2) {
                                AnonymousClass001.A1D(e2, AnonymousClass000.A00(106), sbA0k);
                                strA00 = AnonymousClass000.A00(85);
                            } catch (ExecutionException e3) {
                                sbA0k.append(AnonymousClass000.A00(99));
                                sbA0k.append(e3.getCause());
                                sbA0k.append("]");
                            }
                        } catch (InterruptedException unused2) {
                            z = true;
                        } catch (Throwable th) {
                            if (z) {
                                AnonymousClass001.A16();
                            }
                            throw th;
                        }
                    }
                    if (z) {
                        AnonymousClass001.A16();
                    }
                    sbA0k.append(AnonymousClass000.A00(282));
                    sbA0k.append(obj == this ? AnonymousClass000.A00(147) : String.valueOf(obj));
                    sbA0k.append("]");
                } else {
                    strA00 = "PENDING";
                }
            }
            return AnonymousClass001.A0e("]", sbA0k);
        }
        strA00 = "CANCELLED";
        sbA0k.append(strA00);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        if (!Thread.interrupted()) {
            Object obj = this.value;
            if (obj == null) {
                QWU qwu = this.waiters;
                QWU qwu2 = QWU.A00;
                if (qwu != qwu2) {
                    QWU qwu3 = new QWU();
                    do {
                        AbstractC52838PuH abstractC52838PuH = A00;
                        if (abstractC52838PuH instanceof C51564OvW) {
                            qwu3.next = qwu;
                        } else {
                            ((C51563OvV) abstractC52838PuH).A02.lazySet(qwu3, qwu);
                        }
                        if (!abstractC52838PuH.A01(qwu, qwu3, this)) {
                            qwu = this.waiters;
                        } else {
                            do {
                                LockSupport.park(this);
                                if (!Thread.interrupted()) {
                                    obj = this.value;
                                } else {
                                    A01(qwu3);
                                    throw new InterruptedException();
                                }
                            } while (obj == null);
                        }
                    } while (qwu != qwu2);
                    obj = this.value;
                } else {
                    obj = this.value;
                }
            }
            return A00(obj);
        }
        throw new InterruptedException();
    }
}
