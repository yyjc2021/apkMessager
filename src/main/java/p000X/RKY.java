package p000X;

import android.util.Log;

/* loaded from: classes10.dex */
public final class RKY implements Runnable {
    public static final String __redex_internal_original_name = "SafeLoggingExecutor$SafeLoggingRunnable";
    public Runnable A00;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A00.run();
        } catch (Exception e) {
            Log.e(AbstractC10760Rg.A0Z(AbstractC56223RyW.A00(91), "Executor"), "Background execution failure.", e);
        }
    }
}
