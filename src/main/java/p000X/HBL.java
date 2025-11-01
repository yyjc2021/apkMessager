package p000X;

import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class HBL implements Runnable {
    public static final String __redex_internal_original_name = "SecureMessageOverWANotificationListenableWorker$processPushPayload$4";
    public final /* synthetic */ SettableFuture A00;

    public HBL(SettableFuture settableFuture) {
        this.A00 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFuture = this.A00;
        if (settableFuture.isCancelled() || settableFuture.isDone()) {
            return;
        }
        settableFuture.set(new C111405Ki());
    }
}
