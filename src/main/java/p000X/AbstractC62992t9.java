package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.2t9 */
/* loaded from: classes2.dex */
public abstract class AbstractC62992t9 extends AnonymousClass457 implements ListenableFuture {
    public static final AbstractC68743Cx ATOMIC_HELPER;
    public static final boolean GENERATE_CANCELLATION_CAUSES;
    public static final Object NULL;
    public static final long SPIN_THRESHOLD_NANOS = 1000;
    public static final C28161Cw log;
    public volatile C1D2 listeners;
    public volatile Object value;
    public volatile C1D1 waiters;

    static {
        boolean z;
        AbstractC68743Cx c679037r;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        GENERATE_CANCELLATION_CAUSES = z;
        log = new C28161Cw(AbstractC62992t9.class);
        Throwable e = null;
        try {
            c679037r = new C28181Cz();
            e = null;
        } catch (Error | Exception e2) {
            e = e2;
            try {
                c679037r = new C679137s(AtomicReferenceFieldUpdater.newUpdater(C1D1.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(C1D1.class, C1D1.class, "next"), AtomicReferenceFieldUpdater.newUpdater(AbstractC62992t9.class, C1D1.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractC62992t9.class, C1D2.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractC62992t9.class, Object.class, "value"));
            } catch (Error | Exception e3) {
                e = e3;
                c679037r = new C679037r();
            }
        }
        ATOMIC_HELPER = c679037r;
        if (e != null) {
            C28161Cw c28161Cw = log;
            Logger loggerA00 = c28161Cw.A00();
            Level level = Level.SEVERE;
            loggerA00.log(level, "UnsafeAtomicHelper is broken!", e);
            c28161Cw.A00().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e);
        }
        NULL = AnonymousClass001.A0S();
    }

