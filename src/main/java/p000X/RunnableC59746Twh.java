package p000X;

/* renamed from: X.Twh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59746Twh implements Runnable, InterfaceC60122U8z {
    public static final String __redex_internal_original_name = "Scheduler$DisposeTask";
    public AbstractC59549Ts9 A00;
    public Runnable A01;
    public Thread A02;

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        if (this.A02 == Thread.currentThread()) {
            AbstractC59549Ts9 abstractC59549Ts9 = this.A00;
            if (abstractC59549Ts9 instanceof S07) {
                S07 s07 = (S07) abstractC59549Ts9;
                if (s07.A01) {
                    return;
                }
                s07.A01 = true;
                s07.A00.shutdown();
                return;
            }
        }
        this.A00.dispose();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A02 = Thread.currentThread();
        try {
            this.A01.run();
        } finally {
            dispose();
            this.A02 = null;
        }
    }
}
