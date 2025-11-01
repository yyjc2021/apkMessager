package p000X;

/* loaded from: classes10.dex */
public final class RQP implements Runnable {
    public static final String __redex_internal_original_name = "WhatsAppWorkers$WaWorkersThreadFactory$newThread$thread$1";
    public final /* synthetic */ C52E A00;
    public final /* synthetic */ Runnable A01;

    public RQP(C52E c52e, Runnable runnable) {
        this.A00 = c52e;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC13400bm.A00(this.A00.A00, -1423145372);
        this.A01.run();
    }
}
