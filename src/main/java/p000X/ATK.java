package p000X;

/* loaded from: classes5.dex */
public final class ATK implements Runnable {
    public static final String __redex_internal_original_name = "VinylMusicStickerComponent$render$1$animationRunnable$1";
    public final /* synthetic */ C45441zC A00;
    public final /* synthetic */ C25062Bpr A01;

    public ATK(C45441zC c45441zC, C25062Bpr c25062Bpr) {
        this.A01 = c25062Bpr;
        this.A00 = c45441zC;
    }

    @Override // java.lang.Runnable
    public void run() {
        C45441zC c45441zC = this.A00;
        float fA00 = C18N.A00(c45441zC.A00) + 2.52042f;
        if (fA00 >= 360.0f) {
            fA00 -= 360.0f;
        }
        c45441zC.A00(Float.valueOf(fA00));
        C25062Bpr c25062Bpr = this.A01;
        if (c25062Bpr.A06 == C9YG.A03) {
            c25062Bpr.A04.postDelayed(this, 30L);
        }
    }
}
