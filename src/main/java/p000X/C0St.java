package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.util.concurrent.ListenableFuture;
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
import redex.C$StoreFenceHelper;

/* renamed from: X.0St */
/* loaded from: classes.dex */
public abstract class C0St implements ListenableFuture {
    public static final AbstractC11050Sp A00;
    public static final Object A02;
    public volatile C0I7 listeners;
    public volatile Object value;
    public volatile C0I6 waiters;
    public static final boolean A01 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger A03 = Logger.getLogger(C0St.class.getName());

    public static Object A01(Future future) {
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

    private void A02(C0I6 c0i6) {
        c0i6.thread = null;
        while (true) {
            C0I6 c0i62 = this.waiters;
            if (c0i62 != C0I6.A00) {
                C0I6 c0i63 = null;
                while (c0i62 != null) {
                    C0I6 c0i64 = c0i62.next;
                    if (c0i62.thread != null) {
                        c0i63 = c0i62;
                    } else if (c0i63 != null) {
                        c0i63.next = c0i64;
                        if (c0i63.thread == null) {
                            break;
                        }
                    } else if (!A00.A03(c0i62, c0i64, this)) {
                        break;
                    }
                    c0i62 = c0i64;
                }
                return;
            }
            return;
        }
    }

    public static void A03(C0St c0St) {
        C0I6 c0i6;
        AbstractC11050Sp abstractC11050Sp;
        C0I7 c0i7;
        C0I7 c0i72 = null;
        do {
            c0i6 = c0St.waiters;
            abstractC11050Sp = A00;
        } while (!abstractC11050Sp.A03(c0i6, C0I6.A00, c0St));
        while (c0i6 != null) {
            Thread thread = c0i6.thread;
            if (thread != null) {
                c0i6.thread = null;
                LockSupport.unpark(thread);
            }
            c0i6 = c0i6.next;
        }
        do {
            c0i7 = c0St.listeners;
        } while (!abstractC11050Sp.A02(c0i7, C0I7.A03, c0St));
        while (true) {
            C0I7 c0i73 = c0i7;
            if (c0i7 == null) {
                break;
            }
            c0i7 = c0i7.A00;
            c0i73.A00 = c0i72;
            c0i72 = c0i73;
        }
        while (true) {
            C0I7 c0i74 = c0i72;
            if (c0i72 == null) {
                return;
            }
            c0i72 = c0i72.A00;
            A04(c0i74.A01, c0i74.A02);
        }
    }

    static {
        AbstractC11050Sp c11070Ss;
        try {
            final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(C0I6.class, Thread.class, "thread");
            final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater2 = AtomicReferenceFieldUpdater.newUpdater(C0I6.class, C0I6.class, "next");
            final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater3 = AtomicReferenceFieldUpdater.newUpdater(C0St.class, C0I6.class, "waiters");
            final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater4 = AtomicReferenceFieldUpdater.newUpdater(C0St.class, C0I7.class, "listeners");
            final AtomicReferenceFieldUpdater atomicReferenceFieldUpdaterNewUpdater5 = AtomicReferenceFieldUpdater.newUpdater(C0St.class, Object.class, "value");
            c11070Ss = new AbstractC11050Sp(atomicReferenceFieldUpdaterNewUpdater, atomicReferenceFieldUpdaterNewUpdater2, atomicReferenceFieldUpdaterNewUpdater3, atomicReferenceFieldUpdaterNewUpdater4, atomicReferenceFieldUpdaterNewUpdater5) { // from class: X.0I8
                public final AtomicReferenceFieldUpdater A00;
                public final AtomicReferenceFieldUpdater A01;
                public final AtomicReferenceFieldUpdater A02;
                public final AtomicReferenceFieldUpdater A03;
                public final AtomicReferenceFieldUpdater A04;

                @Override // p000X.AbstractC11050Sp
                public boolean A04(C0St c0St, Object obj) {
                    return AnonymousClass068.A00(c0St, null, obj, this.A01);
                }

                @Override // p000X.AbstractC11050Sp
                public void A00(C0I6 c0i6, C0I6 c0i62) {
                    this.A02.lazySet(c0i6, c0i62);
                }

                @Override // p000X.AbstractC11050Sp
                public void A01(C0I6 c0i6, Thread thread) {
                    this.A03.lazySet(c0i6, thread);
                }

                @Override // p000X.AbstractC11050Sp
                public boolean A02(C0I7 c0i7, C0I7 c0i72, C0St c0St) {
                    return AnonymousClass068.A00(c0St, c0i7, c0i72, this.A00);
                }

                @Override // p000X.AbstractC11050Sp
                public boolean A03(C0I6 c0i6, C0I6 c0i62, C0St c0St) {
                    return AnonymousClass068.A00(c0St, c0i6, c0i62, this.A04);
                }

                {
                    this.A03 = atomicReferenceFieldUpdaterNewUpdater;
                    this.A02 = atomicReferenceFieldUpdaterNewUpdater2;
                    this.A04 = atomicReferenceFieldUpdaterNewUpdater3;
                    this.A00 = atomicReferenceFieldUpdaterNewUpdater4;
                    this.A01 = atomicReferenceFieldUpdaterNewUpdater5;
                }
            };
            th = null;
        } catch (Throwable th) {
            th = th;
            c11070Ss = new C11070Ss();
        }
        A00 = c11070Ss;
        if (th != null) {
            A03.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        A02 = AnonymousClass001.A0S();
    }

    public static Object A00(Object obj) throws ExecutionException {
        if (obj instanceof C09110Ja) {
            Throwable th = ((C09110Ja) obj).A00;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C0OC) {
            throw new ExecutionException(((C0OC) obj).A00);
        }
        if (obj == A02) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String A05() {
        if (this instanceof ScheduledFuture) {
            return AbstractC10760Rg.A0X("remaining delay=[", ((Delayed) this).getDelay(TimeUnit.MILLISECONDS), " ms]");
        }
        return null;
    }

    public boolean A06(Object obj) {
        if (obj == null) {
            obj = A02;
        }
        if (!A00.A04(this, obj)) {
            return false;
        }
        A03(this);
        return true;
    }

    public boolean A07(Throwable th) {
        C0OC c0oc = new C0OC();
        c0oc.A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!A00.A04(this, c0oc)) {
            return false;
        }
        A03(this);
        return true;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        if (runnable == null) {
            throw new NullPointerException();
        }
        if (executor == null) {
            throw new NullPointerException();
        }
        C0I7 c0i7 = this.listeners;
        C0I7 c0i72 = C0I7.A03;
        if (c0i7 != c0i72) {
            C0I7 c0i73 = new C0I7(runnable, executor);
            do {
                c0i73.A00 = c0i7;
                if (A00.A02(c0i7, c0i73, this)) {
                    return;
                } else {
                    c0i7 = this.listeners;
                }
            } while (c0i7 != c0i72);
        }
        A04(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C09110Ja c09110Ja;
        if (this.value != null) {
            return false;
        }
        if (A01) {
            C09110Ja c09110Ja2 = C09110Ja.A01;
            c09110Ja = new C09110Ja(new CancellationException("Future.cancel() was called."));
        } else {
            c09110Ja = z ? C09110Ja.A02 : C09110Ja.A01;
        }
        if (!A00.A04(this, c09110Ja)) {
            return false;
        }
        A03(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00ea  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if (obj == null) {
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C0I6 c0i6 = this.waiters;
                C0I6 c0i62 = C0I6.A00;
                if (c0i6 != c0i62) {
                    C0I6 c0i63 = new C0I6();
                    do {
                        AbstractC11050Sp abstractC11050Sp = A00;
                        abstractC11050Sp.A00(c0i63, c0i6);
                        if (abstractC11050Sp.A03(c0i6, c0i63, this)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    obj = this.value;
                                    if (obj != null) {
                                        break;
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    A02(c0i63);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            A02(c0i63);
                            while (nanos > 0) {
                            }
                            String string = toString();
                            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
                            String strA0u = AbstractC10760Rg.A0u("Waited ", " ", lowerCase, j);
                            if (nanos + 1000 < 0) {
                            }
                            if (isDone()) {
                            }
                        } else {
                            c0i6 = this.waiters;
                        }
                    } while (c0i6 != c0i62);
                }
                return A00(this.value);
            }
            while (nanos > 0) {
                obj = this.value;
                if (obj == null) {
                    if (Thread.interrupted()) {
                        throw new InterruptedException();
                    }
                    nanos = jNanoTime - System.nanoTime();
                }
            }
            String string2 = toString();
            String lowerCase2 = timeUnit.toString().toLowerCase(Locale.ROOT);
            String strA0u2 = AbstractC10760Rg.A0u("Waited ", " ", lowerCase2, j);
            if (nanos + 1000 < 0) {
                String strA0Z = AbstractC10760Rg.A0Z(strA0u2, " (plus ");
                long j2 = -nanos;
                long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(jConvert);
                if (jConvert != 0) {
                    boolean z = nanos2 > 1000;
                    if (jConvert > 0) {
                        String strA0u3 = AbstractC10760Rg.A0u(strA0Z, " ", lowerCase2, jConvert);
                        if (z) {
                            strA0u3 = AbstractC10760Rg.A0Z(strA0u3, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        }
                        strA0Z = AbstractC10760Rg.A0Z(strA0u3, " ");
                    }
                    if (z) {
                        strA0Z = AbstractC10760Rg.A0X(strA0Z, nanos2, " nanoseconds ");
                    }
                    strA0u2 = AbstractC10760Rg.A0Z(strA0Z, "delay)");
                }
            }
            if (isDone()) {
                throw new TimeoutException(AbstractC10760Rg.A0k(strA0u2, " for ", string2));
            }
            throw new TimeoutException(AbstractC10760Rg.A0Z(strA0u2, " but future completed as timeout expired"));
        }
        return A00(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.value instanceof C09110Ja;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return AnonymousClass001.A1S(this.value) & true;
    }

    public static void A04(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = A03;
            Level level = Level.SEVERE;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("RuntimeException while executing runnable ");
            sbA0k.append(runnable);
            logger.log(level, AnonymousClass001.A0Z(executor, " with executor ", sbA0k), (Throwable) e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        String string;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append("[status=");
        if (!isCancelled()) {
            if (!isDone()) {
                try {
                    string = A05();
                } catch (RuntimeException e) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(e, "Exception thrown from implementation: ", sbA0k2);
                    string = sbA0k2.toString();
                }
                if (string != null && !string.isEmpty()) {
                    AnonymousClass001.A1F("PENDING, info=[", string, "]", sbA0k);
                } else if (isDone()) {
                    try {
                        Object objA01 = A01(this);
                        sbA0k.append("SUCCESS, result=[");
                        sbA0k.append(objA01 == this ? "this future" : String.valueOf(objA01));
                        sbA0k.append("]");
                    } catch (CancellationException unused) {
                        str = "CANCELLED";
                    } catch (RuntimeException e2) {
                        AnonymousClass001.A1D(e2, "UNKNOWN, cause=[", sbA0k);
                        str = " thrown from get()]";
                    } catch (ExecutionException e3) {
                        sbA0k.append("FAILURE, cause=[");
                        sbA0k.append(e3.getCause());
                        sbA0k.append("]");
                    }
                } else {
                    str = "PENDING";
                }
            }
            return AnonymousClass001.A0e("]", sbA0k);
        }
        str = "CANCELLED";
        sbA0k.append(str);
        return AnonymousClass001.A0e("]", sbA0k);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        if (!Thread.interrupted()) {
            Object obj = this.value;
            if (obj == null) {
                C0I6 c0i6 = this.waiters;
                C0I6 c0i62 = C0I6.A00;
                if (c0i6 != c0i62) {
                    C0I6 c0i63 = new C0I6();
                    do {
                        AbstractC11050Sp abstractC11050Sp = A00;
                        abstractC11050Sp.A00(c0i63, c0i6);
                        if (!abstractC11050Sp.A03(c0i6, c0i63, this)) {
                            c0i6 = this.waiters;
                        } else {
                            do {
                                LockSupport.park(this);
                                if (!Thread.interrupted()) {
                                    obj = this.value;
                                } else {
                                    A02(c0i63);
                                    throw new InterruptedException();
                                }
                            } while (obj == null);
                        }
                    } while (c0i6 != c0i62);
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
