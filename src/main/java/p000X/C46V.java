package p000X;

import android.util.Log;

/* renamed from: X.46V, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C46V implements Runnable {
    public static final String __redex_internal_original_name = "ThreadTracingRunnable";
    public final Throwable A00;

    public C46V() {
        Throwable th;
        if (AnonymousClass050.enableThreadTracingStacktrace) {
            Thread threadCurrentThread = Thread.currentThread();
            th = new Throwable(AbstractC10760Rg.A0u("Runnable instantiated on thread id: ", ", name: ", threadCurrentThread.getName(), threadCurrentThread.getId()));
        } else {
            th = null;
        }
        this.A00 = th;
    }

    public abstract void A00();

    @Override // java.lang.Runnable
    public void run() {
        try {
            A00();
        } catch (Throwable th) {
            Throwable th2 = this.A00;
            if (th2 != null) {
                Log.w("LithoThreadTracing", "--- start debug trace");
                Log.w("LithoThreadTracing", "Thread tracing stacktrace", th2);
                Log.w("LithoThreadTracing", "--- end debug trace");
            }
            throw th;
        }
    }
}
