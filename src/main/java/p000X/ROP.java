package p000X;

/* loaded from: classes10.dex */
public final class ROP implements Runnable {
    public static final String __redex_internal_original_name = "SegmentedTranscodeAsyncListenerImpl$onStart$1";
    public final /* synthetic */ RCB A00;

    public ROP(RCB rcb) {
        this.A00 = rcb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.onStart();
    }
}
