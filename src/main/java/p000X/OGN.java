package p000X;

import android.os.Process;
import android.os.SystemClock;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OGN implements Runnable, InterfaceC165257nd {
    public static Field A0B = null;
    public static Field A0C = null;
    public static boolean A0D = false;
    public static final String __redex_internal_original_name = "ThreadPoolExecutorWatchdog";
    public int A00;
    public long A01;
    public Runnable A02;
    public String A03;
    public Thread A04;
    public Set A05;
    public ExecutorService A06;
    public ThreadPoolExecutor A07;
    public AtomicBoolean A08;
    public AtomicBoolean A09;
    public C155197Mr A0A;

    private C155197Mr A00(Thread thread) {
        String strA00;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Map mapAGn = AGn();
        StackTraceElement[] stackTrace = (mapAGn == null || !mapAGn.containsKey(thread)) ? thread.getStackTrace() : (StackTraceElement[]) mapAGn.get(thread);
        long jUptimeMillis2 = (SystemClock.uptimeMillis() - jUptimeMillis) / 1000;
        StringBuilder sbA0n = AnonymousClass001.A0n(AbstractC10760Rg.A0Z("Blocked on ", this.A03));
        sbA0n.append(" thread=[num=");
        ThreadPoolExecutor threadPoolExecutor = this.A07;
        sbA0n.append(threadPoolExecutor.getPoolSize());
        sbA0n.append(", active=");
        sbA0n.append(threadPoolExecutor.getActiveCount());
        StringBuilder sbA0n2 = AnonymousClass001.A0n(AnonymousClass001.A0e("]", sbA0n));
        sbA0n2.append(" task=[queuing=");
        sbA0n2.append(threadPoolExecutor.getQueue().size());
        sbA0n2.append(", finished=");
        sbA0n2.append(threadPoolExecutor.getCompletedTaskCount());
        C155197Mr c155197Mr = new C155197Mr(AbstractC10760Rg.A0v(AbstractC10760Rg.A0v(AnonymousClass001.A0e("]", sbA0n2), " for ", " seconds; ", (SystemClock.uptimeMillis() - this.A01) / 1000), "dump took ", AbstractC93724aA.A00(220), jUptimeMillis2));
        c155197Mr.mNativeStackTrace = null;
        if (mapAGn == null) {
            c155197Mr.mThreadStackTraces = null;
        } else {
            c155197Mr.mThreadStackTraces = mapAGn;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c155197Mr.setStackTrace(stackTrace);
        if (stackTrace != null && (strA00 = AbstractC112855Qv.A00(stackTrace, this.A00)) != null) {
            c155197Mr.mNativeStackTrace = strA00;
        }
        return c155197Mr;
    }

    @Override // p000X.InterfaceC165257nd
    public boolean AEq() {
        if (this.A08.get()) {
            return true;
        }
        Thread thread = this.A04;
        if (thread == null || !thread.isAlive()) {
            return false;
        }
        this.A0A = A00(thread);
        return false;
    }

    @Override // p000X.InterfaceC164107lb
    public Map AGn() {
        Field field;
        Set set = this.A05;
        if (set == null) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = C18N.A0y(set).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            try {
                if (A0C == null) {
                    Field declaredField = next.getClass().getDeclaredField("thread");
                    A0C = declaredField;
                    declaredField.setAccessible(true);
                }
                field = A0C;
            } catch (Throwable unused) {
            }
            Thread thread = field != null ? (Thread) field.get(next) : null;
            if (thread != null && thread.isAlive()) {
                mapA0w.put(thread, thread.getStackTrace());
            }
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC164107lb
    public void BkW() {
        boolean z = this.A09.get();
        AtomicBoolean atomicBoolean = this.A08;
        if (z) {
            atomicBoolean.set(true);
            return;
        }
        atomicBoolean.set(false);
        this.A01 = SystemClock.uptimeMillis();
        this.A06.execute(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC165257nd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cqo() {
        C112815Qo c112815QoA00;
        AtomicBoolean atomicBoolean = this.A08;
        if (!atomicBoolean.get()) {
            Thread thread = this.A04;
            if (thread == null || !thread.isAlive()) {
                this.A09.set(true);
                c112815QoA00 = C112815Qo.A00();
                synchronized (c112815QoA00.A05) {
                    c112815QoA00.A07.add(this);
                }
            } else {
                C155197Mr c155197MrA00 = A00(thread);
                C155197Mr c155197Mr = this.A0A;
                if (c155197Mr != null) {
                    c155197MrA00.initCause(c155197Mr);
                }
                if (!atomicBoolean.get()) {
                    C112815Qo.A00().A04(c155197MrA00, AbstractC10760Rg.A0Z("ThreadPoolExecutorWatchdog-", this.A03));
                    this.A09.set(true);
                    c112815QoA00 = C112815Qo.A00();
                    synchronized (c112815QoA00.A05) {
                    }
                }
            }
        }
        this.A0A = null;
    }

    @Override // p000X.InterfaceC164107lb
    public String getName() {
        return this.A03;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A04 = Thread.currentThread();
        this.A00 = Process.myTid();
        this.A08.set(true);
        if (this.A09.getAndSet(false)) {
            C112815Qo c112815QoA00 = C112815Qo.A00();
            synchronized (c112815QoA00.A05) {
                c112815QoA00.A07.remove(this);
            }
        }
    }
}
