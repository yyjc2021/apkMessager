package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: X.2IO */
/* loaded from: classes2.dex */
public abstract class C2IO {
    public static final C0K4 A00;
    public static final C0K4 A01;

    static {
        Integer num = C0RG.A00;
        A01 = AnonymousClass016.A00(num, C2IQ.A00);
        A00 = AnonymousClass016.A00(num, C2IR.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Future future, int i) throws Throwable {
        boolean z;
        boolean z2 = true;
        int threadPriority = 0;
        boolean z3 = i != Process.myTid();
        if (!future.isDone()) {
            z = z3;
        }
        if (A03() && z) {
            int threadPriority2 = Process.getThreadPriority(Process.myTid());
            threadPriority = Process.getThreadPriority(i);
            int i2 = threadPriority2;
            while (threadPriority2 < threadPriority) {
                try {
                    AbstractC13400bm.A01(i, i2, 150636396);
                } catch (SecurityException unused) {
                    i2++;
                }
            }
        } else {
            z2 = false;
        }
        try {
            try {
                Object obj = future.get();
                if (!z2) {
                    return obj;
                }
                try {
                    AbstractC13400bm.A01(i, threadPriority, 149046720);
                    return obj;
                } catch (IllegalArgumentException e) {
                    throw C18N.A0r(AbstractC10760Rg.A0C(i, threadPriority, "Unable to restore priority: ", ", "), e);
                } catch (SecurityException e2) {
                    throw C18N.A0r(AbstractC10760Rg.A0C(i, threadPriority, "Unable to restore priority: ", ", "), e2);
                }
            } catch (InterruptedException e3) {
                throw C18N.A0r(e3.getMessage(), e3);
            } catch (CancellationException e4) {
                throw C18N.A0r(e4.getMessage(), e4);
            } catch (ExecutionException e5) {
                throw C18Q.A0I(e5);
            }
        } catch (Throwable th) {
            if (!z2) {
                throw th;
            }
            try {
                AbstractC13400bm.A01(i, threadPriority, 2056999846);
                throw th;
            } catch (IllegalArgumentException e6) {
                throw C18N.A0r(AbstractC10760Rg.A0C(i, threadPriority, "Unable to restore priority: ", ", "), e6);
            } catch (SecurityException e7) {
                throw C18N.A0r(AbstractC10760Rg.A0C(i, threadPriority, "Unable to restore priority: ", ", "), e7);
            }
        }
    }

    public static final void A01(Runnable runnable) {
        if (A03()) {
            runnable.run();
        } else {
            ((Handler) A01.getValue()).post(runnable);
        }
    }

    public static final void A02(String str) {
        if (C2IS.A00 || A03()) {
            return;
        }
        if (str == null) {
            str = AbstractC10760Rg.A0Z("This must run on the main thread; but is running on ", Thread.currentThread().getName());
        }
        throw AnonymousClass001.A0P(str);
    }

    public static final boolean A03() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
