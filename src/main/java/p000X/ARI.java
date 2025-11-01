package p000X;

/* loaded from: classes5.dex */
public final class ARI implements Runnable {
    public static final String __redex_internal_original_name = "MediaPipelineController$RenderManagerDelegateImpl$1";
    public final /* synthetic */ C8D6 A00;
    public final /* synthetic */ Exception A01;

    public ARI(C8D6 c8d6, Exception exc) {
        this.A00 = c8d6;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        C8D2 c8d2 = this.A00.A00;
        InterfaceC21929Acn interfaceC21929Acn = c8d2.A0U;
        Exception exc = this.A01;
        interfaceC21929Acn.C3o(exc);
        if (!c8d2.A0Y.A01.BXU(89) || AbstractC52932Pvu.A00()) {
            return;
        }
        c8d2.A0e.DBO("MediaPipeline::handleMessage", exc, true);
    }
}
