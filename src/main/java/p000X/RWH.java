package p000X;

/* loaded from: classes10.dex */
public final class RWH implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logStartedOrUnpausedPlaying$r$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C50993OiD A04;
    public final /* synthetic */ C6JQ A05;
    public final /* synthetic */ C6JP A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;

    public RWH(C50993OiD c50993OiD, C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, long j, boolean z, boolean z2) {
        this.A04 = c50993OiD;
        this.A06 = c6jp;
        this.A05 = c6jq;
        this.A0E = z;
        this.A0D = z2;
        this.A0C = str;
        this.A07 = str2;
        this.A03 = j;
        this.A01 = i;
        this.A08 = str3;
        this.A09 = str4;
        this.A0B = str5;
        this.A02 = i2;
        this.A00 = i3;
        this.A0A = str6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56021RuR interfaceC56021RuR = this.A04.A02;
        C6JP c6jp = this.A06;
        C6JQ c6jq = this.A05;
        boolean z = this.A0E;
        boolean z2 = this.A0D;
        String str = this.A0C;
        String str2 = this.A07;
        long j = this.A03;
        int i = this.A01;
        interfaceC56021RuR.BhQ(c6jq, c6jp, str, str2, this.A08, this.A09, this.A0B, this.A0A, i, this.A02, this.A00, j, z, z2);
    }
}
