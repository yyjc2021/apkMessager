package p000X;

/* renamed from: X.DiU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28893DiU implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedSearchInitialStateWithSuggestions$getSuggestionCyclingRunnable$1";
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ C9OK A03;
    public final /* synthetic */ Runnable A04;

    public RunnableC28893DiU(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C9OK c9ok, Runnable runnable) {
        this.A04 = runnable;
        this.A01 = c2jg;
        this.A03 = c9ok;
        this.A02 = c2jg2;
        this.A00 = c2jg3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.A04;
        if (runnable != null) {
            this.A03.A01.removeCallbacks(runnable);
        }
        C2JG c2jg = this.A01;
        C9OK c9ok = this.A03;
        c2jg.A06(new C187238rR(c9ok, 42));
        if (c9ok.A07) {
            this.A02.A05(C21829Ab4.A00);
        }
        this.A00.A04(1);
        if (runnable != null) {
            c9ok.A01.postDelayed(runnable, 20L);
        }
        c9ok.A01.postDelayed(this, 4000L);
    }
}
