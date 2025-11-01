package p000X;

import java.util.HashMap;

/* renamed from: X.3zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC86233zu implements Runnable {
    public static final String __redex_internal_original_name = "IdleExecutorHandler$CancellableRunnable";
    public Runnable A00;
    public final HashMap A01;

    public RunnableC86233zu(Runnable runnable, HashMap map) {
        this.A00 = runnable;
        this.A01 = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.A00;
        if (runnable != null) {
            runnable.run();
            this.A01.remove(this.A00);
            this.A00 = null;
        }
    }
}
