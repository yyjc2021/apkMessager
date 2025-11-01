package p000X;

import android.os.PowerManager;

/* renamed from: X.ASe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21580ASe implements Runnable {
    public static final String __redex_internal_original_name = "PushWakefulExecutor$wakefulExecute$1";
    public final /* synthetic */ PowerManager.WakeLock A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC21580ASe(PowerManager.WakeLock wakeLock, Runnable runnable) {
        this.A01 = runnable;
        this.A00 = wakeLock;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C02M.A05("PushWakefulExecutor.run", 360486165);
        try {
            this.A01.run();
            C0HT.A01(this.A00);
            C02M.A00(-781928682);
        } catch (Throwable th) {
            C0HT.A01(this.A00);
            C02M.A00(-713820654);
            throw th;
        }
    }
}