    private void addDoneString(StringBuilder builder) {
        String strA00;
        try {
            Object uninterruptibly = getUninterruptibly(this);
            builder.append("SUCCESS, result=[");
            appendResultObject(builder, uninterruptibly);
            builder.append("]");
        } catch (CancellationException unused) {
            strA00 = "CANCELLED";
            builder.append(strA00);
        } catch (ExecutionException e) {
            builder.append(AnonymousClass000.A00(99));
            builder.append(e.getCause());
            builder.append("]");
        } catch (Exception e2) {
            AnonymousClass001.A1D(e2, AnonymousClass000.A00(106), builder);
            strA00 = AnonymousClass000.A00(85);
            builder.append(strA00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void addPendingString(StringBuilder builder) {
        String string;
        int length = builder.length();
        builder.append("PENDING");
        Object obj = this.value;
        if (!(obj instanceof C1FI)) {
            try {
                string = pendingToString();
            } catch (Exception | StackOverflowError e) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AnonymousClass001.A1D(e, AnonymousClass000.A00(97), sbA0k);
                string = sbA0k.toString();
            }
            if (!Platform.stringIsNullOrEmpty(string)) {
                if (string != null) {
                    builder.append(", info=[");
                    builder.append(string);
                }
            }
            if (isDone()) {
                return;
            }
            builder.delete(length, builder.length());
            addDoneString(builder);
            return;
        }
        builder.append(", setFuture=[");
        appendUserObject(builder, ((C1FI) obj).A01);
        builder.append("]");
        if (isDone()) {
        }
    }

    private void appendResultObject(StringBuilder builder, Object o) {
        String hexString;
        if (o == null) {
            hexString = StrictModeDI.empty;
        } else if (o == this) {
            hexString = AnonymousClass000.A00(147);
        } else {
            builder.append(AnonymousClass001.A0Y(o));
            builder.append("@");
            hexString = Integer.toHexString(System.identityHashCode(o));
        }
        builder.append(hexString);
    }

    private void appendUserObject(StringBuilder builder, Object o) {
        try {
            if (o == this) {
                builder.append(AnonymousClass000.A00(147));
            } else {
                builder.append(o);
            }
        } catch (Exception | StackOverflowError e) {
            AnonymousClass001.A1D(e, AnonymousClass000.A00(97), builder);
        }
    }

    public static CancellationException cancellationExceptionWithCause(String message, Throwable cause) {
        CancellationException cancellationException = new CancellationException(message);
        cancellationException.initCause(cause);
        return cancellationException;
    }

    private C1D2 clearListeners(C1D2 onto) {
        C1D2 c1d2A00 = ATOMIC_HELPER.A00(this, C1D2.A03);
        while (true) {
            C1D2 c1d2 = c1d2A00;
            if (c1d2A00 == null) {
                return onto;
            }
            c1d2A00 = c1d2A00.A00;
            c1d2.A00 = onto;
            onto = c1d2;
        }
    }

    public static void complete(AbstractC62992t9 param, boolean callInterruptTask) {
        C1D2 c1d2 = null;
        while (true) {
            param.releaseWaiters();
            if (callInterruptTask) {
                param.interruptTask();
                callInterruptTask = false;
            }
            param.afterDone();
            C1D2 c1d2ClearListeners = param.clearListeners(c1d2);
            while (c1d2ClearListeners != null) {
                c1d2 = c1d2ClearListeners.A00;
                Runnable runnable = c1d2ClearListeners.A01;
                runnable.getClass();
                if (runnable instanceof C1FI) {
                    C1FI c1fi = (C1FI) runnable;
                    param = c1fi.A00;
                    if (param.value == c1fi) {
                        if (ATOMIC_HELPER.A06(param, c1fi, getFutureValue(c1fi.A01))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c1d2ClearListeners.A02;
                    executor.getClass();
                    executeListener(runnable, executor);
                }
                c1d2ClearListeners = c1d2;
            }
            return;
        }
    }

    public static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger loggerA00 = log.A00();
            Level level = Level.SEVERE;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AnonymousClass000.A00(36));
            sbA0k.append(runnable);
            loggerA00.log(level, AnonymousClass001.A0Z(executor, " with executor ", sbA0k), (Throwable) e);
        }
    }

    private Object getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof C28561Fg) {
            Throwable th = ((C28561Fg) obj).A00;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C28791Gg) {
            throw new ExecutionException(((C28791Gg) obj).A00);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object getFutureValue(ListenableFuture future) {
        Throwable cause;
        Object uninterruptibly;
        if (future instanceof C4L7) {
            uninterruptibly = ((AbstractC62992t9) future).value;
            if (uninterruptibly instanceof C28561Fg) {
                C28561Fg c28561Fg = (C28561Fg) uninterruptibly;
                if (c28561Fg.A01) {
                    Throwable th = c28561Fg.A00;
                    if (th != null) {
                        uninterruptibly = new C28561Fg(false, th);
                    }
                }
            }
            uninterruptibly.getClass();
            return uninterruptibly;
        }
        if (!(future instanceof AnonymousClass457) || (cause = ((AnonymousClass457) future).tryInternalFastPathGetFailure()) == null) {
            boolean zIsCancelled = future.isCancelled();
            if (!((!GENERATE_CANCELLATION_CAUSES) & zIsCancelled)) {
                try {
                    uninterruptibly = getUninterruptibly(future);
                    if (zIsCancelled) {
                        C28561Fg c28561Fg2 = C28561Fg.A02;
                        return new C28561Fg(false, AnonymousClass002.A05(future, "get() did not throw CancellationException, despite reporting isCancelled() == true: ", AnonymousClass001.A0k()));
                    }
                    if (uninterruptibly == null) {
                        return NULL;
                    }
                    return uninterruptibly;
                } catch (Error | Exception e) {
                    return new C28791Gg(e);
                } catch (CancellationException e2) {
                    if (zIsCancelled) {
                        return new C28561Fg(false, e2);
                    }
                    C28791Gg c28791Gg = C28791Gg.A01;
                    cause = new IllegalArgumentException(AnonymousClass001.A0Z(future, "get() threw CancellationException, despite reporting isCancelled() == false: ", AnonymousClass001.A0k()), e2);
                } catch (ExecutionException e3) {
                    if (zIsCancelled) {
                        C28561Fg c28561Fg3 = C28561Fg.A02;
                        return new C28561Fg(false, new IllegalArgumentException(AnonymousClass001.A0Z(future, "get() did not throw CancellationException, despite reporting isCancelled() == true: ", AnonymousClass001.A0k()), e3));
                    }
                    C28791Gg c28791Gg2 = C28791Gg.A01;
                    cause = e3.getCause();
                }
            }
        }
        return new C28791Gg(cause);
        uninterruptibly = C28561Fg.A02;
        uninterruptibly.getClass();
        return uninterruptibly;
    }

    public static Object getUninterruptibly(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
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
        return obj;
    }

    private void releaseWaiters() {
        for (C1D1 c1d1A01 = ATOMIC_HELPER.A01(this, C1D1.A00); c1d1A01 != null; c1d1A01 = c1d1A01.next) {
            Thread thread = c1d1A01.thread;
            if (thread != null) {
                c1d1A01.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    @NeverInline
    private void removeWaiter(C1D1 node) {
        node.thread = null;
        while (true) {
            C1D1 c1d1 = this.waiters;
            if (c1d1 != C1D1.A00) {
                C1D1 c1d12 = null;
                while (c1d1 != null) {
                    C1D1 c1d13 = c1d1.next;
                    if (c1d1.thread != null) {
                        c1d12 = c1d1;
                    } else if (c1d12 != null) {
                        c1d12.next = c1d13;
                        if (c1d12.thread == null) {
                            break;
                        }
                    } else if (!ATOMIC_HELPER.A05(c1d1, c1d13, this)) {
                        break;
                    }
                    c1d1 = c1d13;
                }
                return;
            }
            return;
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable listener, Executor executor) {
        C1D2 c1d2;
        C1D2 c1d22;
        if (listener == null) {
            Preconditions.checkNotNull(listener, "Runnable was null.");
        } else {
            if (executor != null) {
                if (!isDone() && (c1d2 = this.listeners) != (c1d22 = C1D2.A03)) {
                    C1D2 c1d23 = new C1D2(listener, executor);
                    do {
                        c1d23.A00 = c1d2;
                        if (ATOMIC_HELPER.A04(c1d2, c1d23, this)) {
                            return;
                        } else {
                            c1d2 = this.listeners;
                        }
                    } while (c1d2 != c1d22);
                }
                executeListener(listener, executor);
                return;
            }
            Preconditions.checkNotNull(executor, "Executor was null.");
        }
        throw C0RU.createAndThrow();
    }

    public void afterDone() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x005f, code lost:
    
        return true;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean cancel(boolean mayInterruptIfRunning) {
        C28561Fg c28561Fg;
        Object obj = this.value;
        if (!AnonymousClass001.A1T(obj) && !(obj instanceof C1FI)) {
            return false;
        }
        if (GENERATE_CANCELLATION_CAUSES) {
            C28561Fg c28561Fg2 = C28561Fg.A02;
            c28561Fg = new C28561Fg(mayInterruptIfRunning, new CancellationException(AnonymousClass000.A00(174)));
        } else {
            c28561Fg = mayInterruptIfRunning ? C28561Fg.A03 : C28561Fg.A02;
            c28561Fg.getClass();
        }
        boolean z = false;
        AbstractC62992t9 abstractC62992t9 = this;
        while (true) {
            if (ATOMIC_HELPER.A06(abstractC62992t9, obj, c28561Fg)) {
                complete(abstractC62992t9, mayInterruptIfRunning);
                if (!(obj instanceof C1FI)) {
                    break;
                }
                ListenableFuture listenableFuture = ((C1FI) obj).A01;
                if (!(listenableFuture instanceof C4L7)) {
                    listenableFuture.cancel(mayInterruptIfRunning);
                    break;
                }
                abstractC62992t9 = (AbstractC62992t9) listenableFuture;
                obj = abstractC62992t9.value;
                if (!(obj == null) && !(obj instanceof C1FI)) {
                    break;
                }
                z = true;
            } else {
                obj = abstractC62992t9.value;
                if (!(obj instanceof C1FI)) {
                    return z;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:270:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object get(long timeout, TimeUnit unit) throws InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if (!(AnonymousClass001.A1S(obj) & (!(obj instanceof C1FI)))) {
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos < 1000) {
                while (nanos > 0) {
                    obj = this.value;
                    if (!(AnonymousClass001.A1S(obj) & (!(obj instanceof C1FI)))) {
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
            C1D1 c1d1 = this.waiters;
            C1D1 c1d12 = C1D1.A00;
            if (c1d1 != c1d12) {
                C1D1 c1d13 = new C1D1();
                do {
                    AbstractC68743Cx abstractC68743Cx = ATOMIC_HELPER;
                    abstractC68743Cx.A02(c1d13, c1d1);
                    if (abstractC68743Cx.A05(c1d1, c1d13, this)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (!Thread.interrupted()) {
                                obj = this.value;
                                if ((obj != null) && (!(obj instanceof C1FI))) {
                                    break;
                                }
                                nanos = jNanoTime - System.nanoTime();
                            } else {
                                removeWaiter(c1d13);
                                throw new InterruptedException();
                            }
                        } while (nanos >= 1000);
                        removeWaiter(c1d13);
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
                        c1d1 = this.waiters;
                    }
                } while (c1d1 != c1d12);
            }
            Object obj2 = this.value;
            obj2.getClass();
            return getDoneValue(obj2);
        }
        return getDoneValue(obj);
    }

    public void interruptTask() {
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof C28561Fg;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof C1FI)) & (this.value != null);
    }

    public final void maybePropagateCancellationTo(Future related) {
        if ((related != null) && isCancelled()) {
            related.cancel(wasInterrupted());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String pendingToString() {
        if (this instanceof ScheduledFuture) {
            return AbstractC10760Rg.A0X(AnonymousClass000.A00(260), ((Delayed) this).getDelay(TimeUnit.MILLISECONDS), " ms]");
        }
        return null;
    }

    public boolean set(Object value) {
        if (value == null) {
            value = NULL;
        }
        if (!ATOMIC_HELPER.A06(this, null, value)) {
            return false;
        }
        complete(this, false);
        return true;
    }

    public boolean setException(Throwable throwable) {
        C28791Gg c28791Gg = C28791Gg.A01;
        if (throwable == null) {
            Preconditions.checkNotNull(throwable);
            throw C0RU.createAndThrow();
        }
        if (!ATOMIC_HELPER.A06(this, null, new C28791Gg(throwable))) {
            return false;
        }
        complete(this, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean setFuture(ListenableFuture future) {
        C28791Gg c28791Gg;
        if (future == null) {
            Preconditions.checkNotNull(future);
            throw C0RU.createAndThrow();
        }
        Object obj = this.value;
        if (obj != null) {
            if (obj instanceof C28561Fg) {
                future.cancel(((C28561Fg) obj).A01);
            }
        } else if (future.isDone()) {
            if (ATOMIC_HELPER.A06(this, null, getFutureValue(future))) {
                complete(this, false);
                return true;
            }
        } else {
            C1FI c1fi = new C1FI(this, future);
            AbstractC68743Cx abstractC68743Cx = ATOMIC_HELPER;
            if (abstractC68743Cx.A06(this, null, c1fi)) {
                try {
                    future.addListener(c1fi, C1E5.A01);
                    return true;
                } catch (Throwable th) {
                    try {
                        c28791Gg = new C28791Gg(th);
                    } catch (Error | Exception unused) {
                        c28791Gg = C28791Gg.A01;
                    }
                    abstractC68743Cx.A06(this, c1fi, c28791Gg);
                    return true;
                }
            }
            obj = this.value;
            if (obj instanceof C28561Fg) {
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Class<?> cls = getClass();
        String name = cls.getName();
        if (name.startsWith("com.google.common.util.concurrent.")) {
            sb.append(cls.getSimpleName());
        } else {
            sb.append(name);
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(sb);
        } else {
            addPendingString(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // p000X.AnonymousClass457
    public final Throwable tryInternalFastPathGetFailure() {
        if (!(this instanceof C4L7)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof C28791Gg) {
            return ((C28791Gg) obj).A00;
        }
        return null;
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof C28561Fg) && ((C28561Fg) obj).A01;
    }

    public Object get() {
        boolean z;
        if (!Thread.interrupted()) {
            Object obj = this.value;
            boolean z2 = false;
            if (obj != null) {
                z2 = true;
            }
            if (!(z2 & (!(obj instanceof C1FI)))) {
                C1D1 c1d1 = this.waiters;
                C1D1 c1d12 = C1D1.A00;
                if (c1d1 != c1d12) {
                    C1D1 c1d13 = new C1D1();
                    do {
                        AbstractC68743Cx abstractC68743Cx = ATOMIC_HELPER;
                        abstractC68743Cx.A02(c1d13, c1d1);
                        if (!abstractC68743Cx.A05(c1d1, c1d13, this)) {
                            c1d1 = this.waiters;
                        } else {
                            do {
                                LockSupport.park(this);
                                if (!Thread.interrupted()) {
                                    obj = this.value;
                                    z = false;
                                    if (obj != null) {
                                        z = true;
                                    }
                                } else {
                                    removeWaiter(c1d13);
                                    throw new InterruptedException();
                                }
                            } while (!(z & (!(obj instanceof C1FI))));
                        }
                    } while (c1d1 != c1d12);
                    obj = this.value;
                    obj.getClass();
                } else {
                    obj = this.value;
                    obj.getClass();
                }
            }
            return getDoneValue(obj);
        }
        throw new InterruptedException();
    }
}
