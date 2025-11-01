package p000X;

/* loaded from: classes10.dex */
public final class RUB implements Runnable {
    public static final String __redex_internal_original_name = "SegmentedTranscodeAsyncListenerImpl$onSegmentProgress$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ PfG A01;
    public final /* synthetic */ RCB A02;

    public RUB(PfG pfG, RCB rcb, float f) {
        this.A02 = rcb;
        this.A01 = pfG;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A00.CSn(this.A01, this.A00);
    }
}
