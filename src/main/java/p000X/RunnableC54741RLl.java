package p000X;

/* renamed from: X.RLl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54741RLl implements Runnable {
    public static final String __redex_internal_original_name = "PhotoPostCaptureControllerImpl$onPreviewOutputListener$1$onPreviewOutputCreated$1";
    public final /* synthetic */ OxR A00;

    public RunnableC54741RLl(OxR oxR) {
        this.A00 = oxR;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OxR oxR = this.A00;
        if (oxR.A0B) {
            if (oxR.A0A) {
                oxR.A03.A06.Cpx();
            } else {
                oxR.A0B = true;
            }
        }
        oxR.A0A = true;
    }
}
