package p000X;

/* renamed from: X.RVg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54974RVg implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logRequestedPlaying$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C50993OiD A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;

    public RunnableC54974RVg(C50993OiD c50993OiD, C6JP c6jp, String str, int i, long j, long j2) {
        this.A03 = c50993OiD;
        this.A04 = c6jp;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A02.Bh4(this.A04, this.A05, this.A00, this.A02, this.A01);
    }
}
