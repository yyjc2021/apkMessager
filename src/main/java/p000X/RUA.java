package p000X;

/* loaded from: classes10.dex */
public final class RUA implements Runnable {
    public static final String __redex_internal_original_name = "SegmentedTranscodeAsyncListenerImpl$onException$1";
    public final /* synthetic */ C52313PkT A00;
    public final /* synthetic */ C53926Qj3 A01;
    public final /* synthetic */ RCB A02;

    public RUA(C52313PkT c52313PkT, C53926Qj3 c53926Qj3, RCB rcb) {
        this.A02 = rcb;
        this.A00 = c52313PkT;
        this.A01 = c53926Qj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A00.C3n(this.A00, this.A01);
    }
}
