package p000X;

/* renamed from: X.OEd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50143OEd implements Runnable {
    public static final String __redex_internal_original_name = "XplatCameraCoreEffectManager$loadEffectInternalV2$1";
    public final /* synthetic */ OW7 A00;
    public final /* synthetic */ C48338MzY A01;
    public final /* synthetic */ NjK A02;
    public final /* synthetic */ C48168MvA A03;

    public RunnableC50143OEd(OW7 ow7, C48338MzY c48338MzY, NjK njK, C48168MvA c48168MvA) {
        this.A02 = njK;
        this.A00 = ow7;
        this.A03 = c48168MvA;
        this.A01 = c48338MzY;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NjK njK = this.A02;
        NjK.A01(this.A00, this.A01.A00(), njK, this.A03);
    }
}
