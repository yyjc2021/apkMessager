package p000X;

/* renamed from: X.0Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC08330Et implements Runnable {
    public static final String __redex_internal_original_name = "InstrumentRunnable";
    public final Runnable A00;

    public abstract void A00();

    public abstract void A01();

    public abstract void A02(Throwable th);

    public AbstractRunnableC08330Et(Runnable runnable) {
        this.A00 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            A01();
            this.A00.run();
        } catch (Throwable th) {
            try {
                A02(th);
                throw th;
            } finally {
                A00();
            }
        }
    }
}
