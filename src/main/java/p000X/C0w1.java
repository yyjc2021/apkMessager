package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.0w1 */
/* loaded from: classes.dex */
public abstract class C0w1 {
    public static volatile C0Jt A00;

    public static C0w0 A00() {
        C0w0 c0w0BKm;
        C0Jt c0Jt = A00;
        return (c0Jt == null || (c0w0BKm = c0Jt.BKm()) == null) ? C0w0.NONE : c0w0BKm;
    }

    public static Runnable A01(Runnable runnable, String str, int i) {
        if (A00() == C0w0.NONE || runnable == null || (runnable instanceof AbstractRunnableC08330Et)) {
            return runnable;
        }
        C0H1 c0h1 = new C0H1(runnable);
        c0h1.A00 = C03H.A03(str, i);
        return c0h1;
    }

    public static Callable A02(String str, Callable callable, int i) {
        return (A00() == C0w0.NONE || (callable instanceof AbstractCallableC23810vy)) ? callable : new C23820vz(str, callable, i);
    }
}
