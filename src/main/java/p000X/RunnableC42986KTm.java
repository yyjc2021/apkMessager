package p000X;

/* renamed from: X.KTm */
/* loaded from: classes8.dex */
public final class RunnableC42986KTm implements Runnable {
    public static final String __redex_internal_original_name = "MDCoreSnapshotLoggerImpl$sendTimeoutRunnable$1";
    public final /* synthetic */ C39412Ioc A00;

    public RunnableC42986KTm(C39412Ioc c39412Ioc) {
        this.A00 = c39412Ioc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39412Ioc c39412Ioc = this.A00;
        c39412Ioc.markerAnnotate(c39412Ioc.A03, "fail_reason", "timeout");
        c39412Ioc.onEndFlowTimeout("timeout");
    }
}
