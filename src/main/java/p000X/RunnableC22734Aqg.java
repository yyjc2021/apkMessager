package p000X;

/* renamed from: X.Aqg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC22734Aqg implements Runnable {
    public static final String __redex_internal_original_name = "FBMerlinImpressionManager$onImpressionAggregated$1";
    public final /* synthetic */ Op1 A00;
    public final /* synthetic */ C6Xc A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ boolean A04;

    public RunnableC22734Aqg(Op1 op1, C6Xc c6Xc, String str, C03G c03g, boolean z) {
        this.A00 = op1;
        this.A02 = str;
        this.A01 = c6Xc;
        this.A04 = z;
        this.A03 = c03g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Op1 op1 = this.A00;
        String str = this.A02;
        C51268Op2 c51268Op2 = new C51268Op2(op1, str);
        C6Xc c6Xc = this.A01;
        c6Xc.A04.CeL(c6Xc.A01, op1, c51268Op2, (P11) this.A03.element, str, this.A04);
    }
}
