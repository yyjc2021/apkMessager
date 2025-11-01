package p000X;

/* renamed from: X.RPv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54844RPv implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$7";
    public final /* synthetic */ C53937QjI A00;
    public final /* synthetic */ InterfaceC55800Rpu A01;

    public RunnableC54844RPv(C53937QjI c53937QjI, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A00 = c53937QjI;
        this.A01 = interfaceC55800Rpu;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51782P2n c51782P2n = new C51782P2n(41000, "prepareRecorder error: Failed to post message");
        c51782P2n.A05(this.A00.A04());
        this.A01.C3H(c51782P2n);
    }
}
