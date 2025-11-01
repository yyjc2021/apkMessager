package p000X;

/* renamed from: X.Tuo */
/* loaded from: classes11.dex */
public final class RunnableC59658Tuo implements Runnable {
    public static final String __redex_internal_original_name = "LifecycleAwareCallback$onSuccess$$inlined$onMainThread$1";
    public final /* synthetic */ C59391TnY A00;
    public final /* synthetic */ Object A01;

    public RunnableC59658Tuo(C59391TnY c59391TnY, Object obj) {
        this.A01 = obj;
        this.A00 = c59391TnY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.A01;
        U9U u9u = this.A00.A01;
        if (obj == null) {
            if (u9u != null) {
                u9u.onFailure(AnonymousClass001.A0T("Unexpected null"));
            }
        } else if (u9u != null) {
            u9u.onSuccess(obj);
        }
    }
}
