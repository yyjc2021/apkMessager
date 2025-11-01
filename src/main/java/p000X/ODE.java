package p000X;

/* loaded from: classes9.dex */
public final class ODE implements Runnable {
    public static final String __redex_internal_original_name = "XplatCameraCoreEffectManager$loadEffectInternalV2$4";
    public final /* synthetic */ OW7 A00;
    public final /* synthetic */ NjK A01;
    public final /* synthetic */ C48168MvA A02;

    public ODE(OW7 ow7, NjK njK, C48168MvA c48168MvA) {
        this.A01 = njK;
        this.A00 = ow7;
        this.A02 = c48168MvA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48338MzY c48338MzY = new C48338MzY();
        c48338MzY.A00 = EnumC46609MHr.REQUEST_ASSET_CREATION_FAILURE;
        c48338MzY.A01 = "[ARD] invalid arguments to loadEffect call. Please check softerrors.";
        NjK.A01(this.A00, c48338MzY.A00(), this.A01, this.A02);
    }
}
