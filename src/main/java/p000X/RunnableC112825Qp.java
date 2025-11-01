package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC112825Qp implements Runnable, InterfaceC165257nd {
    public static Method A08 = null;
    public static final Set A09 = AnonymousClass001.A0x();
    public static final String __redex_internal_original_name = "LooperWatchdog";
    public long A00;
    public C155197Mr A03;
    public final Looper A04;
    public final Handler A05;
    public long A01 = -1;
    public final AtomicBoolean A06 = new AtomicBoolean(true);
    public final AtomicBoolean A07 = AbstractC93744aC.A10();
    public String A02 = null;

    static {
        try {
            Method declaredMethod = MessageQueue.class.getDeclaredMethod("isPolling", null);
            A08 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable unused) {
        }
    }

    public RunnableC112825Qp(Handler handler) {
        Looper looper = handler.getLooper();
        this.A04 = looper;
        this.A05 = handler;
        handler.postAtFrontOfQueue(new Runnable() { // from class: X.5Qr
            public static final String __redex_internal_original_name = "LooperWatchdog$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A01 = Process.myTid();
            }
        });
        A09.add(looper);
    }

    private C155197Mr A00() {
        Message message;
        int i;
        String strA0v;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Looper looper = this.A04;
        Thread thread = looper.getThread();
        int priority = thread.getPriority();
        String strName = thread.getState().name();
        StackTraceElement[] stackTrace = thread.getStackTrace();
        Map mapAGn = AGn();
        C13190bR c13190bR = C13190bR.A04;
        if (c13190bR != null) {
            MessageQueue queue = looper.getQueue();
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            synchronized (queue) {
                try {
                    message = (Message) c13190bR.A00.get(queue);
                } catch (Throwable unused) {
                    message = null;
                }
                i = 0;
                while (message != null) {
                    if (message.getWhen() > jUptimeMillis2) {
                        break;
                    }
                    try {
                        message = (Message) c13190bR.A01.get(message);
                    } catch (Throwable unused2) {
                        message = null;
                    }
                    i++;
                }
            }
        } else {
            i = -1;
        }
        long jA07 = AbstractC93734aB.A07(SystemClock.uptimeMillis() - jUptimeMillis);
        if (this instanceof C112835Qq) {
            C112835Qq c112835Qq = (C112835Qq) this;
            String strA0Z = AbstractC10760Rg.A0Z("Blocked on ", c112835Qq.getName());
            InterfaceC164107lb interfaceC164107lb = c112835Qq.A00;
            if (interfaceC164107lb != null) {
                strA0Z = AbstractC10760Rg.A0k(strA0Z, " in ", interfaceC164107lb.getName());
            }
            strA0v = AbstractC10760Rg.A0v(strA0Z, " for ", " seconds; ", AbstractC93734aB.A07(SystemClock.uptimeMillis() - ((RunnableC112825Qp) c112835Qq).A00));
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Blocked on ");
            sbA0k.append(getName());
            sbA0k.append("[prio=");
            sbA0k.append(priority);
            sbA0k.append(", state=");
            sbA0k.append(strName);
            sbA0k.append(", queuing=");
            sbA0k.append(i);
            strA0v = AbstractC10760Rg.A0v(AnonymousClass001.A0e("]", sbA0k), " for ", " seconds; ", AbstractC93734aB.A07(SystemClock.uptimeMillis() - this.A00));
        }
        C155197Mr c155197Mr = new C155197Mr(AbstractC10760Rg.A0v(strA0v, "dump took ", " seconds", jA07));
        c155197Mr.mNativeStackTrace = null;
        if (mapAGn == null) {
            c155197Mr.mThreadStackTraces = null;
        } else {
            c155197Mr.mThreadStackTraces = mapAGn;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c155197Mr.setStackTrace(stackTrace);
        String strA00 = AbstractC112855Qv.A00(stackTrace, this.A01);
        if (strA00 != null) {
            c155197Mr.mNativeStackTrace = strA00;
        }
        return c155197Mr;
    }

    public boolean A01() {
        Method method = A08;
        boolean zA1U = false;
        if (method == null) {
            return false;
        }
        try {
            zA1U = AnonymousClass001.A1U(method.invoke(this.A04.getQueue(), null));
            return zA1U;
        } catch (Exception unused) {
            return zA1U;
        }
    }

    @Override // p000X.InterfaceC165257nd
    public final boolean AEq() {
        if (this.A06.get() || !this.A04.getThread().isAlive()) {
            return true;
        }
        this.A03 = A00();
        return false;
    }

    @Override // p000X.InterfaceC164107lb
    public /* synthetic */ Map AGn() {
        InterfaceC164107lb interfaceC164107lb;
        if (!(this instanceof C112835Qq) || (interfaceC164107lb = ((C112835Qq) this).A00) == null) {
            return null;
        }
        return interfaceC164107lb.AGn();
    }

    @Override // p000X.InterfaceC164107lb
    public void BkW() {
        Looper looper = this.A04;
        if (!looper.getThread().isAlive()) {
            A09.remove(looper);
            C112815Qo c112815QoA00 = C112815Qo.A00();
            synchronized (c112815QoA00.A05) {
                c112815QoA00.A06.remove(this);
            }
        } else if (!this.A07.get() && !A01()) {
            this.A06.set(false);
            this.A00 = SystemClock.uptimeMillis();
            this.A05.postAtFrontOfQueue(this);
            return;
        }
        this.A06.set(true);
    }

    @Override // p000X.InterfaceC165257nd
    public final void Cqo() {
        AtomicBoolean atomicBoolean = this.A06;
        if (!atomicBoolean.get()) {
            Looper looper = this.A04;
            if (looper.getThread().isAlive()) {
                C155197Mr c155197MrA00 = A00();
                C155197Mr c155197Mr = this.A03;
                if (c155197Mr != null) {
                    c155197MrA00.initCause(c155197Mr);
                }
                if (!atomicBoolean.get() && looper.getThread().isAlive()) {
                    C112815Qo.A00().A04(c155197MrA00, AbstractC10760Rg.A0Z("LooperWatchdog-", getName()));
                    this.A07.set(true);
                    C112815Qo c112815QoA00 = C112815Qo.A00();
                    synchronized (c112815QoA00.A05) {
                        c112815QoA00.A07.add(this);
                    }
                    return;
                }
            }
        }
        this.A03 = null;
    }

    @Override // p000X.InterfaceC164107lb
    public String getName() {
        String str = this.A02;
        if (str != null) {
            return str;
        }
        String name = this.A04.getThread().getName();
        this.A02 = name;
        int iIndexOf = name.indexOf(58);
        if (iIndexOf > 0) {
            String strSubstring = name.substring(iIndexOf + 1);
            if (strSubstring.length() > 48 && strSubstring.contains("-")) {
                this.A02 = AnonymousClass001.A0d(name, iIndexOf);
            }
        }
        return this.A02;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A06.set(true);
        if (this.A07.getAndSet(false)) {
            C112815Qo c112815QoA00 = C112815Qo.A00();
            synchronized (c112815QoA00.A05) {
                c112815QoA00.A07.remove(this);
            }
        }
    }
}
