package p000X;

/* renamed from: X.RPr */
/* loaded from: classes10.dex */
public final class RunnableC54840RPr implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$13";
    public final /* synthetic */ C53937QjI A00;
    public final /* synthetic */ InterfaceC55800Rpu A01;

    public RunnableC54840RPr(C53937QjI c53937QjI, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A00 = c53937QjI;
        this.A01 = interfaceC55800Rpu;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.onSuccess();
    }
}
