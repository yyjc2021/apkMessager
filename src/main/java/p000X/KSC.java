package p000X;

/* loaded from: classes8.dex */
public final class KSC implements Runnable {
    public static final String __redex_internal_original_name = "PhotoLayerPresenter$onLayerUpdate$1";
    public final /* synthetic */ C38795IaA A00;

    public KSC(C38795IaA c38795IaA) {
        this.A00 = c38795IaA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C38795IaA c38795IaA = this.A00;
        c38795IaA.A02.setVisibility(AbstractC36437HSs.A05(c38795IaA.A04.A0D ? 1 : 0));
    }
}
