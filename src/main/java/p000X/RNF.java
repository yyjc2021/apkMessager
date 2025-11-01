package p000X;

/* loaded from: classes10.dex */
public final class RNF implements Runnable {
    public static final String __redex_internal_original_name = "RecurringTask$runnable$1";
    public final /* synthetic */ C52777PtD A00;

    public RNF(C52777PtD c52777PtD) {
        this.A00 = c52777PtD;
    }

    @Override // java.lang.Runnable
    public void run() {
        C52777PtD c52777PtD = this.A00;
        c52777PtD.A03.invoke();
        c52777PtD.A01.postDelayed(this, c52777PtD.A00);
    }
}
