package p000X;

/* loaded from: classes5.dex */
public final /* synthetic */ class ARM implements Runnable {
    public static final String __redex_internal_original_name = "ScrollIdleExecutor$$ExternalSyntheticLambda0";
    public final /* synthetic */ C207579tA A00;
    public final /* synthetic */ Runnable A01;

    public /* synthetic */ ARM(C207579tA c207579tA, Runnable runnable) {
        this.A00 = c207579tA;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C207579tA c207579tA = this.A00;
        Runnable runnable = this.A01;
        if (c207579tA.A03.get() == 0) {
            runnable.run();
        } else {
            c207579tA.A00.add(runnable);
            c207579tA.A02.incrementAndGet();
        }
    }
}
