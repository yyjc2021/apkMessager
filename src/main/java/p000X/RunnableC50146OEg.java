package p000X;

/* renamed from: X.OEg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50146OEg implements Runnable {
    public static final String __redex_internal_original_name = "XplatCameraCoreEffectManager$loadEffectInternalV2$loadToken$1$onSuccess$1$onFailure$1";
    public final /* synthetic */ OW7 A00;
    public final /* synthetic */ NjK A01;
    public final /* synthetic */ C48168MvA A02;
    public final /* synthetic */ Throwable A03;

    public RunnableC50146OEg(OW7 ow7, NjK njK, C48168MvA c48168MvA, Throwable th) {
        this.A01 = njK;
        this.A00 = ow7;
        this.A02 = c48168MvA;
        this.A03 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NjK njK = this.A01;
        OW7 ow7 = this.A00;
        C48168MvA c48168MvA = this.A02;
        C48338MzY c48338MzY = new C48338MzY();
        c48338MzY.A00 = EnumC46609MHr.VOLTRON_MODULE_FAILURE;
        c48338MzY.A02 = this.A03;
        NjK.A01(ow7, c48338MzY.A00(), njK, c48168MvA);
    }
}
