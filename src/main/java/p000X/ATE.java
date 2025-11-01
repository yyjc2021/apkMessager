package p000X;

/* loaded from: classes5.dex */
public final class ATE implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedSearchInitialStateWithSuggestions$render$2";
    public final /* synthetic */ C1075453g A00;
    public final /* synthetic */ C9OK A01;

    public ATE(C1075453g c1075453g, C9OK c9ok) {
        this.A00 = c1075453g;
        this.A01 = c9ok;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1075453g c1075453g = this.A00;
        AbstractC42311tU.A00();
        Runnable runnable = (Runnable) c1075453g.A00;
        if (runnable != null) {
            this.A01.A01.removeCallbacks(runnable);
        }
    }
}
