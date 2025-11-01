package p000X;

/* renamed from: X.RVf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54973RVf implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logLatencyJump$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C50993OiD A04;
    public final /* synthetic */ String A05;

    public RunnableC54973RVf(C50993OiD c50993OiD, String str, long j, long j2, long j3, long j4) {
        this.A04 = c50993OiD;
        this.A00 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A01 = j4;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A04.A02.Bg1(this.A05, this.A00, this.A03, this.A02, this.A01);
    }
}
