package p000X;

/* renamed from: X.RVu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54987RVu implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logError$1";
    public final /* synthetic */ C50993OiD A00;
    public final /* synthetic */ QXJ A01;
    public final /* synthetic */ C53860QhX A02;
    public final /* synthetic */ C6JQ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public RunnableC54987RVu(C50993OiD c50993OiD, QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str, boolean z) {
        this.A00 = c50993OiD;
        this.A04 = c6jp;
        this.A03 = c6jq;
        this.A01 = qxj;
        this.A02 = c53860QhX;
        this.A06 = z;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56021RuR interfaceC56021RuR = this.A00.A02;
        C6JP c6jp = this.A04;
        C6JQ c6jq = this.A03;
        interfaceC56021RuR.Bff(this.A01, this.A02, c6jq, c6jp, this.A05, this.A06);
    }
}
