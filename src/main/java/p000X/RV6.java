package p000X;

/* loaded from: classes10.dex */
public final class RV6 implements Runnable {
    public static final String __redex_internal_original_name = "SegmentedTranscodeAsyncListenerImpl$onSegmentSuccess$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C53774Qan A01;
    public final /* synthetic */ PfG A02;
    public final /* synthetic */ RCB A03;

    public RV6(C53774Qan c53774Qan, PfG pfG, RCB rcb, int i) {
        this.A03 = rcb;
        this.A02 = pfG;
        this.A00 = i;
        this.A01 = c53774Qan;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A00.CSr(this.A01, this.A02, this.A00);
    }
}
