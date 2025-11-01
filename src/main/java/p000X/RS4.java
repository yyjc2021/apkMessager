package p000X;

/* loaded from: classes10.dex */
public final class RS4 implements Runnable {
    public static final String __redex_internal_original_name = "MediaUploadStrategyAsyncListener$onProgress$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ RCN A01;

    public RS4(RCN rcn, float f) {
        this.A01 = rcn;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.CMr(this.A00);
    }
}
