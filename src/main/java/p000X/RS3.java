package p000X;

/* loaded from: classes10.dex */
public final class RS3 implements Runnable {
    public static final String __redex_internal_original_name = "MediaUploadStrategyAsyncListener$onFailure$1";
    public final /* synthetic */ RCN A00;
    public final /* synthetic */ Exception A01;

    public RS3(RCN rcn, Exception exc) {
        this.A00 = rcn;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.C4a(this.A01);
    }
}
