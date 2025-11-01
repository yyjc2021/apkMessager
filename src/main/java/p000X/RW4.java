package p000X;

/* loaded from: classes10.dex */
public final class RW4 implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logStartBuffering$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50993OiD A02;
    public final /* synthetic */ C6JQ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public RW4(C50993OiD c50993OiD, C6JQ c6jq, C6JP c6jp, String str, int i, long j, boolean z, boolean z2) {
        this.A02 = c50993OiD;
        this.A00 = i;
        this.A04 = c6jp;
        this.A03 = c6jq;
        this.A07 = z;
        this.A06 = z2;
        this.A01 = j;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56084RvZ interfaceC56084RvZ = this.A02.A03;
        int i = this.A00;
        C6JP c6jp = this.A04;
        C6JQ c6jq = this.A03;
        boolean z = this.A07;
        boolean z2 = this.A06;
        interfaceC56084RvZ.BhP(c6jq, c6jp, this.A05, i, this.A01, z, z2);
    }
}
