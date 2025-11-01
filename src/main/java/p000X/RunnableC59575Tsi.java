package p000X;

/* renamed from: X.Tsi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59575Tsi implements Runnable {
    public static final String __redex_internal_original_name = "FeedScrollIdleRunnable";
    public long A00;
    public AbstractC88854Ci A01;
    public Runnable A02;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A01.A00(this.A00);
        } catch (InterruptedException e) {
            C18960nH.A0H(__redex_internal_original_name, "Exception while waiting until user is idle", e);
        }
        this.A02.run();
    }
}
