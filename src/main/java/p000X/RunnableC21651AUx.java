package p000X;

/* renamed from: X.AUx */
/* loaded from: classes5.dex */
public final class RunnableC21651AUx implements Runnable {
    public static final String __redex_internal_original_name = "LegacyImageLogger$onImageLoadStatusUpdated$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C111815Ly A01;
    public final /* synthetic */ C111775Lu A02;
    public final /* synthetic */ Integer A03;

    public RunnableC21651AUx(C111815Ly c111815Ly, C111775Lu c111775Lu, Integer num, long j) {
        this.A02 = c111775Lu;
        this.A01 = c111815Ly;
        this.A03 = num;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C111775Lu.A01(this.A01, this.A02, this.A03, this.A00);
    }
}
