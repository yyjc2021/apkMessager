package p000X;

/* loaded from: classes10.dex */
public final class RS5 implements Runnable {
    public static final String __redex_internal_original_name = "MediaUploadStrategyAsyncListener$onSuccess$1";
    public final /* synthetic */ RCN A00;
    public final /* synthetic */ QPc A01;

    public RS5(RCN rcn, QPc qPc) {
        this.A00 = rcn;
        this.A01 = qPc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.onSuccess(this.A01);
    }
}
