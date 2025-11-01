package p000X;

/* loaded from: classes5.dex */
public final class AU2 implements Runnable {
    public static final String __redex_internal_original_name = "BackgroundThreadRowItemCalculationScheduler$calculateForPendingSendRunnable$1";
    public final /* synthetic */ C60U A00;
    public final /* synthetic */ C1277560c A01;
    public final /* synthetic */ C180688eh A02;

    public AU2(C60U c60u, C1277560c c1277560c, C180688eh c180688eh) {
        this.A01 = c1277560c;
        this.A00 = c60u;
        this.A02 = c180688eh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A03.A01(this.A00, this.A02);
    }
}
