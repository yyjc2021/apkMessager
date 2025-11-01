package p000X;

/* loaded from: classes10.dex */
public final class RW3 implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logErrorRecoveryAttempt$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C50993OiD A03;
    public final /* synthetic */ C53860QhX A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public RW3(C50993OiD c50993OiD, C53860QhX c53860QhX, String str, String str2, String str3, long j, long j2, long j3) {
        this.A03 = c50993OiD;
        this.A00 = j;
        this.A07 = str;
        this.A04 = c53860QhX;
        this.A05 = str2;
        this.A02 = j2;
        this.A01 = j3;
        this.A06 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56021RuR interfaceC56021RuR = this.A03.A02;
        long j = this.A00;
        String str = this.A07;
        interfaceC56021RuR.Bfg(this.A04, str, this.A05, this.A06, j, this.A02, this.A01);
    }
}
