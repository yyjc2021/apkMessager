package p000X;

/* renamed from: X.OAy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50060OAy implements Runnable {
    public static final String __redex_internal_original_name = "DefaultConstrainedListeningExecutorService$TaskCancelledHandler";
    public final C1E4 A00;
    public final /* synthetic */ LWR A01;

    public RunnableC50060OAy(LWR lwr, C1E4 c1e4) {
        this.A01 = lwr;
        this.A00 = c1e4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1E4 c1e4 = this.A00;
        if (c1e4.isCancelled()) {
            LWR lwr = this.A01;
            synchronized (lwr) {
                lwr.A02.remove(c1e4);
                if (c1e4 instanceof LWW) {
                    lwr.A00.remove(((LWW) c1e4).A00);
                }
            }
        }
    }
}
