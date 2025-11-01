package p000X;

/* renamed from: X.HAj */
/* loaded from: classes7.dex */
public final class RunnableC35989HAj implements Runnable {
    public static final String __redex_internal_original_name = "ActiveDrawerSharedStateImpl$registerScreenOffListener$receiverBuilder$1$resetActiveRunnable$1";
    public final /* synthetic */ C8GR A00;

    public RunnableC35989HAj(C8GR c8gr) {
        this.A00 = c8gr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8GR c8gr = this.A00;
        if (c8gr.A08 != null) {
            c8gr.Crs("screen-off");
        }
    }
}
