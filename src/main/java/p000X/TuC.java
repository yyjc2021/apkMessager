package p000X;

/* loaded from: classes11.dex */
public final class TuC implements Runnable {
    public static final String __redex_internal_original_name = "MDCoreTimeToOnlineLoggerImpl$sendTimeoutRunnable$1";
    public final /* synthetic */ C56714SSx A00;

    public TuC(C56714SSx c56714SSx) {
        this.A00 = c56714SSx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C56714SSx c56714SSx = this.A00;
        c56714SSx.markerAnnotate(c56714SSx.A0A, C18M.A00(410), "timeout");
        c56714SSx.A09((short) 113);
    }
}
