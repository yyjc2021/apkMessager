package p000X;

/* renamed from: X.3kb */
/* loaded from: classes3.dex */
public final class RunnableC78393kb implements Runnable {
    public static final String __redex_internal_original_name = "LimitedDispatcher$Worker";
    public Runnable A00;
    public final /* synthetic */ C78373kY A01;

    public RunnableC78393kb(Runnable runnable, C78373kY c78373kY) {
        this.A01 = c78373kY;
        this.A00 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = 0;
        while (true) {
            try {
                this.A00.run();
            } catch (Throwable th) {
                AbstractC47458MiS.A00(C0AR.A00, th);
            }
            C78373kY c78373kY = this.A01;
            Runnable runnableA00 = C78373kY.A00(c78373kY);
            if (runnableA00 == null) {
                return;
            }
            this.A00 = runnableA00;
            i++;
            if (i >= 16) {
                AbstractC63382tr abstractC63382tr = c78373kY.A00;
                if (abstractC63382tr.isDispatchNeeded(c78373kY)) {
                    abstractC63382tr.dispatch(c78373kY, this);
                    return;
                }
            }
        }
    }
}
