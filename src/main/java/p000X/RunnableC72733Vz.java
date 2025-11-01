package p000X;

/* renamed from: X.3Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC72733Vz implements Runnable {
    public static final String __redex_internal_original_name = "CancellableRunnable";
    public volatile Runnable A00;

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.A00;
        if (runnable != null) {
            runnable.run();
        }
    }
}
