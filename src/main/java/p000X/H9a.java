package p000X;

/* loaded from: classes7.dex */
public final class H9a implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerAdsGrootVideoController$1";
    public final /* synthetic */ C35030GjN A00;

    public H9a(C35030GjN c35030GjN) {
        this.A00 = c35030GjN;
    }

    @Override // java.lang.Runnable
    public void run() {
        C35030GjN c35030GjN = this.A00;
        C167227rv c167227rvA00 = C35030GjN.A00(c35030GjN);
        if (c35030GjN.A06 != null && c167227rvA00 != null) {
            if (c167227rvA00.A02() >= c35030GjN.A01) {
                c35030GjN.A09.By1();
            } else {
                c35030GjN.A0A.A05(Math.min(Math.max(0.0f, c167227rvA00.A02() / c35030GjN.A01), 1.0f));
            }
        }
        c35030GjN.A03.postDelayed(c35030GjN.A0D, 42L);
    }
}
