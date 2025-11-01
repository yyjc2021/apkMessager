package p000X;

/* renamed from: X.Tun */
/* loaded from: classes11.dex */
public final class RunnableC59657Tun implements Runnable {
    public static final String __redex_internal_original_name = "LifecycleAwareCallback$onFailure$$inlined$onMainThread$1";
    public final /* synthetic */ C59391TnY A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC59657Tun(C59391TnY c59391TnY, Throwable th) {
        this.A00 = c59391TnY;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U9U u9u = this.A00.A01;
        if (u9u != null) {
            u9u.onFailure(this.A01);
        }
    }
}
