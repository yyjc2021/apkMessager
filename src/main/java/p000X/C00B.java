package p000X;

import android.os.Process;
import android.util.Log;

/* renamed from: X.00B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00B {
    public static Runnable A00;

    public static final void A00(String str) {
        C24750yX.A0G(str, 0);
        C17010jU c17010jU = new C17010jU(str);
        if (C19510oB.A09() && C17000jT.A01() != null) {
            Log.e("AppExitUtil", "App in foreground, sending exception to ExceptionHandlerManager");
            C17000jT.A04(Thread.currentThread(), c17010jU);
        }
        synchronized (C00B.class) {
            if (A00 != null) {
                Log.e("AppExitUtil", AbstractC10760Rg.A1C("Killing process silently, bypassing error reporting: ", c17010jU), new Throwable());
                Runnable runnable = A00;
                C24750yX.A0F(runnable);
                runnable.run();
            }
        }
        Process.killProcess(Process.myPid());
    }
}
