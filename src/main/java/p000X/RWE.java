package p000X;

/* loaded from: classes10.dex */
public final class RWE implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logCancelledEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50993OiD A02;
    public final /* synthetic */ C6JQ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public RWE(C50993OiD c50993OiD, C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, int i, long j, boolean z, boolean z2) {
        this.A02 = c50993OiD;
        this.A04 = c6jp;
        this.A03 = c6jq;
        this.A06 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A01 = j;
        this.A00 = i;
        this.A09 = z;
        this.A0A = z2;
        this.A08 = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56021RuR interfaceC56021RuR = this.A02.A02;
        C6JP c6jp = this.A04;
        C6JQ c6jq = this.A03;
        String str = this.A06;
        String str2 = this.A07;
        String str3 = this.A05;
        long j = this.A01;
        interfaceC56021RuR.BfM(c6jq, c6jp, str, str2, str3, this.A08, this.A00, j, this.A09, this.A0A);
    }
}
