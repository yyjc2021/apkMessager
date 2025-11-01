package p000X;

/* renamed from: X.OAw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50058OAw implements Runnable {
    public static final String __redex_internal_original_name = "XplatCameraCoreEffectManager$loadEffectInternalV2$loadToken$1$handleLoadEffectSuccess$2";
    public final /* synthetic */ OW7 A00;
    public final /* synthetic */ C52788PtO A01;

    public RunnableC50058OAw(OW7 ow7, C52788PtO c52788PtO) {
        this.A00 = ow7;
        this.A01 = c52788PtO;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.onSuccess(this.A01);
    }
}
