package p000X;

import android.os.Looper;
import android.os.SystemClock;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.1C8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1C8 extends C4CC implements C1AQ, InterfaceScheduledFutureC90124Ik {
    public static final String __redex_internal_original_name = "CombinedTimedTask";
    public long A00;
    public C78033js A01;
    public boolean A02;
    public String A03;
    public final long A04;
    public final C4B4 A05;
    public final C275519z A06;
    public final Integer A07;
    public final EnumC275319x A08;
    public final C1N7 A09;
    public final Integer A0A;
    public final Object A0B;
    public volatile long A0C;
    public volatile ReqContext A0D;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1C8(EnumC275319x enumC275319x, C4B4 c4b4, C275519z c275519z, Integer num, Object obj, Runnable runnable, Callable callable, long j, long j2, long j3) {
        int iIntValue;
        Integer num2;
        Callable callable2 = callable;
        if (runnable != null) {
            if (callable == 0) {
                callable2 = Executors.callable(runnable, obj);
                super(callable2);
                this.A03 = null;
                if (j >= 0 && (num != C0RG.A00 || j2 == 0)) {
                    iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        if (j != 0) {
                            if (runnable == null) {
                                if (callable != 0) {
                                    Preconditions.checkArgument(obj == null);
                                    num2 = C0RG.A0j;
                                }
                                throw new IllegalStateException();
                            }
                            if (callable == 0 && obj == null) {
                                num2 = C0RG.A0Y;
                            }
                            this.A0A = num2;
                            this.A08 = enumC275319x;
                            this.A06 = c275519z;
                            this.A0C = j3;
                            this.A0B = callable != 0 ? callable : runnable;
                            this.A00 = System.nanoTime() + j;
                            this.A04 = j2;
                            this.A07 = num;
                            this.A05 = c4b4;
                            C1N7 c1n7 = new C1N7();
                            C1N8.A00(c1n7, this);
                            this.A09 = c1n7;
                            ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("combined_thread_pool"));
                            reqContextA04.close();
                            this.A0D = reqContextA04;
                            return;
                        }
                        if (runnable == null) {
                            if (callable != 0) {
                                if (obj == null) {
                                    num2 = C0RG.A01;
                                    this.A0A = num2;
                                    this.A08 = enumC275319x;
                                    this.A06 = c275519z;
                                    this.A0C = j3;
                                    this.A0B = callable != 0 ? callable : runnable;
                                    this.A00 = System.nanoTime() + j;
                                    this.A04 = j2;
                                    this.A07 = num;
                                    this.A05 = c4b4;
                                    C1N7 c1n72 = new C1N7();
                                    C1N8.A00(c1n72, this);
                                    this.A09 = c1n72;
                                    ReqContext reqContextA042 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("combined_thread_pool"));
                                    reqContextA042.close();
                                    this.A0D = reqContextA042;
                                    return;
                                }
                            }
                            throw new IllegalStateException();
                        }
                        if (obj != null) {
                            Preconditions.checkArgument(callable == 0);
                            num2 = C0RG.A0C;
                        } else if (callable == 0) {
                            num2 = C0RG.A0N;
                        }
                        this.A0A = num2;
                        this.A08 = enumC275319x;
                        this.A06 = c275519z;
                        this.A0C = j3;
                        this.A0B = callable != 0 ? callable : runnable;
                        this.A00 = System.nanoTime() + j;
                        this.A04 = j2;
                        this.A07 = num;
                        this.A05 = c4b4;
                        C1N7 c1n722 = new C1N7();
                        C1N8.A00(c1n722, this);
                        this.A09 = c1n722;
                        ReqContext reqContextA0422 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("combined_thread_pool"));
                        reqContextA0422.close();
                        this.A0D = reqContextA0422;
                        return;
                    }
                    if (iIntValue != 1) {
                        if (callable == 0 && obj == null) {
                            num2 = C0RG.A15;
                            this.A0A = num2;
                            this.A08 = enumC275319x;
                            this.A06 = c275519z;
                            this.A0C = j3;
                            this.A0B = callable != 0 ? callable : runnable;
                            this.A00 = System.nanoTime() + j;
                            this.A04 = j2;
                            this.A07 = num;
                            this.A05 = c4b4;
                            C1N7 c1n7222 = new C1N7();
                            C1N8.A00(c1n7222, this);
                            this.A09 = c1n7222;
                            ReqContext reqContextA04222 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("combined_thread_pool"));
                            reqContextA04222.close();
                            this.A0D = reqContextA04222;
                            return;
                        }
                    } else if (callable == 0 && obj == null) {
                        num2 = C0RG.A0u;
                        this.A0A = num2;
                        this.A08 = enumC275319x;
                        this.A06 = c275519z;
                        this.A0C = j3;
                        this.A0B = callable != 0 ? callable : runnable;
                        this.A00 = System.nanoTime() + j;
                        this.A04 = j2;
                        this.A07 = num;
                        this.A05 = c4b4;
                        C1N7 c1n72222 = new C1N7();
                        C1N8.A00(c1n72222, this);
                        this.A09 = c1n72222;
                        ReqContext reqContextA042222 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("combined_thread_pool"));
                        reqContextA042222.close();
                        this.A0D = reqContextA042222;
                        return;
                    }
                }
            }
        } else if (callable != 0 && obj == null) {
            super(callable2);
            this.A03 = null;
            if (j >= 0) {
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                }
            }
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }

    public void A00() {
        super.cancel(false);
    }

    @Override // p000X.C1AQ
    public synchronized C78033js AGu() {
        return this.A01;
    }

    @Override // p000X.C1AQ
    public C275519z ASg() {
        return this.A06;
    }

    @Override // p000X.C1AQ
    public synchronized long BBs() {
        return this.A00;
    }

    @Override // p000X.InterfaceC881748x
    public EnumC275319x Ciw() {
        return this.A08;
    }

    @Override // p000X.C1AQ
    public Object CtF() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC881748x
    public synchronized String CtG() {
        String strA01;
        strA01 = this.A03;
        if (strA01 == null) {
            Object obj = this.A0B;
            if (obj == null) {
                Preconditions.checkNotNull(obj);
                throw C0RU.createAndThrow();
            }
            strA01 = C08390Fa.A01(obj);
            this.A03 = strA01;
        }
        return strA01;
    }

    @Override // p000X.InterfaceC881748x
    public Integer CtH() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC881748x
    public long Cve() {
        return this.A0C;
    }

    @Override // p000X.C1AQ
    public synchronized void CxT(C78033js c78033js) {
        this.A01 = c78033js;
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        boolean zCancel = super.cancel(z);
        if (zCancel) {
            contextCleanup();
            if (getDelay(TimeUnit.NANOSECONDS) > 0) {
                final BlockingQueueC274319i blockingQueueC274319i = ((C275019s) this.A05).A01;
                Executor executor = blockingQueueC274319i.A0C;
                if (executor == null) {
                    Preconditions.checkNotNull(executor);
                    throw C0RU.createAndThrow();
                }
                blockingQueueC274319i.A0C.execute(new Runnable() { // from class: X.1UY
                    public static final String __redex_internal_original_name = "CombinedQueue$2";

                    @Override // java.lang.Runnable
                    public void run() {
                        BlockingQueueC274319i blockingQueueC274319i2 = blockingQueueC274319i;
                        C1AQ c1aq = this;
                        C274819n c274819n = blockingQueueC274319i2.A06;
                        c274819n.A00();
                        try {
                            c274819n.A01();
                            C275519z c275519zASg = c1aq.ASg();
                            if (c275519zASg.A0C(c1aq)) {
                                C19e c19e = c275519zASg.A09;
                                int i = c19e.A00;
                                Preconditions.checkState(C18O.A1U(i, 1));
                                c19e.A00 = i - 1;
                                c275519zASg.A05();
                            } else {
                                c275519zASg.A09.A05.remove(c1aq);
                            }
                        } finally {
                            c274819n.A02();
                        }
                    }
                });
            }
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        Delayed delayed2 = delayed;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long delay = getDelay(timeUnit) - delayed2.getDelay(timeUnit);
        if (delay != 0) {
            return delay < 0 ? -1 : 1;
        }
        if (delayed2 instanceof C1C8) {
            return C19g.A00(this, (C1C8) delayed2);
        }
        return 0;
    }

    @Override // com.facebook.fury.context.ReqContextAware
    public void contextCleanup() {
        ReqContext reqContext = this.A0D;
        if (reqContext != null) {
            if (this.A07 == C0RG.A00) {
                this.A0D = null;
            }
            reqContext.close();
        }
    }

    @Override // com.facebook.fury.context.ReqContextAware
    public void contextPrepare() {
        ReqContext reqContext = this.A0D;
        if (reqContext != null) {
            this.A0D = C03H.A01(reqContext, reqContext.getTag(), reqContext.getType());
        }
    }

    @Override // p000X.C4CC, java.util.concurrent.FutureTask
    public void done() throws ExecutionException, InterruptedException {
        super.done();
        this.A09.A01(this);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        this.A09.A00();
        return super.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(BBs() - System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() throws Exception {
        String str;
        synchronized (this) {
            boolean z = !this.A02;
            if (!z) {
                Preconditions.checkState(z);
                throw C0RU.createAndThrow();
            }
        }
        int iIntValue = this.A07.intValue();
        if (iIntValue == 0) {
            try {
                super.run();
                return;
            } catch (Exception e) {
                e = e;
                str = "Crash task %s";
            }
        } else {
            if (iIntValue != 1 && iIntValue != 2) {
                return;
            }
            try {
                boolean zRunAndReset = runAndReset();
                synchronized (this) {
                    boolean z2 = !this.A02;
                    if (!z2) {
                        Preconditions.checkState(z2);
                        throw C0RU.createAndThrow();
                    }
                    this.A02 = zRunAndReset;
                }
                return;
            } catch (Exception e2) {
                e = e2;
                str = "Crash repeating task %s";
            }
        }
        if (C18960nH.A01.BYv(6)) {
            C18960nH.A0K("ComTP", str, e, this);
        }
        throw e;
    }

    @Override // java.util.concurrent.FutureTask
    @NeverInline
    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("%d-%s-%s-%s", Long.valueOf(Cve()), ASg().A0A, CtG(), Ciw().name());
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get() {
        Number number;
        if (!isDone() && (number = (Number) ((C275019s) this.A05).A04.get()) != null && number.intValue() > 0) {
            C117015ee.A00("maybe_deadlock_on_get", toString(), new Throwable());
        }
        this.A09.A00();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return super.get();
        }
        while (true) {
            try {
                return super.get(1L, TimeUnit.SECONDS);
            } catch (TimeoutException unused) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                C21660s1 c21660s1 = C19510oB.A04;
                C20800qY.A00.A02(C19620oN.A00("CombinedTimedTask_get_slow"), EnumC20320pd.CRITICAL_REPORT, AbstractC10760Rg.A0w("{\"delay_ms\":", ",\"wall_clock_time_ms\":", "}", jElapsedRealtime, jCurrentTimeMillis));
            }
        }
    }
}
