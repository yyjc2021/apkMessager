package p000X;

import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0jT */
/* loaded from: classes.dex */
public final class C17000jT implements Thread.UncaughtExceptionHandler {
    public static C17000jT A03;
    public static Runnable A04;
    public final Thread.UncaughtExceptionHandler A00;
    public final Object A01 = AnonymousClass001.A0S();
    public volatile List A02 = Collections.unmodifiableList(AnonymousClass001.A0t());
    public byte[] mOomReservation;

    public static synchronized C17000jT A00() {
        C17000jT c17000jT;
        c17000jT = A03;
        if (c17000jT == null) {
            C17000jT c17000jT2 = new C17000jT(Thread.getDefaultUncaughtExceptionHandler());
            A03 = c17000jT2;
            Thread.setDefaultUncaughtExceptionHandler(c17000jT2);
            c17000jT = A03;
        }
        return c17000jT;
    }

    public static synchronized C17000jT A01() {
        return A03;
    }

    public static void A02() {
        try {
            Runnable runnable = A04;
            if (runnable != null) {
                runnable.run();
            }
            Process.killProcess(Process.myPid());
        } catch (Throwable th) {
            Log.e("ExceptionHandlerManager", "Error during exception handling", th);
        }
        try {
            System.exit(10);
        } catch (Throwable th2) {
            Log.e("ExceptionHandlerManager", "Error during exception handling", th2);
        }
        while (true) {
        }
    }

    public static synchronized void A03(InterfaceC17040jX interfaceC17040jX, int i) {
        C17000jT c17000jTA00 = A00();
        synchronized (c17000jTA00) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(c17000jTA00.A02);
            arrayListA0v.add(new C16990jS(interfaceC17040jX, i));
            Collections.sort(arrayListA0v);
            c17000jTA00.A02 = Collections.unmodifiableList(arrayListA0v);
        }
    }

    public static synchronized void A04(Thread thread, Throwable th) {
        A00().uncaughtException(thread, th);
    }

    public C17000jT(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.mOomReservation = null;
        this.A00 = uncaughtExceptionHandler;
        this.mOomReservation = new byte[4096];
    }

    public static void A05(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i = length + 1;
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i];
        System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, length);
        stackTraceElementArr[i - 1] = new StackTraceElement("Z", "init", C19510oB.A02(), -1);
        th.setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (AnonymousClass001.A0X(th).equals("CannotDeliverBroadcastException") && Build.VERSION.SDK_INT == 33) {
            return;
        }
        synchronized (this.A01) {
            try {
                if (Process.getThreadPriority(0) > -10) {
                    AbstractC13400bm.A00(-10, -1631531961);
                }
            } catch (Exception unused) {
            }
            boolean z = th instanceof OutOfMemoryError;
            this.mOomReservation = null;
            List list = this.A02;
            try {
                try {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        try {
                            ((C16990jS) list.get(size)).A01.BR5(thread, th);
                        } catch (Throwable th2) {
                            if (z) {
                                Log.e("ExceptionHandlerManager", "OOM while handling OOM");
                            } else {
                                Log.e("ExceptionHandlerManager", "Error during exception handling", th2);
                            }
                        }
                    }
                    A05(th);
                } catch (Throwable unused2) {
                    A05(th);
                    if (th instanceof C17010jU) {
                        AbstractC10760Rg.A1F("Exit: ", th.getMessage(), "ExceptionHandlerManager");
                    } else {
                        uncaughtExceptionHandler = this.A00;
                        if (uncaughtExceptionHandler != null) {
                        }
                    }
                }
                if (th instanceof C17010jU) {
                    AbstractC10760Rg.A1F("Exit: ", th.getMessage(), "ExceptionHandlerManager");
                } else {
                    uncaughtExceptionHandler = this.A00;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            } catch (Throwable th3) {
                try {
                    Log.e("ExceptionHandlerManager", "Error during exception handling", th3);
                } catch (Throwable unused3) {
                    A02();
                }
            }
            A02();
            throw C0RU.createAndThrow();
        }
    }
}
