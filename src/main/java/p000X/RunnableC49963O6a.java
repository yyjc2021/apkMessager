package p000X;

import java.util.concurrent.Future;

/* renamed from: X.O6a, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49963O6a implements Runnable {
    public static final String __redex_internal_original_name = "zzy";
    public /* synthetic */ Runnable A00;
    public /* synthetic */ Future A01;

    @Override // java.lang.Runnable
    public final void run() {
        Future future = this.A01;
        if (future.isDone() || future.isCancelled()) {
            return;
        }
        Runnable runnable = this.A00;
        future.cancel(true);
        NQ8.A0A("BillingClient", "Async task is taking too long, cancel it!");
        if (runnable != null) {
            runnable.run();
        }
    }
}
