package p000X;

/* loaded from: classes10.dex */
public final class ROQ implements Runnable {
    public static final String __redex_internal_original_name = "SegmentedTranscodeAsyncListenerImpl$onSuccess$1";
    public final /* synthetic */ RCB A00;

    public ROQ(RCB rcb) {
        this.A00 = rcb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.onSuccess();
    }
}
