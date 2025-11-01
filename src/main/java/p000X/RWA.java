package p000X;

/* loaded from: classes10.dex */
public final class RWA implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logEndBuffering$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C50993OiD A04;
    public final /* synthetic */ QXJ A05;
    public final /* synthetic */ C6JP A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public RWA(C50993OiD c50993OiD, QXJ qxj, C6JP c6jp, int i, long j, long j2, long j3, boolean z, boolean z2) {
        this.A04 = c50993OiD;
        this.A06 = c6jp;
        this.A00 = i;
        this.A01 = j;
        this.A07 = z;
        this.A08 = z2;
        this.A03 = j2;
        this.A02 = j3;
        this.A05 = qxj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56084RvZ interfaceC56084RvZ = this.A04.A03;
        int i = this.A00;
        long j = this.A01;
        boolean z = this.A07;
        boolean z2 = this.A08;
        interfaceC56084RvZ.Bfa(this.A05, i, j, this.A03, this.A02, z, z2);
    }
}
